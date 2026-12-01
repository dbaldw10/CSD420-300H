/*
 * Dallas Baldwin
 * November 29, 2026
 * CSD 420 - Module 7 Programming Assignment
 * Displays four circles using an external JavaFX CSS stylesheet.
 */
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;

public class Exercise31_01 extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Exercise31_01");
        stage.setScene(createScene());
        stage.show();
    }
    public static Scene createScene() {
        Pane pane = new Pane();
        Rectangle frame = new Rectangle(18, 6, 66, 244);
        frame.getStyleClass().add("frame");
        pane.getChildren().add(frame);

        for (int i = 0; i < 4; i++) {
            Circle circle = new Circle(51 + i * 68, 128, 30);
            if (i < 2) {
                circle.getStyleClass().add("plaincircle");
            } else {
                circle.setId(i == 2 ? "redcircle" : "greencircle");
            }
            pane.getChildren().add(circle);
        }
        Scene scene = new Scene(pane, 300, 254);
        URL stylesheet = Exercise31_01.class.getResource("/mystyle.css");
        if (stylesheet != null) {
            scene.getStylesheets().add(stylesheet.toExternalForm());
        } else {
            Path css = Path.of("mystyle.css").toAbsolutePath();
            if (!Files.isRegularFile(css)) {
                throw new IllegalStateException("Cannot find mystyle.css");
            }
            scene.getStylesheets().add(css.toUri().toString());
        }
        return scene;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
