/*
 * Dallas Baldwin CSD 420 - Three Threads Programming Assignment November 30, 2026
 */

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import java.util.Random;

public class BaldwinThreeThreads extends Application {
    private static final int CHARACTER_COUNT = 10000;

    @Override
    public void start(Stage stage) {
        TextArea textArea = new TextArea();
        textArea.setEditable(false);
        textArea.setWrapText(true);

        stage.setTitle("Baldwin Three Threads");
        stage.setScene(new Scene(textArea, 800, 500));
        stage.show();

        Thread letters = new Thread(() -> printCharacters(textArea,
                "abcdefghijklmnopqrstuvwxyz"), "Letters");

        Thread digits = new Thread(() -> printCharacters(textArea,
                "0123456789"), "Digits");

        Thread symbols = new Thread(() -> printCharacters(textArea,
                "!@#$%&*^"), "Symbols");

        letters.setDaemon(true);
        digits.setDaemon(true);
        symbols.setDaemon(true);

        letters.start();
        digits.start();
        symbols.start();
    }

    private void printCharacters(TextArea textArea, String characters) {
        Random random = new Random();

        for (int i = 0; i < CHARACTER_COUNT; i++) {
            char character = characters.charAt(
                    random.nextInt(characters.length()));

            Platform.runLater(() ->
                    textArea.appendText(String.valueOf(character)));

            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
    public static void main(String[] args) {
        launch(args);
    }
}