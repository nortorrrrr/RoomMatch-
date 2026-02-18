package gui;

import javafx.animation.PauseTransition;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SplashScreen {

    public void show(Stage stage, Runnable onFinish) {

        Label title = new Label("RoomMatch+");
        title.getStyleClass().add("title");

        Label subtitle = new Label("Find your perfect roommate 💜");
        subtitle.setStyle("-fx-text-fill:white;");

        VBox splashBox = new VBox(10, title, subtitle);
        splashBox.setAlignment(javafx.geometry.Pos.CENTER);

        StackPane root = new StackPane(splashBox);

        Scene scene = new Scene(root, 1000, 700);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setScene(scene);
        stage.show();

        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(e -> onFinish.run());
        pause.play();
    }
}
