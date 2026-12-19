package eductive.model;

/**
 * A moving disk. All particles share the same radius and mass, so an elastic
 * collision between any two of them simply exchanges the velocity component
 * along the collision normal.
 */
public class Particle {

    private double x;
    private double y;
    private double vx;
    private double vy;
    private final double radius;
    private final ParticleColor color;

    public Particle(double x, double y, double vx, double vy, double radius, ParticleColor color) {
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
        this.radius = radius;
        this.color = color;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getVx() {
        return vx;
    }

    public double getVy() {
        return vy;
    }

    public double getRadius() {
        return radius;
    }

    public ParticleColor getColor() {
        return color;
    }

    public void move(double dtSeconds) {
        x += vx * dtSeconds;
        y += vy * dtSeconds;
    }

    public void bounceOffWalls(double width, double height) {
        if (x - radius < 0) {
            x = radius;
            vx = -vx;
        } else if (x + radius > width) {
            x = width - radius;
            vx = -vx;
        }

        if (y - radius < 0) {
            y = radius;
            vy = -vy;
        } else if (y + radius > height) {
            y = height - radius;
            vy = -vy;
        }
    }

    public double distanceTo(double otherX, double otherY) {
        return Math.hypot(otherX - x, otherY - y);
    }

    public boolean collidesWith(Particle other) {
        return distanceTo(other.x, other.y) < radius + other.radius;
    }

    /**
     * Separates the two particles so they no longer overlap, then applies an
     * elastic bounce (equal masses: the normal velocity components are swapped).
     */
    public void resolveCollision(Particle other) {
        double dx = other.x - x;
        double dy = other.y - y;
        double distance = Math.hypot(dx, dy);
        if (distance == 0) {
            distance = 0.01;
            dx = 0.01;
        }

        double nx = dx / distance;
        double ny = dy / distance;

        double overlap = radius + other.radius - distance;
        if (overlap > 0) {
            x -= nx * overlap / 2;
            y -= ny * overlap / 2;
            other.x += nx * overlap / 2;
            other.y += ny * overlap / 2;
        }

        double relativeVelocityAlongNormal = (other.vx - vx) * nx + (other.vy - vy) * ny;
        if (relativeVelocityAlongNormal > 0) {
            return;
        }

        vx += relativeVelocityAlongNormal * nx;
        vy += relativeVelocityAlongNormal * ny;
        other.vx -= relativeVelocityAlongNormal * nx;
        other.vy -= relativeVelocityAlongNormal * ny;
    }
}
