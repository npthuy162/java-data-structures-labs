package com.mycompany.hospitaltriage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

public class TriageSystem {

    private final PriorityQueue<Patient> waitingQueue;
    private final ArrayList<Patient> waitingList;
    private final HashMap<String, Patient> patientsById;

    private final int agingThresholdMinutes;
    private long currentMinute;

    public TriageSystem(int threshold) {

        if (threshold <= 0) {
            throw new IllegalArgumentException(
                    "Threshold must be positive.");
        }

        agingThresholdMinutes = threshold;
        currentMinute = 0;

        waitingQueue = new PriorityQueue<>(
                Comparator.comparingInt(
                        Patient::getEffectivePriority)
                .thenComparingLong(
                        Patient::getArrivalMinute)
                .thenComparing(Patient::getId)
        );

        waitingList = new ArrayList<>();
        patientsById = new HashMap<>();
    }

    // Add a new patient
    public boolean addPatient(Patient patient) {

        if (patient == null
                || patientsById.containsKey(patient.getId())
                || patient.getArrivalMinute() > currentMinute) {
            return false;
        }

        patient.updatePriority(
                currentMinute, agingThresholdMinutes);

        waitingQueue.offer(patient);
        waitingList.add(patient);
        patientsById.put(patient.getId(), patient);

        return true;
    }

    // Treat the highest-priority patient
    public Patient treatNextPatient() {

        refreshPriorities();

        Patient patient = waitingQueue.poll();

        if (patient == null) {
            return null;
        }

        waitingList.remove(patient);
        patientsById.remove(patient.getId());

        return patient;
    }

    // Search for a patient by ID
    public Patient getPatient(String id) {
        return patientsById.get(id);
    }

    // Return a copy of the waiting list
    public List<Patient> getWaitingPatients() {
        return new ArrayList<>(waitingList);
    }

    // Advance the simulated clock
    public void advanceTime(long minutes) {

        if (minutes < 0) {
            throw new IllegalArgumentException(
                    "Time cannot be negative.");
        }

        currentMinute = Math.addExact(currentMinute, minutes);
    }

    // Update aging priorities and rebuild the queue
    public void refreshPriorities() {

        waitingQueue.clear();

        for (Patient patient : waitingList) {

            patient.updatePriority(
                    currentMinute,
                    agingThresholdMinutes);

            waitingQueue.offer(patient);
        }
    }

    // Return the number of waiting patients
    public int getWaitingCount() {
        return waitingList.size();
    }
}
