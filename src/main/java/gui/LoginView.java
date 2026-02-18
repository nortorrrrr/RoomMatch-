package gui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import service.AuthService;
import service.ProfileService;

public class LoginView {

    private AuthService auth;
    private ProfileService profileService;
    private MainApp app;


    public LoginView(AuthService auth, ProfileService profileService, MainApp app){
        this.auth = auth;
        this.profileService = profileService;
        this.app = app;
    }


    public void show(Stage stage){

        Label title = new Label("RoomMatch+");
        title.getStyleClass().add("title");

        Label subtitle = new Label("Login to continue");
        subtitle.getStyleClass().add("subtitle");

        // ===== Student ID =====
        Label idLabel = new Label("Student ID");
        idLabel.getStyleClass().add("section-label");

        TextField idField = new TextField();
        idField.setPromptText("10 digit student ID");
        idField.getStyleClass().add("text-field");

        // ===== Password =====
        Label passLabel = new Label("Password");
        passLabel.getStyleClass().add("section-label");

        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");
        passField.getStyleClass().add("text-field");

        Button loginBtn = new Button("Login");
        loginBtn.setPrefWidth(200);
        loginBtn.getStyleClass().add("btn");

        Button registerBtn = new Button("Create Account");
        registerBtn.setPrefWidth(200);
        registerBtn.getStyleClass().add("back-btn");


        // ===== LOGIN LOGIC =====
        loginBtn.setOnAction(e -> {

            String id = idField.getText();
            String pass = passField.getText();

            if(id.isEmpty() || pass.isEmpty()){
                new Alert(Alert.AlertType.ERROR,"Please fill all fields").show();
                return;
            }

            if(!id.matches("\\d{10}")){
                new Alert(Alert.AlertType.ERROR,"Student ID must be 10 digits").show();
                return;
            }

            boolean success = auth.login(id, pass);

            if(success){
                app.showHome(stage);
            }else{
                new Alert(Alert.AlertType.ERROR,
                        "Wrong student ID or password").showAndWait();
            }
        });

        registerBtn.setOnAction(e -> {
            new RegisterView(auth, profileService, app).show(stage);
        });


        // ⭐ กล่อง form ด้านใน (เหมือนหน้า Home)
        VBox form = new VBox(15,
                idLabel, idField,
                passLabel, passField,
                loginBtn,
                registerBtn
        );
        form.setMaxWidth(320);
        form.setAlignment(Pos.CENTER);

        VBox card = new VBox(20, form);
        card.getStyleClass().add("glass-card");
        card.setAlignment(Pos.CENTER);

        VBox rootContent = new VBox(25, title, subtitle, card);
        rootContent.setAlignment(Pos.CENTER);
        rootContent.setMaxWidth(500);

        StackPane root = new StackPane(rootContent);

        Scene scene = new Scene(root, 1000, 700);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Login");
        stage.show();
    }

}
