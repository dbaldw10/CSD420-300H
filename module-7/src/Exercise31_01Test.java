/* Dallas Baldwin - CSD 420 Module 7: verifies external CSS and circle layout. */
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.Objects;

public class Exercise31_01Test {
    public static void main(String[] args) throws Exception {
        try {
            startJavaFX();
            testCircleStyles();
            System.out.println("PASS: All circle layout and CSS checks passed.");
        } finally {
            Platform.exit();
        }
    }

    private static void assertTrue(boolean condition) {
        if (!condition) throw new AssertionError("Expected true");
    }

    private static void assertEquals(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    static void startJavaFX() throws Exception {
        CountDownLatch ready = new CountDownLatch(1);
        Platform.startup(ready::countDown);
        assertTrue(ready.await(10, TimeUnit.SECONDS));
    }

    /** Checks the actual CSS-computed colors, not just the CSS names. */
    static void testCircleStyles() throws Exception {
        FutureTask<Void> task = new FutureTask<>(() -> {
            Scene scene = Exercise31_01.createScene();
            Pane pane = (Pane) scene.getRoot();
            pane.applyCss();
            List<Circle> circles = pane.getChildren().stream()
                    .filter(Circle.class::isInstance).map(Circle.class::cast).toList();
            assertEquals(4, circles.size());
            assertEquals(1, scene.getStylesheets().size());
            for (int i = 0; i < 2; i++) {
                assertTrue(circles.get(i).getStyleClass().contains("plaincircle"));
                assertEquals(Color.WHITE, circles.get(i).getFill());
                assertEquals(Color.BLACK, circles.get(i).getStroke());
            }
            assertEquals("redcircle", circles.get(2).getId());
            assertEquals(Color.RED, circles.get(2).getFill());
            assertEquals("greencircle", circles.get(3).getId());
            assertEquals(Color.GREEN, circles.get(3).getFill());
            for (int i = 0; i < circles.size(); i++) {
                assertEquals(30.0, circles.get(i).getRadius());
                assertEquals(128.0, circles.get(i).getCenterY());
                assertEquals(51.0 + 68 * i, circles.get(i).getCenterX());
            }
            return null;
        });
        Platform.runLater(task);
        task.get(10, TimeUnit.SECONDS);
    }
}
