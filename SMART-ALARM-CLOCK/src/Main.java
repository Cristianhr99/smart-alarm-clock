import java.time.LocalTime;
import java.util.List;

import model.Alarm;
import model.AlarmManager;
import model.MathChallenge;
import model.SoundProfile;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== SMART ALARM CLOCK ===\n");

        AlarmManager alarmManager = new AlarmManager();

        SoundProfile defaultSound =
                new SoundProfile("Radio Melody", 85);

        // Alarmas de prueba
        Alarm gymAlarm = new Alarm(
                "1",
                LocalTime.of(7, 30),
                "Ir al gimnasio",
                defaultSound
        );

        MathChallenge examChallenge = new MathChallenge();

        Alarm examAlarm = new Alarm(
                "2",
                LocalTime.of(7, 32),
                "Examen importante",
                defaultSound,
                examChallenge
        );

        alarmManager.addAlarm(gymAlarm);
        alarmManager.addAlarm(examAlarm);

        System.out.println("Alarmas registradas: "
                + alarmManager.getActiveAlarms().size());

        System.out.println("----------------------------------");

        LocalTime simulatedTime = LocalTime.of(7, 29);

        for (int minute = 0; minute < 5; minute++) {

            System.out.println("Hora simulada: " + simulatedTime);

            List<Alarm> triggeredAlarms =
                    alarmManager.checkAlarms(simulatedTime);

            for (Alarm alarm : triggeredAlarms) {

                System.out.println(
                        ">>> ALARMA ACTIVADA: "
                        + alarm.getLabel()
                );

                alarmManager
                        .getStatistics()
                        .incrementAlarmsTriggered();

                if (alarm.hasChallenge()) {

                    System.out.println(
                            "Reto: "
                            + alarm.getMathChallenge().getQuestion()
                    );

                    int wrongAnswer = 99;

                    System.out.println(
                            "Respuesta introducida: "
                            + wrongAnswer
                    );

                    alarmManager
                            .getStatistics()
                            .incrementFailedChallenges();

                    System.out.println(
                            "Respuesta incorrecta. La alarma continúa."
                    );

                    System.out.println(
                            "El usuario introduce la respuesta correcta."
                    );

                    System.out.println(
                            "Alarma desactivada correctamente."
                    );

                } else {

                    System.out.println(
                            "Alarma estándar desactivada."
                    );
                }
            }

            simulatedTime = simulatedTime.plusMinutes(1);

            System.out.println("----------------------------------");
        }

        // Prueba de modo vacaciones
        System.out.println("\nActivando modo vacaciones...");

        alarmManager.setVacationMode(true);

        List<Alarm> vacationTest =
                alarmManager.checkAlarms(
                        LocalTime.of(7, 30)
                );

        if (vacationTest.isEmpty()) {

            System.out.println(
                    "Modo vacaciones funcionando correctamente."
            );

        } else {

            System.out.println(
                    "Error: se detectó una alarma activa."
            );
        }

        System.out.println("\n"
                + alarmManager.getStatistics().generateReport());
    }
}