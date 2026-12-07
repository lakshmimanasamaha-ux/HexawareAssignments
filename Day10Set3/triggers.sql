-- Day 10 Assignment | Set 3: Hospital Bed Capacity Control
-- MySQL 8.4 LTS
-- Tables and triggers for ward capacity enforcement and admission audit.

create database if not exists hospital_bed_db;
use hospital_bed_db;

create table if not exists wards (
    ward_id int primary key,
    ward_name varchar(100) not null,
    capacity int not null,
    constraint chk_wards_capacity check (capacity >= 0)
) engine=innodb;

create table if not exists admissions (
    admission_id int primary key auto_increment,
    patient_name varchar(100) not null,
    ward_id int not null,
    admission_status varchar(30) not null default 'ADMITTED',
    admitted_at datetime not null default current_timestamp,
    constraint fk_admissions_ward
        foreign key (ward_id) references wards(ward_id),
    constraint chk_admission_status
        check (admission_status in ('ADMITTED','IN_TREATMENT','DISCHARGED'))
) engine=innodb;

create table if not exists admission_audit (
    audit_id bigint primary key auto_increment,
    admission_id int,
    action_type varchar(10) not null,
    old_patient_name varchar(100),
    new_patient_name varchar(100),
    old_ward_id int,
    new_ward_id int,
    old_status varchar(30),
    new_status varchar(30),
    changed_by varchar(100) not null,
    changed_at datetime not null default current_timestamp
) engine=innodb;

drop trigger if exists trg_admissions_before_insert;
drop trigger if exists trg_admissions_after_insert;
drop trigger if exists trg_admissions_after_update;
drop trigger if exists trg_admissions_after_delete;

delimiter $$

-- Task 1: Reject an admission if the ward is already at capacity.
-- Locking the ward row serializes concurrent admission checks for the same ward.
create trigger trg_admissions_before_insert
before insert on admissions
for each row
begin
    declare v_capacity int;
    declare v_occupied int;

    select capacity
      into v_capacity
      from wards
     where ward_id = new.ward_id
     for update;

    if v_capacity is null then
        signal sqlstate '45000'
            set message_text = 'Admission rejected: ward does not exist';
    end if;

    select count(*)
      into v_occupied
      from admissions
     where ward_id = new.ward_id
       and admission_status in ('ADMITTED', 'IN_TREATMENT');

    if v_occupied >= v_capacity
       and new.admission_status in ('ADMITTED', 'IN_TREATMENT') then
        signal sqlstate '45000'
            set message_text = 'Admission rejected: ward bed capacity is full';
    end if;
end$$

-- Task 2: Audit each inserted admission.
create trigger trg_admissions_after_insert
after insert on admissions
for each row
begin
    insert into admission_audit (
        admission_id, action_type,
        new_patient_name, new_ward_id, new_status,
        changed_by, changed_at
    )
    values (
        new.admission_id, 'INSERT',
        new.patient_name, new.ward_id, new.admission_status,
        current_user(), current_timestamp
    );
end$$

-- Task 2: Audit each updated admission using OLD and NEW.
create trigger trg_admissions_after_update
after update on admissions
for each row
begin
    insert into admission_audit (
        admission_id, action_type,
        old_patient_name, new_patient_name,
        old_ward_id, new_ward_id,
        old_status, new_status,
        changed_by, changed_at
    )
    values (
        new.admission_id, 'UPDATE',
        old.patient_name, new.patient_name,
        old.ward_id, new.ward_id,
        old.admission_status, new.admission_status,
        current_user(), current_timestamp
    );
end$$

-- Task 2: Audit each deleted admission using OLD.
create trigger trg_admissions_after_delete
after delete on admissions
for each row
begin
    insert into admission_audit (
        admission_id, action_type,
        old_patient_name, old_ward_id, old_status,
        changed_by, changed_at
    )
    values (
        old.admission_id, 'DELETE',
        old.patient_name, old.ward_id, old.admission_status,
        current_user(), current_timestamp
    );
end$$

delimiter ;
