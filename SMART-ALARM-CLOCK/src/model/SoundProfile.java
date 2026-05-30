package model;

public class SoundProfile {

    private static final int MIN_VOLUME = 0;
    private static final int MAX_VOLUME = 100;

    private String toneName;
    private int volume;

    public SoundProfile(String toneName, int volume) {
        this.toneName = toneName;
        updateVolume(volume);
    }

    // Getters

    public String getToneName() {
        return toneName;
    }

    public int getVolume() {
        return volume;
    }

    // Setter compatible con el código existente
    public void setVolume(int volume) {
        updateVolume(volume);
    }

    // Método interno de validación
    private void updateVolume(int volume) {

        if (volume < MIN_VOLUME || volume > MAX_VOLUME) {
            throw new IllegalArgumentException(
                "El volumen debe estar entre 0 y 100"
            );
        }

        this.volume = volume;
    }

    // Permite modificar el nombre del tono
    public void setToneName(String toneName) {
        this.toneName = toneName;
    }
}