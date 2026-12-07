use hospital_records;

insert into department values
(10, 'Cardiology', 'Block A'),
(20, 'Neurology', 'Block B'),
(30, 'General Medicine', 'Block C');

insert into patient values
(101, 'Rahul', '12 Anna Nagar, Chennai', '9000000001'),
(102, 'Priya', '24 T Nagar, Chennai', '9000000002'),
(103, 'Amit', '8 Velachery, Chennai', '9000000003'),
(104, 'Neha', '5 Adyar, Chennai', '9000000004');

insert into doctor values
(201, 'Dr Sharma', 10),
(202, 'Dr Mehta', 20),
(203, 'Dr Kumar', 30);

insert into visit values
(301, 101, 201, '2026-01-10', 'Chest pain', 'ECG and blood test'),
(302, 102, 202, '2026-01-15', 'Migraine', 'Medication and rest'),
(303, 103, 201, '2026-02-05', 'Heart check-up', 'ECG review'),
(304, 101, 203, '2026-02-12', 'Fever', 'Paracetamol'),
(305, 104, 202, '2026-02-20', 'Headache', 'Follow-up consultation');

insert into billing (bill_id, visit_id, bill_amount) values
(401, 301, 2500.00),
(402, 302, 1200.00),
(403, 303, 1800.00),
(404, 304, 500.00),
(405, 305, 900.00);

update patient
set address = '15 Anna Nagar, Chennai'
where patient_id = 101;

update billing
set status = 'PAID'
where bill_id = 401;

delete from billing
where bill_id = 405;

-- patients who visited during february 2026
select distinct p.patient_id, p.patient_name, v.visit_date
from patient p
join visit v on p.patient_id = v.patient_id
where v.visit_date >= '2026-02-01'
  and v.visit_date < '2026-03-01'
order by v.visit_date;

-- doctors with their departments
select d.doctor_id, d.doctor_name, dep.department_name
from doctor d
join department dep
    on d.department_id = dep.department_id
order by dep.department_name, d.doctor_name;

-- complete visit and billing summary
select v.visit_id, p.patient_name, d.doctor_name,
       dep.department_name, v.visit_date,
       v.diagnosis, b.bill_amount, b.status
from visit v
join patient p on v.patient_id = p.patient_id
join doctor d on v.doctor_id = d.doctor_id
join department dep on d.department_id = dep.department_id
left join billing b on v.visit_id = b.visit_id
order by v.visit_date;
