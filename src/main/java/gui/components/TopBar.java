package gui.components;

import gui.LoginView;
import gui.MainApp;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;
import service.AuthService;
import service.ProfileService;
import model.UserProfile;

public class TopBar {

    public static HBox create(Stage stage, AuthService auth,
                              ProfileService profileService, MainApp app){

        String id = auth.getCurrentUserId();
        UserProfile profile = profileService.getProfile(id);

        // ===== LEFT TEXT =====
        Label userInfo = new Label(
                "Student ID: " + id + "   |   " +
                        profile.getName() + " (" + profile.getNickName() + ")"
        );
        userInfo.getStyleClass().add("topbar-text");

        // ===== LOGOUT BUTTON =====
        Button logoutBtn = new Button("Logout \uD83D\uDEAA ");
        logoutBtn.getStyleClass().add("logout-btn");

        logoutBtn.setOnAction(e -> {
            new LoginView(auth, profileService, app).show(stage);
        });

        // spacer ดันปุ่มไปขวา
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox bar = new HBox(20, userInfo, spacer, logoutBtn);
        bar.setPadding(new Insets(15));
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.getStyleClass().add("topbar");

        return bar;
    }
}
