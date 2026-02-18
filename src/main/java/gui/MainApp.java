package gui;

import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import service.AuthService;
import service.ProfileService;
import service.RoommateMatcher;
import gui.components.TopBar;

public class MainApp extends Application {
    private AuthService auth = new AuthService();
    private ProfileService profileService = new ProfileService();
    private RoommateMatcher matcher = new RoommateMatcher();

    public ProfileService getProfileService(){
        return profileService;
    }



    @Override
    public void start(Stage stage) {

        new SplashScreen().show(stage, () -> showLogin(stage));
    }
    private void showLogin(Stage stage) {
        new LoginView(auth, profileService, this).show(stage);
    }


    public void showHome(Stage stage){

        String id = auth.getCurrentUserId();

        // ⭐ ถ้ายังไม่มีโปรไฟล์ → ไปกรอกก่อน
        if(!profileService.hasProfile(id)){
            new MyProfileView(auth, profileService, this).show(stage);
            return;
        }

        // ===== HOME UI =====
        Label title = new Label("RoomMatch+");
        title.getStyleClass().add("title");

        Label subtitle = new Label("Find your perfect roommate 💜");
        subtitle.getStyleClass().add("subtitle");

        Button myProfileBtn = new Button("👤 My Profile");
        Button viewUsersBtn = new Button("👥 View Users");
        Button findMatchBtn = new Button("💖 Find Matches");

        myProfileBtn.getStyleClass().add("main-btn");
        viewUsersBtn.getStyleClass().add("main-btn");
        findMatchBtn.getStyleClass().add("main-btn");

//        Button exportBtn = new Button("📄 Export to Sheet");
//        exportBtn.getStyleClass().add("main-btn");

//        exportBtn.setOnAction(e -> {
//            profileService.exportProfilesToCSV();
//            auth.exportAccountsToCSV();
//            new Alert(Alert.AlertType.INFORMATION,
//                    "Exported to profiles.csv & accounts.csv").show();
//        });



        VBox card = new VBox(20, myProfileBtn, viewUsersBtn, findMatchBtn);
        card.getStyleClass().add("glass-card");
        card.setAlignment(Pos.CENTER);

        VBox rootContent = new VBox(25, title, subtitle, card);
        rootContent.setAlignment(Pos.CENTER);
        rootContent.setMaxWidth(500);

        // ⭐ เอาเนื้อหน้า Home ไปใส่ใน StackPane ก่อน
        StackPane contentWrapper = new StackPane(rootContent);
        contentWrapper.setPrefHeight(650); // กันโดนบีบ

// ⭐ สร้างหน้าใหม่ที่มี TopBar + Content
        VBox page = new VBox(
                TopBar.create(stage, auth, profileService, this),
                contentWrapper
        );

        Scene scene = new Scene(page, 1000, 700);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        // ⭐ เปลี่ยนปุ่มทั้งหมด
        myProfileBtn.setOnAction(e ->
                new MyProfileView(auth, profileService, this).show(stage)
        );

        viewUsersBtn.setOnAction(e ->
                new ViewUsersView(profileService, auth, this).show(stage)
        );

        findMatchBtn.setOnAction(e ->
                new FindMatchView(profileService, auth, this).show(stage)
        );

        stage.setScene(scene);
        stage.setTitle("Home");
        stage.show();
    }


    private void fadeIn(Node node) {
        FadeTransition ft = new FadeTransition(Duration.seconds(1), node);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();
    }



    public static void main(String[] args) {
        launch(args);
    }
}
