package eductive.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Owns every particle and the rules that move them: wall bounces, pairwise
 * collisions and the pause state. Knows nothing about how it is displayed.
 */
public class Simulation {

    public static final double PARTICLE_RADIUS = 8.0;
    private static final double PARTICLE_SPEED = 150.0;

    private final double width;
    private final double height;
    private final List<Particle> particles = new ArrayList<>();
    private boolean paused;

    public Simulation(double width, double height, int particleCount) {
        this.width = width;
        this.height = height;
        Random random = new Random();
        for (int i = 0; i < particleCount; i++) {
            particles.add(spawnParticle(random));
        }
    }

    public List<Particle> getParticles() {
        return Collections.unmodifiableList(particles);
    }

    public boolean isPaused() {
        return paused;
    }

    public void togglePause() {
        paused = !paused;
    }

    public void update(double dtSeconds) {
        if (paused) {
            return;
        }

        for (Particle particle : particles) {
            particle.move(dtSeconds);
            particle.bounceOffWalls(width, height);
        }

        for (int i = 0; i < particles.size(); i++) {
            Particle a = particles.get(i);
            particles.stream()
                    .skip(i + 1L)
                    .filter(a::collidesWith)
                    .forEach(a::resolveCollision);
        }
    }

    /** Sum of the squared speeds of every particle; constant over time if collisions are correct. */
    public double totalSquaredSpeed() {
        return particles.stream()
                .mapToDouble(p -> p.getVx() * p.getVx() + p.getVy() * p.getVy())
                .sum();
    }

    private Particle spawnParticle(Random random) {
        double x;
        double y;
        do {
            x = PARTICLE_RADIUS + random.nextDouble() * (width - 2 * PARTICLE_RADIUS);
            y = PARTICLE_RADIUS + random.nextDouble() * (height - 2 * PARTICLE_RADIUS);
        } while (overlapsExisting(x, y));

        double angle = random.nextDouble() * 2 * Math.PI;
        double vx = Math.cos(angle) * PARTICLE_SPEED;
        double vy = Math.sin(angle) * PARTICLE_SPEED;

        return new Particle(x, y, vx, vy, PARTICLE_RADIUS, ParticleColor.random(random));
    }

    private boolean overlapsExisting(double x, double y) {
        return particles.stream().anyMatch(p -> p.distanceTo(x, y) < 2 * PARTICLE_RADIUS);
    }
}
