package eductive.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class SimulationTest {

    @Test
    public void particlesStayInBoundsAndCountIsStable() {
        Simulation simulation = new Simulation(800, 600, 150);

        for (int step = 0; step < 1000; step++) {
            simulation.update(1.0 / 60.0);
        }

        assertEquals(150, simulation.getParticles().size());
        for (Particle particle : simulation.getParticles()) {
            double radius = particle.getRadius();
            assertTrue(particle.getX() - radius >= -1e-6);
            assertTrue(particle.getX() + radius <= 800 + 1e-6);
            assertTrue(particle.getY() - radius >= -1e-6);
            assertTrue(particle.getY() + radius <= 600 + 1e-6);
        }
    }

    @Test
    public void totalSquaredSpeedIsConserved() {
        Simulation simulation = new Simulation(800, 600, 150);
        double initial = simulation.totalSquaredSpeed();

        for (int step = 0; step < 1000; step++) {
            simulation.update(1.0 / 60.0);
        }

        assertEquals(initial, simulation.totalSquaredSpeed(), 1e-6 * initial);
    }
}
