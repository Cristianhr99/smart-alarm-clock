package model;

public class SleepStatistics {

    private int totalAlarmsTriggered;
    private int totalFailedChallenges;

    public SleepStatistics() {
        resetStatistics();
    }

    // Reinicia todas las estadísticas
    private void resetStatistics() {
        totalAlarmsTriggered = 0;
        totalFailedChallenges = 0;
    }

    // Registrar una alarma activada
    public void incrementAlarmsTriggered() {
        totalAlarmsTriggered++;
    }

    // Registrar un fallo en un reto matemático
    public void incrementFailedChallenges() {
        totalFailedChallenges++;
    }

    // Getters

    public int getTotalAlarmsTriggered() {
        return totalAlarmsTriggered;
    }

    public int getTotalFailedChallenges() {
        return totalFailedChallenges;
    }

    // Genera un informe resumido
    public String generateReport() {

        StringBuilder report = new StringBuilder();

        report.append("=== INFORME DE ESTADÍSTICAS ===\n");
        report.append("Alarmas activadas: ")
              .append(totalAlarmsTriggered)
              .append("\n");

        report.append("Retos fallados: ")
              .append(totalFailedChallenges)
              .append("\n");

        report.append("==============================");

        return report.toString();
    }
}