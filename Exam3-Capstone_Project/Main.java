package com.mycompany.hospitaltriage;

public class Main {

    private static void check(String name, boolean result) {
        System.out.println(name + ": " + (result ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {

        System.out.println("Hospital Emergency Room Triage");
        System.out.println("SDLC Phase 4 - Testing");
        System.out.println("==============================");

        // Normal Test
        TriageSystem normal = new TriageSystem();

        normal.addPatient(new Patient("P001", "Alice", 3, 0));
        normal.addPatient(new Patient("P002", "Bob", 1, 0));
        normal.addPatient(new Patient("P003", "Charlie", 2, 0));

        Patient first = normal.treatNextPatient();

        check("Normal Test - Highest Priority",
                first != null && first.getId().equals("P002"));

        check("Normal Test - Remaining Patients",
                normal.size() == 2);

        // Empty Test
        TriageSystem empty = new TriageSystem();

        check("Empty Test - Empty Queue",
                empty.isEmpty());

        check("Empty Test - Treat Patient",
                empty.treatNextPatient() == null);

        // Edge Case - Priority Tie
        TriageSystem edge = new TriageSystem();

        edge.addPatient(new Patient("P004", "David", 2, 0));
        edge.advanceTime(1);
        edge.addPatient(new Patient("P005", "Emma", 2, 1));

        Patient tied = edge.treatNextPatient();

        check("Edge Case - Priority Tie",
                tied != null && tied.getId().equals("P004"));

        check("Edge Case - Missing Patient",
                edge.getPatient("P999") == null);

        System.out.println("==============================");
        System.out.println("Testing Completed");
    }
}
