package eductive.view;

import java.util.ArrayList;
import java.util.List;

import eductive.model.Particle;
import eductive.model.ParticleColor;
import eductive.model.Simulation;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Screen;
import javafx.stage.Stage;

/**
 * Entry point: builds the simulation, draws one circle per particle and
 * keeps them in sync on every animation frame. All decisions (movement,
 * bounces, collisions) live in {@link Simulation}; this class only reads it.
 */
public class ParticlesApp extends Application {

    private static final int PARTICLE_COUNT = 150;

    @Override
    public void start(Stage stage) {
        Rectangle2D bounds = Screen.getPrimary().getBounds();
        double width = bounds.getWidth();
        double height = bounds.getHeight();

        Simulation simulation = new Simulation(width, height, PARTICLE_COUNT);

        Pane root = new Pane();
        root.setStyle("-fx-background-color: black;");

        List<Particle> particles = simulation.getParticles();
        List<Circle> circles = new ArrayList<>();
        for (Particle particle : particles) {
            Circle circle = new Circle(particle.getX(), particle.getY(),
                    particle.getRadius(), toFxColor(particle.getColor()));
            circles.add(circle);
            root.getChildren().add(circle);
        }

        Scene scene = new Scene(root, width, height);

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.SPACE) {
                simulation.togglePause();
            } else if (event.getCode() == KeyCode.ESCAPE) {
                Platform.exit();
            }
        });

        AnimationTimer timer = new AnimationTimer() {
            private long lastNow = -1;

            @Override
            public void handle(long now) {
                if (lastNow < 0) {
                    lastNow = now;
                    return;
                }
                double dtSeconds = (now - lastNow) / 1_000_000_000.0;
                lastNow = now;

                simulation.update(dtSeconds);

                for (int i = 0; i < particles.size(); i++) {
                    Particle particle = particles.get(i);
                    Circle circle = circles.get(i);
                    circle.setCenterX(particle.getX());
                    circle.setCenterY(particle.getY());
                }
            }
        };
        timer.start();

        stage.setTitle("Particles");
        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }

    private static Color toFxColor(ParticleColor color) {
        return Color.rgb(color.getRed(), color.getGreen(), color.getBlue());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
