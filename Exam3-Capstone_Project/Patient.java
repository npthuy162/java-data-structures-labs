package com.mycompany.hospitaltriage;

public class Patient {

    private final String id;
    private String name;
    private final int severity;
    private final long arrivalMinute;
    private int effectivePriority;

    public Patient(String id, String name, int severity,
                   long arrivalMinute) {

        if (severity < 1 || severity > 5) {
            throw new IllegalArgumentException(
                    "Severity must be between 1 and 5.");
        }

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Patient ID cannot be empty.");
        }

        if (arrivalMinute < 0) {
            throw new IllegalArgumentException(
                    "Arrival time cannot be negative.");
        }

        this.id = id;
        this.name = name;
        this.severity = severity;
        this.arrivalMinute = arrivalMinute;
        this.effectivePriority = severity;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSeverity() {
        return severity;
    }

    public long getArrivalMinute() {
        return arrivalMinute;
    }

    public int getEffectivePriority() {
        return effectivePriority;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void updatePriority(long currentMinute,
                               int threshold) {

        if (threshold <= 0) {
            throw new IllegalArgumentException(
                    "Threshold must be positive.");
        }

        long waitMinutes = Math.max(
                0, currentMinute - arrivalMinute);

        long improvement = waitMinutes / threshold;

        effectivePriority = (int) Math.max(
                1, severity - improvement);
    }

    @Override
    public String toString() {
        return "ID: " + id
                + ", Name: " + name
                + ", Severity: " + severity
                + ", Effective Priority: " + effectivePriority
                + ", Arrival: " + arrivalMinute;
    }
}
