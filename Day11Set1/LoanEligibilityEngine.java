package com.assignment.loan;

import java.util.List;

public class LoanEligibilityEngine {

    private static final int DAILY_APPROVAL_LIMIT = 4;

    // Applicant is a record: a compact immutable data carrier.
    record Applicant(String name, int age, double monthlyIncome, double emi,
                    int creditScore, String employmentType, int existingLoans) {}

    // JDK 25 enhanced switch expression with type patterns and guards.
    record CreditProfile(String band, double interestRate, String product) {}

    static CreditProfile getCreditProfile(Integer score) {
        return switch (score) {
            case null -> new CreditProfile("INVALID", 0.0, "Not Available");
            case Integer s when s >= 750 && s <= 900 ->
                    new CreditProfile("EXCELLENT", 8.5, "Premium Personal Loan");
            case Integer s when s >= 700 && s < 750 ->
                    new CreditProfile("GOOD", 10.0, "Standard Personal Loan");
            case Integer s when s >= 650 && s < 700 ->
                    new CreditProfile("FAIR", 12.5, "Secured Personal Loan");
            case Integer s when s >= 300 && s < 650 ->
                    new CreditProfile("LOW", 15.0, "High-Risk Loan");
            default -> new CreditProfile("INVALID", 0.0, "Not Available");
        };
    }

    static String evaluate(Applicant applicant) {
        // Rule 1: Age band
        if (applicant.age() < 0 || applicant.age() < 21 || applicant.age() > 60) {
            return "REJECTED - Age";
        }

        // Edge case: income must be positive before calculating the ratio.
        if (applicant.monthlyIncome() <= 0 || applicant.emi() < 0) {
            return "INVALID - Income/EMI";
        }

        // Rule 2: Income-to-EMI ratio (assumption: income / EMI must be >= 3).
        // If EMI is zero, there is no existing monthly EMI burden.
        double incomeToEmiRatio = applicant.emi() == 0
                ? Double.POSITIVE_INFINITY
                : applicant.monthlyIncome() / applicant.emi();

        if (incomeToEmiRatio < 3.0) {
            return "REJECTED - EMI Ratio";
        }

        // Rule 3: Credit-score band
        CreditProfile profile = getCreditProfile(applicant.creditScore());
        if (profile.band().equals("INVALID")) {
            return "INVALID - Credit Score";
        }

        // Rule 4: Employment type (assumption: Salaried or Self-Employed).
        if (!(applicant.employmentType().equalsIgnoreCase("Salaried")
                || applicant.employmentType().equalsIgnoreCase("Self-Employed"))) {
            return "REJECTED - Employment";
        }

        // Rule 5: Existing-loan limit (assumption: maximum 2 existing loans).
        if (applicant.existingLoans() < 0 || applicant.existingLoans() > 2) {
            return "REJECTED - Existing Loans";
        }

        // Rule 6: Final decision. Assumption: credit score must be >= 650.
        if (applicant.creditScore() >= 650) {
            return "APPROVED";
        } else {
            return "REJECTED - Credit Score";
        }
    }

    public static void main(String[] args) {
        var applicants = List.of(
                new Applicant("Ananya", 28, 60000, 15000, 780, "Salaried", 1),
                
                new Applicant("Charan", 42, 50000, 12000, 680, "Self-Employed", 2),
                new Applicant("Divya", -5, 40000, 8000, 760, "Salaried", 0),
                new Applicant("Eshan", 31, 0, 0, 740, "Salaried", 0),
                new Applicant("Farah", 29, 55000, 10000, 920, "Salaried", 1),
                new Applicant("Gokul", 45, 70000, 15000, 710, "Salaried", 1),
                new Applicant("Hari", 38, 80000, 15000, 800, "Contract", 0),
                new Applicant("Isha", 27, 65000, 10000, 750, "Salaried", 3),
                new Applicant("Jaya", 50, 90000, 20000, 770, "Self-Employed", 1),
                new Applicant("Kiran", 33, 72000, 16000, 790, "Salaried", 1)
        );

        int approved = 0;
        System.out.printf("%-4s %-12s %-5s %-12s %-8s %-15s %-8s %-24s%n",
                "No.", "Applicant", "Age", "Income", "Score", "Employment", "Loans", "Decision");
        System.out.println("-----------------------------------------------------------------------------------------------");

        for (int i = 0; i < applicants.size(); i++) {
            var applicant = applicants.get(i);

            // Continue skips an invalid record and proceeds to the next applicant.
            if (applicant.age() < 0 || applicant.monthlyIncome() <= 0
                    || applicant.creditScore() < 300 || applicant.creditScore() > 900) {
                String invalidDecision = evaluate(applicant);
                System.out.printf("%-4d %-12s %-5d %-12.0f %-8d %-15s %-8d %-24s%n",
                        i + 1, applicant.name(), applicant.age(), applicant.monthlyIncome(),
                        applicant.creditScore(), applicant.employmentType(),
                        applicant.existingLoans(), invalidDecision);
                continue;
            }

            String decision = evaluate(applicant);
            System.out.printf("%-4d %-12s %-5d %-12.0f %-8d %-15s %-8d %-24s%n",
                    i + 1, applicant.name(), applicant.age(), applicant.monthlyIncome(),
                    applicant.creditScore(), applicant.employmentType(),
                    applicant.existingLoans(), decision);

            if (decision.equals("APPROVED")) {
                approved++;
                if (approved >= DAILY_APPROVAL_LIMIT) {
                    System.out.println("Daily approval limit reached. Remaining applicants are not processed.");
                    break;
                }
            }
        }

        System.out.println("\nCredit profile examples:");
        for (int score : new int[]{780, 720, 680, 610, 920}) {
            var profile = getCreditProfile(score);
            System.out.printf("Score %d -> %-10s | %.1f%% | %s%n",
                    score, profile.band(), profile.interestRate(), profile.product());
        }
    }
}
