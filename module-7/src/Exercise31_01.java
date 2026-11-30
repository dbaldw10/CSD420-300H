import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import java.util.Objects;

public class Exercise31_01 extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Exercise31_01");
        stage.setScene(createScene());
        stage.show();
    }

    /** Creates the four circles and loads their styles from mystyle.css. */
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
        scene.getStylesheets().add(Objects.requireNonNull(
                Exercise31_01.class.getResource("/mystyle.css")).toExternalForm());
        return scene;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
