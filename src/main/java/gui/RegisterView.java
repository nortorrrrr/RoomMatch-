package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import service.AuthService;
import service.ProfileService;
import model.UserProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RegisterView {

    private AuthService auth;
    private ProfileService profileService;
    private MainApp app;
    private ComboBox<String> facultyComboBox;
    private ComboBox<String> majorComboBox;

    private Map<String, List<String>> facultyMajorMap = new HashMap<>();

    private void initFacultyMajorData() {

        facultyMajorMap.put("Engineering", List.of(
                "Computer Engineering",
                "CEDT",
                "Electrical Engineering",
                "Mechanical Engineering",
                "Civil Engineering"
        ));

        facultyMajorMap.put("Science", List.of(
                "Computer Science",
                "Mathematics",
                "Physics",
                "Chemistry"
        ));

        facultyMajorMap.put("Arts", List.of(
                "English",
                "History",
                "Philosophy"
        ));
    }



    public RegisterView(AuthService auth, ProfileService profileService, MainApp app){
        this.auth = auth;
        this.profileService = profileService;
        this.app = app;
    }


    private Slider createSlider() {
        Slider s = new Slider(1.0,5.0,3.0);
        s.setShowTickLabels(true);
        s.setShowTickMarks(true);
        s.setMajorTickUnit(1);
        s.setSnapToTicks(true);
        return s;
    }





    public void show(Stage stage){

        Label title = new Label("RoomMatch+");
        title.getStyleClass().add("title");

        Label subtitle = new Label("Create new account");
        subtitle.getStyleClass().add("subtitle");

        Label studentIdLabel = new Label("Student ID");
        Label passwordLabel = new Label("Password");
        Label firstNameLabel = new Label("First Name");
        Label lastNameLabel = new Label("Last Name");
        Label nickNameLabel = new Label("Nickname");
        Label genderLabel = new Label("Gender");
        Label birthLabel = new Label("Birth date");
        Label facultyLabel = new Label("Faculty");
        Label majorLabel = new Label("Major");
        Label sleepLabel = new Label("Sleep time");
        Label wakeLabel = new Label("Wake time");
        Label cleanLabel = new Label("Cleanliness");
        Label noiseLabel = new Label("Noise tolerance");
        Label socialLabel = new Label("Social level");
        Label interestLabel = new Label("Interest");
        studentIdLabel.getStyleClass().add("section-label");
        passwordLabel.getStyleClass().add("section-label");
        firstNameLabel.getStyleClass().add("section-label");
        lastNameLabel.getStyleClass().add("section-label");
        nickNameLabel.getStyleClass().add("section-label");
        genderLabel.getStyleClass().add("section-label");
        birthLabel.getStyleClass().add("section-label");
        facultyLabel.getStyleClass().add("section-label");
        majorLabel.getStyleClass().add("section-label");
        sleepLabel.getStyleClass().add("section-label");
        wakeLabel.getStyleClass().add("section-label");
        cleanLabel.getStyleClass().add("section-label");
        noiseLabel.getStyleClass().add("section-label");
        socialLabel.getStyleClass().add("section-label");
        interestLabel.getStyleClass().add("section-label");


        // ===== Account =====
        TextField idField = new TextField();
        idField.setPromptText("Student ID (10 digits)");

        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");

        // ===== PROFILE INFO =====
        TextField firstNameField = new TextField();
        firstNameField.setPromptText("First name");

        TextField lastNameField = new TextField();
        lastNameField.setPromptText("Last name");

        TextField nickNameField = new TextField();
        nickNameField.setPromptText("Nickname");

        ComboBox<String> sexBox = new ComboBox<>();
        sexBox.getItems().addAll("Male","Female");
        sexBox.setPromptText("Sex");

        DatePicker birthPicker = new DatePicker();



        // ===== Lifestyle sliders =====
        Slider sleepSlider = createSlider();
        Slider wakeSlider = createSlider();
        Slider cleanSlider = createSlider();
        Slider noiseSlider = createSlider();
        Slider socialSlider = createSlider();

        Label sleepHint = new Label("1 = Sleep early (before 10PM)   |   5 = Sleep very late (after 2AM)");
        sleepHint.getStyleClass().add("hint-text");

        Label wakeHint = new Label("1 = Wake up very early   |   5 = Wake up late");
        wakeHint.getStyleClass().add("hint-text");

        Label cleanHint = new Label("1 = Messy / relaxed   |   5 = Very clean & organized");
        cleanHint.getStyleClass().add("hint-text");

        Label noiseHint = new Label("1 = Need quiet room   |   5 = Okay with noisy room");
        noiseHint.getStyleClass().add("hint-text");

        Label socialHint = new Label("1 = Prefer privacy   |   5 = Very social / hang out often");
        socialHint.getStyleClass().add("hint-text");

        VBox sleepBox = new VBox(5, sleepLabel, sleepHint, sleepSlider);
        VBox wakeBox = new VBox(5, wakeLabel, wakeHint, wakeSlider);
        VBox cleanBox = new VBox(5, cleanLabel, cleanHint, cleanSlider);
        VBox noiseBox = new VBox(5, noiseLabel, noiseHint, noiseSlider);
        VBox socialBox = new VBox(5, socialLabel, socialHint, socialSlider);




        initFacultyMajorData();

        facultyComboBox = new ComboBox<>();
        majorComboBox = new ComboBox<>();

        facultyComboBox.getItems().addAll(facultyMajorMap.keySet());

        facultyComboBox.setPromptText("Select Faculty");
        majorComboBox.setPromptText("Select Major");
        facultyComboBox.setPrefWidth(400);
        majorComboBox.setPrefWidth(400);

        facultyComboBox.setOnAction(e -> {
            String selectedFaculty = facultyComboBox.getValue();

            majorComboBox.getItems().clear();

            if (selectedFaculty != null) {
                majorComboBox.getItems().addAll(facultyMajorMap.get(selectedFaculty));
            }
        });


        // ===== Interests =====
        // ===== Interests (Select Bar) =====
        Label interestHint = new Label("Hold ⌘ / Ctrl to select multiple");
        interestHint.getStyleClass().add("hint-text");

        ListView<String> interestList = new ListView<>();
        interestList.getItems().addAll(
                "Gaming","Music","Movies","Cooking",
                "Sports","Reading","Travel","Art"
        );

        interestList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        interestList.getStyleClass().add("interest-list");
        interestList.setPrefHeight(160);

        VBox interestBox = new VBox(5, interestLabel, interestHint, interestList);




        Button createBtn = new Button("Create Account");
        createBtn.getStyleClass().add("btn");
        Button backBtn = new Button("← Back");
        backBtn.getStyleClass().add("back-btn");

        // ================= REGISTER =================
        createBtn.setOnAction(e -> {

            try{
                if (facultyComboBox.getValue() == null || majorComboBox.getValue() == null) {
                    alert("Please select faculty and major");
                    return;
                }

                String studentID = idField.getText();
                String password = passField.getText();

                if(studentID.isEmpty() || password.isEmpty()){
                    alert("Fill ID & password");
                    return;
                }

                // ⭐ สมัคร account ผ่าน AuthService
                boolean success = auth.register(studentID, password);

                if(!success){
                    alert("Student ID already exists");
                    return;
                }

                // ⭐ สร้าง profile
                List<String> interests = new ArrayList<>(
                        interestList.getSelectionModel().getSelectedItems()
                );



                UserProfile profile = new UserProfile(
                        studentID,
                        firstNameField.getText(),
                        lastNameField.getText(),
                        nickNameField.getText(),
                        sexBox.getValue(),
                        birthPicker.getValue(),
                        facultyComboBox.getValue(),
                        majorComboBox.getValue(),
                        (double) sleepSlider.getValue(),
                        (double)wakeSlider.getValue(),
                        (double)cleanSlider.getValue(),
                        (double)noiseSlider.getValue(),
                        (double)socialSlider.getValue(),
                        interests
                );

                profileService.saveProfile(profile);

                new Alert(Alert.AlertType.INFORMATION,"Register success!").showAndWait();
                new LoginView(auth, profileService, app).show(stage);


            }catch(Exception ex){
                ex.printStackTrace();
                alert("Register failed");
            }

        });

        backBtn.setOnAction(e ->
                new LoginView(auth, profileService, app).show(stage)
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox btnBar = new HBox(15, backBtn, spacer, createBtn);
        btnBar.setPadding(new Insets(20,0,0,0));
        btnBar.setAlignment(Pos.CENTER);


        VBox content = new VBox(15,
                title,
                subtitle,

                studentIdLabel, idField,
                passwordLabel, passField,

                firstNameLabel, firstNameField,
                lastNameLabel, lastNameField,
                nickNameLabel, nickNameField,

                genderLabel, sexBox,
                birthLabel, birthPicker,

                facultyLabel, facultyComboBox,
                majorLabel, majorComboBox,


                sleepBox,
                wakeBox,
                cleanBox,
                noiseBox,
                socialBox,

                interestBox,

                btnBar
        );





        content.setPadding(new Insets(20));
        content.setMaxWidth(600);



        StackPane centerWrapper = new StackPane(content);
        centerWrapper.setPadding(new Insets(20));
        centerWrapper.getStyleClass().add("glass-card");

        ScrollPane scroll = new ScrollPane(centerWrapper);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background:transparent;");

        Scene scene = new Scene(scroll,1000,700);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Register");
        stage.show();

    }

    private void alert(String msg){
        new Alert(Alert.AlertType.ERROR,msg).show();
    }
}
