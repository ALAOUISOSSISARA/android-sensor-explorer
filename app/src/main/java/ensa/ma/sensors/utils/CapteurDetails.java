package ensa.ma.sensors.utils;

import android.hardware.Sensor;

public class CapteurDetails {

    public static String afficher(Sensor s) {
        float freqMax = s.getMinDelay() > 0 ? (1_000_000f / s.getMinDelay()) : 0f;

        return "[ Capteur #" + s.getId() + " ]\n"
                + "Nom          : " + s.getName() + "\n"
                + "Fabricant    : " + s.getVendor() + "\n"
                + "Version      : " + s.getVersion() + "\n"
                + "Type         : " + s.getStringType() + "\n"
                + "Int Type     : " + s.getType() + "\n"
                + "Résolution   : " + s.getResolution() + "\n"
                + "Consommation : " + s.getPower() + " mA\n"
                + "Plage max    : " + s.getMaximumRange() + "\n"
                + "Délai min    : " + s.getMinDelay() + " µs\n"
                + "Fréq. max    : " + String.format("%.1f", freqMax) + " Hz\n"
                + "─────────────────────\n";
    }
}