package com.mycompany.hospitaltriage;

public class Patient {

    private String id;
    private String name;
    private int severity;
    private int arrivalMinute;
    private int effectivePriority;

    public Patient(String id, String name,
                   int severity, int arrivalMinute) {

        if (severity < 1 || severity > 5) {
            throw new IllegalArgumentException(
                "Severity must be between 1 and 5");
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

    public int getArrivalMinute() {
        return arrivalMinute;
    }

    public int getEffectivePriority() {
        return effectivePriority;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Aging: improve priority after waiting
    public void updatePriority(int currentMinute,
                               int agingThresholdMinutes) {

        int waitTime = Math.max(0,
                currentMinute - arrivalMinute);

        int improvement = waitTime / agingThresholdMinutes;

        effectivePriority = Math.max(1,
                severity - improvement);
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", severity=" + severity +
                ", effectivePriority=" + effectivePriority +
                ", arrivalMinute=" + arrivalMinute +
                '}';
    }
}
