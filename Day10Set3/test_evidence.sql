-- Day 10 Assignment | Set 3: Test Evidence
-- Run after triggers.sql in MySQL 8.4 LTS.
use hospital_bed_db;

-- Test setup: Ward 1 has capacity 2; Ward 2 has capacity 3.
delete from admission_audit;
delete from admissions;
delete from wards;

insert into wards (ward_id, ward_name, capacity)
values (1, 'General Ward', 2),
       (2, 'Maternity Ward', 3);

-- Task 1 evidence: below-capacity admission succeeds.
insert into admissions (patient_name, ward_id, admission_status)
values ('Patient A', 1, 'ADMITTED');

select * from admissions where ward_id = 1;

-- Task 1 evidence: second bed succeeds.
insert into admissions (patient_name, ward_id, admission_status)
values ('Patient B', 1, 'IN_TREATMENT');

-- Task 1 evidence: expected error because Ward 1 is full.
-- Execute this statement separately so the client can display the SIGNAL message.
insert into admissions (patient_name, ward_id, admission_status)
values ('Patient C', 1, 'ADMITTED');

-- Task 2 evidence: UPDATE is recorded with OLD and NEW values.
update admissions
   set admission_status = 'DISCHARGED'
 where admission_id = 1;

-- Task 2 evidence: DELETE is recorded.
delete from admissions where admission_id = 2;

-- Task 2 evidence: view all audit rows.
select audit_id, admission_id, action_type,
       old_patient_name, new_patient_name,
       old_ward_id, new_ward_id,
       old_status, new_status, changed_by, changed_at
  from admission_audit
 order by audit_id;

-- Task 3: Multi-row INSERT; the third row exceeds Ward 2 capacity.
-- Ward 2 capacity is 3 and currently has no admissions.
-- This statement attempts 4 rows. Expected: error; for InnoDB the entire
-- INSERT statement is rolled back, including rows inserted earlier in it
-- and their AFTER INSERT audit rows.
insert into admissions (patient_name, ward_id, admission_status)
values ('Patient D', 2, 'ADMITTED'),
       ('Patient E', 2, 'ADMITTED'),
       ('Patient F', 2, 'IN_TREATMENT'),
       ('Patient G', 2, 'ADMITTED');

-- Verify statement rollback: no Ward 2 admissions from the failed statement.
select * from admissions where ward_id = 2;
select * from admission_audit
 where new_ward_id = 2 and action_type = 'INSERT';

-- Task 3 successful comparison: exactly three rows fit.
insert into admissions (patient_name, ward_id, admission_status)
values ('Patient H', 2, 'ADMITTED'),
       ('Patient I', 2, 'ADMITTED'),
       ('Patient J', 2, 'IN_TREATMENT');

select ward_id, count(*) as occupied_beds
  from admissions
 where admission_status in ('ADMITTED', 'IN_TREATMENT')
 group by ward_id;

-- Task 5: List triggers in this schema using information_schema.
select trigger_name, event_manipulation, event_object_table,
       action_timing, action_statement
  from information_schema.triggers
 where trigger_schema = database()
 order by event_object_table, action_timing, event_manipulation;
