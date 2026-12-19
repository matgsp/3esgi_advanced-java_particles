package eductive.model;

import java.util.Random;

/**
 * An RGB color, independent of any display technology.
 */
public final class ParticleColor {

    private final int red;
    private final int green;
    private final int blue;

    public ParticleColor(int red, int green, int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
    }

    public int getRed() {
        return red;
    }

    public int getGreen() {
        return green;
    }

    public int getBlue() {
        return blue;
    }

    /**
     * Picks a bright, saturated random color (HSB-like, hue drawn at random).
     */
    public static ParticleColor random(Random random) {
        double hue = random.nextDouble() * 360.0;
        double saturation = 0.8;
        double brightness = 1.0;
        return fromHsb(hue, saturation, brightness);
    }

    private static ParticleColor fromHsb(double hue, double saturation, double brightness) {
        double c = brightness * saturation;
        double x = c * (1 - Math.abs((hue / 60.0) % 2 - 1));
        double m = brightness - c;

        double r;
        double g;
        double b;
        if (hue < 60) {
            r = c; g = x; b = 0;
        } else if (hue < 120) {
            r = x; g = c; b = 0;
        } else if (hue < 180) {
            r = 0; g = c; b = x;
        } else if (hue < 240) {
            r = 0; g = x; b = c;
        } else if (hue < 300) {
            r = x; g = 0; b = c;
        } else {
            r = c; g = 0; b = x;
        }

        return new ParticleColor(
                (int) Math.round((r + m) * 255),
                (int) Math.round((g + m) * 255),
                (int) Math.round((b + m) * 255));
    }
}
