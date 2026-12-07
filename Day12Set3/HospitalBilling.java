enum VisitType {
    OUTPATIENT, INPATIENT, EMERGENCY
}

class Patient {
    String name;
    Patient(String name) { this.name = name; }
}

class Doctor {
    String name;
    String department;
    Doctor(String name, String department) {
        this.name = name;
        this.department = department;
    }
}

abstract class Visit {
    private final String visitId;
    Patient patient;
    Doctor doctor;
    String month;

    Visit(String visitId, Patient patient, Doctor doctor, String month) {
        this.visitId = visitId;
        this.patient = patient;
        this.doctor = doctor;
        this.month = month;
    }

    String getVisitId() { return visitId; }
    abstract VisitType getVisitType();
    abstract double calculateBill();

    // Overloaded method
    double calculateBill(double discountPercent) {
        return calculateBill() - calculateBill() * discountPercent / 100;
    }
}

class OutPatientVisit extends Visit {
    double consultationFee, medicineCharge;

    OutPatientVisit(String id, Patient p, Doctor d, String month,
                    double consultationFee, double medicineCharge) {
        super(id, p, d, month);
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    @Override
    VisitType getVisitType() { return VisitType.OUTPATIENT; }

    @Override
    double calculateBill() { return consultationFee + medicineCharge; }
}

class InPatientVisit extends Visit {
    int days;
    double perDayCharge;

    InPatientVisit(String id, Patient p, Doctor d, String month,
                   int days, double perDayCharge) {
        super(id, p, d, month);
        this.days = days;
        this.perDayCharge = perDayCharge;
    }

    @Override
    VisitType getVisitType() { return VisitType.INPATIENT; }

    @Override
    double calculateBill() { return days * perDayCharge; }
}

class EmergencyVisit extends Visit {
    double treatmentCharge, surchargePercent;

    EmergencyVisit(String id, Patient p, Doctor d, String month,
                   double treatmentCharge, double surchargePercent) {
        super(id, p, d, month);
        this.treatmentCharge = treatmentCharge;
        this.surchargePercent = surchargePercent;
    }

    @Override
    VisitType getVisitType() { return VisitType.EMERGENCY; }

    @Override
    double calculateBill() {
        return treatmentCharge + treatmentCharge * surchargePercent / 100;
    }
}

public class HospitalBilling {
    public static void main(String[] args) {
        Patient p1 = new Patient("Arun");
        Patient p2 = new Patient("Meena");
        Patient p3 = new Patient("Karthik");

        Doctor d1 = new Doctor("Dr. Kumar", "General");
        Doctor d2 = new Doctor("Dr. Priya", "Cardiology");
        Doctor d3 = new Doctor("Dr. Anand", "Emergency");

        // Task 4: visits stored in an array
        Visit[] visits = {
            new OutPatientVisit("V101", p1, d1, "Jan", 500, 150),
            new InPatientVisit("V102", p2, d2, "Jan", 3, 2000),
            new EmergencyVisit("V103", p3, d3, "Feb", 4000, 20)
        };

        System.out.println("VISIT BILL SUMMARY");
        System.out.printf("%-8s %-12s %-12s %-12s %10s%n",
                "Visit ID", "Type", "Patient", "Department", "Bill");
        double grandTotal = 0;

        // Polymorphism: one loop calls the overridden calculateBill()
        for (Visit v : visits) {
            System.out.printf("%-8s %-12s %-12s %-12s %10.2f%n",
                    v.getVisitId(), v.getVisitType(), v.patient.name,
                    v.doctor.department, v.calculateBill());
            grandTotal += v.calculateBill();
        }
        System.out.printf("Grand Total: %.2f%n", grandTotal);

        // Task 3: overloaded calculateBill()
        System.out.printf("V101 bill after 10%% discount: %.2f%n",
                visits[0].calculateBill(10));

        // 2D array: rows = departments; columns = Jan, Feb
        String[] departments = {"General", "Cardiology", "Emergency"};
        String[] months = {"Jan", "Feb"};
        double[][] totals = new double[3][2];

        for (Visit v : visits) {
            int row = -1, col = -1;
            for (int i = 0; i < departments.length; i++)
                if (departments[i].equals(v.doctor.department)) row = i;
            for (int j = 0; j < months.length; j++)
                if (months[j].equals(v.month)) col = j;
            if (row >= 0 && col >= 0) totals[row][col] += v.calculateBill();
        }

        System.out.println("\\nDEPARTMENT-WISE MONTHLY TOTALS");
        System.out.printf("%-12s %10s %10s%n", "Department", "Jan", "Feb");
        for (int i = 0; i < departments.length; i++)
            System.out.printf("%-12s %10.2f %10.2f%n",
                    departments[i], totals[i][0], totals[i][1]);
    }
}
