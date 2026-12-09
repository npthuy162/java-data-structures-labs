package com.mycompany.hospitaltriage;

public class Main {

    public static void main(String[] args) {

        TriageSystem er = new TriageSystem();

        System.out.println("=== HOSPITAL ER TRIAGE SYSTEM ===");

        // Add patients with different severity levels
        er.addPatient(new Patient("P001", "Alice", 3, 0));
        er.addPatient(new Patient("P002", "Bob", 1, 0));
        er.addPatient(new Patient("P003", "Charlie", 5, 0));
        er.addPatient(new Patient("P004", "Diana", 2, 0));

        System.out.println("\n=== INITIAL TREATMENT ===");

        er.treatNextPatient();
        er.treatNextPatient();

        System.out.println("\n=== AGING TEST ===");

        // After 30 minutes, remaining priorities improve
        er.advanceTime(30);

        System.out.println("\n=== REMAINING PATIENTS ===");

        while (!er.isEmpty()) {
            er.treatNextPatient();
        }

        System.out.println("\nAll patients processed.");
    }
}
