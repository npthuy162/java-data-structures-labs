package com.mycompany.hospitaltriage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TriageSystemTest {

    @Test
    public void testNormalPriority() {
        TriageSystem system = new TriageSystem();

        system.addPatient(new Patient("P001", "Alice", 3, 0));
        system.addPatient(new Patient("P002", "Bob", 1, 0));
        system.addPatient(new Patient("P003", "Charlie", 2, 0));

        assertEquals("P002", system.treatNextPatient().getId());
        assertEquals(2, system.size());
    }

    @Test
    public void testEmptyQueue() {
        TriageSystem system = new TriageSystem();

        assertTrue(system.isEmpty());
        assertEquals(0, system.size());
        assertNull(system.treatNextPatient());
    }

    @Test
    public void testPriorityTie() {
        TriageSystem system = new TriageSystem();

        system.addPatient(new Patient("P004", "David", 2, 0));
        system.advanceTime(1);
        system.addPatient(new Patient("P005", "Emma", 2, 1));

        assertEquals("P004", system.treatNextPatient().getId());
    }

    @Test
    public void testMissingPatient() {
        TriageSystem system = new TriageSystem();

        assertNull(system.getPatient("P999"));
    }
}
