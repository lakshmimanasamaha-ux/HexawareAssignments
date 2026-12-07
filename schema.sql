create database if not exists hospital_records;
use hospital_records;

create table department (
    department_id int primary key,
    department_name varchar(60) not null unique,
    location varchar(80)
);

create table patient (
    patient_id int primary key,
    patient_name varchar(80) not null,
    address varchar(200) not null,
    phone varchar(15) unique
);

create table doctor (
    doctor_id int primary key,
    doctor_name varchar(80) not null,
    department_id int not null,
    foreign key (department_id) references department(department_id)
);

create table visit (
    visit_id int primary key,
    patient_id int not null,
    doctor_id int not null,
    visit_date date not null,
    diagnosis varchar(150) not null,
    prescription varchar(250),
    constraint chk_visit_date check (visit_date >= '2000-01-01'),
    foreign key (patient_id) references patient(patient_id),
    foreign key (doctor_id) references doctor(doctor_id)
);

create table billing (
    bill_id int primary key,
    visit_id int not null unique,
    bill_amount decimal(10,2) not null,
    status varchar(20) not null default 'OPEN',
    constraint chk_bill_amount check (bill_amount >= 0),
    constraint chk_bill_status check (status in ('OPEN', 'PAID', 'PENDING')),
    foreign key (visit_id) references visit(visit_id)
);
