package model;

import java.time.LocalTime;

public class Alarm {

    private String id;
    private LocalTime time;
    private String label;
    private boolean active;

    private SoundProfile soundProfile;
    private MathChallenge mathChallenge;

    // Constructor para alarma normal
    public Alarm(String id, LocalTime time, String label, SoundProfile soundProfile) {

        if (time == null) {
            throw new IllegalArgumentException("La hora no puede ser nula");
        }

        this.id = id;
        this.time = time;
        this.label = label;
        this.soundProfile = soundProfile;
        this.active = true;
    }

    // Constructor para alarma con reto matemático
    public Alarm(
            String id,
            LocalTime time,
            String label,
            SoundProfile soundProfile,
            MathChallenge mathChallenge) {

        this(id, time, label, soundProfile);
        this.mathChallenge = mathChallenge;
    }

    // Método auxiliar
    public boolean hasChallenge() {
        return mathChallenge != null;
    }

    // Getters

    public String getId() {
        return id;
    }

    public LocalTime getTime() {
        return time;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public SoundProfile getSoundProfile() {
        return soundProfile;
    }

    public MathChallenge getMathChallenge() {
        return mathChallenge;
    }

    // Setters

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setSoundProfile(SoundProfile soundProfile) {
        this.soundProfile = soundProfile;
    }
}