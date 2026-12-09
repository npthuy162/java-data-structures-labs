package com.mycompany.hospitaltriage;

import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Comparator;

public class TriageSystem {

    private final PriorityQueue<Patient> waitingQueue;
    private ArrayList<Patient> waitingList;
    private HashMap<String, Patient> patientsById;

    private int agingThresholdMinutes;
    private int currentMinute;

    public TriageSystem() {
        agingThresholdMinutes = 15;
        currentMinute = 0;

        Comparator<Patient> comparator =
            Comparator.comparingInt(Patient::getEffectivePriority)
                .thenComparingInt(Patient::getArrivalMinute)
                .thenComparing(Patient::getId);

        waitingQueue = new PriorityQueue<>(comparator);
        waitingList = new ArrayList<>();
        patientsById = new HashMap<>();
    }

    // Add patient to emergency room
    public void addPatient(Patient patient) {

        if (patientsById.containsKey(patient.getId())) {
            System.out.println("Duplicate patient ID!");
            return;
        }

        patient.updatePriority(
                currentMinute, agingThresholdMinutes);

        waitingQueue.offer(patient);
        waitingList.add(patient);
        patientsById.put(patient.getId(), patient);

        System.out.println("Added: " + patient.getName());
    }

    // PHASE 3: Remove highest-priority patient
    public Patient treatNextPatient() {

        if (waitingQueue.isEmpty()) {
            System.out.println("No patients waiting.");
            return null;
        }

        refreshPriorities();

        // Poll removes the minimum numeric priority
        Patient next = waitingQueue.poll();

        waitingList.remove(next);
        patientsById.remove(next.getId());

        System.out.println("Treating: " + next.getName()
                + " | Priority: "
                + next.getEffectivePriority());

        return next;
    }

    // Recalculate priorities and rebuild heap
    public void refreshPriorities() {

        waitingQueue.clear();

        for (Patient patient : waitingList) {
            patient.updatePriority(
                    currentMinute, agingThresholdMinutes);

            waitingQueue.offer(patient);
        }
    }

    // Simulate time passing
    public void advanceTime(int minutes) {

        if (minutes < 0) {
            throw new IllegalArgumentException(
                    "Minutes cannot be negative");
        }

        currentMinute += minutes;
        refreshPriorities();

        System.out.println("Time advanced by "
                + minutes + " minutes.");
    }

    // Search patient by ID
    public Patient getPatient(String id) {
        return patientsById.get(id);
    }

    public boolean isEmpty() {
        return waitingQueue.isEmpty();
    }

    public int size() {
        return waitingQueue.size();
    }
}
