package model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class AlarmManager {

    private final List<Alarm> alarms;
    private boolean vacationModeActive;
    private final SleepStatistics statistics;

    public AlarmManager() {
        alarms = new ArrayList<>();
        statistics = new SleepStatistics();
        vacationModeActive = false;
    }

    // Registrar nueva alarma
    public void addAlarm(Alarm alarm) {

        if (alarm == null) {
            throw new IllegalArgumentException("La alarma no puede ser nula");
        }

        alarms.add(alarm);
    }

    // Eliminar alarma por identificador
    public boolean removeAlarm(String id) {

        for (Alarm alarm : alarms) {

            if (alarm.getId().equals(id)) {
                alarms.remove(alarm);
                return true;
            }
        }

        return false;
    }

    // Obtener únicamente alarmas activas
    public List<Alarm> getActiveAlarms() {

        List<Alarm> activeAlarms = new ArrayList<>();

        for (Alarm alarm : alarms) {

            if (alarm.isActive()) {
                activeAlarms.add(alarm);
            }
        }

        return activeAlarms;
    }

    // Comprobar qué alarmas deben sonar
    public List<Alarm> checkAlarms(LocalTime currentTime) {

        List<Alarm> triggered = new ArrayList<>();

        if (vacationModeActive) {
            return triggered;
        }

        for (Alarm alarm : alarms) {

            boolean mustTrigger =
                    alarm.isActive()
                    && alarm.getTime().equals(currentTime);

            if (mustTrigger) {
                triggered.add(alarm);
            }
        }

        return triggered;
    }

    // Devuelve todas las alarmas almacenadas
    public List<Alarm> getAllAlarms() {
        return alarms;
    }

    // Gestión del modo vacaciones

    public boolean isVacationModeActive() {
        return vacationModeActive;
    }

    public void setVacationMode(boolean active) {
        vacationModeActive = active;
    }

    // Estadísticas

    public SleepStatistics getStatistics() {
        return statistics;
    }
}