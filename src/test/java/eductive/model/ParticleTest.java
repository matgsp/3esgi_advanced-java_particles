package eductive.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ParticleTest {

    @Test
    public void headOnCollisionSwapsVelocities() {
        ParticleColor color = new ParticleColor(255, 255, 255);
        Particle a = new Particle(0, 0, 100, 0, 8, color);
        Particle b = new Particle(15, 0, -40, 0, 8, color);

        a.resolveCollision(b);

        assertEquals(-40, a.getVx(), 1e-9);
        assertEquals(0, a.getVy(), 1e-9);
        assertEquals(100, b.getVx(), 1e-9);
        assertEquals(0, b.getVy(), 1e-9);
    }
}
