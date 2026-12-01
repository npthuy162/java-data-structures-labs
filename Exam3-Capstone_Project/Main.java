package com.mycompany.hospitaltriage;

public class Main {

    public static void main(String[] args) {

        TriageSystem triage = new TriageSystem(15);

        System.out.println(
                "=== Hospital Emergency Room Triage ===");

        // Step 1: Add patients
        System.out.println("\nStep 1: Adding Patients");

        triage.addPatient(
                new Patient("P001", "Ava", 4, 0));

        triage.advanceTime(1);

        triage.addPatient(
                new Patient("P002", "Ben", 2, 1));

        triage.advanceTime(1);

        triage.addPatient(
                new Patient("P003", "Chloe", 2, 2));

        // Step 2: Display waiting patients
        System.out.println("\nStep 2: Waiting Patients");

        for (Patient patient : triage.getWaitingPatients()) {
            System.out.println(patient);
        }

        // Step 3: Apply aging
        System.out.println("\nStep 3: Advance Time by 30 Minutes");

        triage.advanceTime(30);
        triage.refreshPriorities();

        for (Patient patient : triage.getWaitingPatients()) {
            System.out.println(patient);
        }

        // Step 4: Treat highest-priority patient
        System.out.println("\nStep 4: Treat Next Patient");

        Patient next = triage.treatNextPatient();

        if (next != null) {
            System.out.println("Treating: " + next.getName());
        }

        // Step 5: Treat remaining patients
        System.out.println("\nStep 5: Treat Remaining Patients");

        while (triage.getWaitingCount() > 0) {

            Patient patient = triage.treatNextPatient();

            System.out.println(
                    "Treating: " + patient.getName());
        }

        System.out.println("\nNo patients are waiting.");
        System.out.println(
                "Waiting Count: " + triage.getWaitingCount());

        System.out.println("\n=== Simulation Completed ===");
    }
}
