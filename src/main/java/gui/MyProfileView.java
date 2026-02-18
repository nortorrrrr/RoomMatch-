package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.UserProfile;
import service.AuthService;
import service.ProfileService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class MyProfileView {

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




    public MyProfileView(AuthService auth, ProfileService profileService, MainApp app){
        this.auth = auth;
        this.profileService = profileService;
        this.app = app;
    }

    private Slider createSlider(double value){
        Slider s = new Slider(1.0,5.0,value);
        s.setShowTickLabels(true);
        s.setShowTickMarks(true);
        s.setMajorTickUnit(1);
        s.setSnapToTicks(true);
        return s;
    }

    public void show(Stage stage){

        String id = auth.getCurrentUserId();
        UserProfile profile = profileService.getProfile(id);

        Label firstNameLbl = new Label("First Name");
        Label lastNameLbl = new Label("Last Name");
        Label nicknameLbl = new Label("Nickname");
        Label sexLbl = new Label("Sex");
        Label birthDateLbl = new Label("Birth Date");
        Label facultyLbl = new Label("Faculty");
        Label majorLbl = new Label("Major");

        Label sleepLbl = new Label("Sleep Time");
        Label wakeLbl = new Label("Wake Time");
        Label cleanLbl = new Label("Cleanliness");
        Label noiseLbl = new Label("Noise Tolerance");
        Label socialLbl = new Label("Social Level");

        Label interestsLbl = new Label("Interests");

// ⭐ ใส่ style ให้ทุกตัวทีเดียว
        firstNameLbl.getStyleClass().add("d-title");
        lastNameLbl.getStyleClass().add("d-title");
        nicknameLbl.getStyleClass().add("d-title");
        sexLbl.getStyleClass().add("d-title");
        birthDateLbl.getStyleClass().add("d-title");
        facultyLbl.getStyleClass().add("d-title");
        majorLbl.getStyleClass().add("d-title");

        sleepLbl.getStyleClass().add("d-title");
        wakeLbl.getStyleClass().add("d-title");
        cleanLbl.getStyleClass().add("d-title");
        noiseLbl.getStyleClass().add("d-title");
        socialLbl.getStyleClass().add("d-title");

        interestsLbl.getStyleClass().add("d-title");


        Label title = new Label("\uD83D\uDC64 My Profile");
        title.getStyleClass().add("title");

        Label subtitle = new Label("Edit your personal information");
        subtitle.getStyleClass().add("subtitle");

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

        Label interestHint = new Label("Hold ⌘ / Ctrl to select multiple");
        interestHint.getStyleClass().add("hint-text");

        Label currentInterestLabel = new Label();
        currentInterestLabel.getStyleClass().add("hint-text");
        currentInterestLabel.getStyleClass().add("-fx-font-weight: bold;");


        // ===== TEXT FIELDS =====
        TextField firstNameField = new TextField(profile.getFirstName());
        TextField lastNameField = new TextField(profile.getLastName());
        TextField nickNameField = new TextField(profile.getNickName());

        TextField genderField = new TextField(profile.getGender());

        ComboBox<String> sexBox = new ComboBox<>();
        sexBox.getItems().addAll("Male","Female");
        sexBox.setValue(profile.getGender());

        initFacultyMajorData();

        facultyComboBox = new ComboBox<>();
        majorComboBox = new ComboBox<>();

        facultyComboBox.getItems().addAll(facultyMajorMap.keySet());

// ⭐ เลือก faculty เดิมจริง
        facultyComboBox.setValue(profile.getFaculty());

// ⭐ โหลด major ตาม faculty เดิม
        majorComboBox.getItems().addAll(
                facultyMajorMap.get(profile.getFaculty())
        );

// ⭐ เลือก major เดิมจริง
        majorComboBox.setValue(profile.getMajor());
        facultyComboBox.setPrefWidth(400);
        majorComboBox.setPrefWidth(400);


        facultyComboBox.setOnAction(e -> {
            String selectedFaculty = facultyComboBox.getValue();

            majorComboBox.getItems().clear();

            if (selectedFaculty != null) {
                majorComboBox.getItems().addAll(facultyMajorMap.get(selectedFaculty));
            }
        });


        DatePicker birthPicker = new DatePicker(profile.getBirthDate());

        // ===== SLIDERS =====
        Slider sleepSlider = createSlider(profile.getSleepTime());
        Slider wakeSlider = createSlider(profile.getWakeTime());
        Slider cleanSlider = createSlider(profile.getCleanliness());
        Slider noiseSlider = createSlider(profile.getNoiseTolerance());
        Slider socialSlider = createSlider(profile.getSocialLevel());

        // ===== INTERESTS =====
        ListView<String> interestList = new ListView<>();
        interestList.getItems().addAll(
                "Gaming","Music","Movies","Cooking",
                "Sports","Reading","Travel","Art"
        );
        interestList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        // ⭐ select ค่าเดิมของ user
        if(profile.getInterests()!=null){
            for(String i : profile.getInterests()){
                interestList.getSelectionModel().select(i);
            }
        }

        interestList.setPrefHeight(150);

        // ⭐ ฟังก์ชันอัปเดตข้อความ interest
        Runnable updateInterestText = () -> {
            List<String> selected = interestList.getSelectionModel().getSelectedItems();

            if(selected.isEmpty()){
                currentInterestLabel.setText("Your interests: -");
            }else{
                currentInterestLabel.setText("Your interests: " + String.join(", ", selected));
            }
        };


// เรียกครั้งแรก (ตอนเปิดหน้า)
        updateInterestText.run();

// เรียกทุกครั้งที่มีการเลือก
        interestList.getSelectionModel().getSelectedItems().addListener(
                (javafx.collections.ListChangeListener<String>) c -> updateInterestText.run()
        );


        // ===== BUTTONS =====
        Button saveBtn = new Button("👌Save Profile");
        saveBtn.getStyleClass().add("btn");
        Button deleteBtn = new Button("\uD83D\uDDD1\uFE0F Delete My Profile");
        deleteBtn.getStyleClass().add("delete-btn");
        Button backBtn = new Button("← Back");
        backBtn.getStyleClass().add("back-btn");

        // ================= CHANGE PASSWORD UI =================
        Label changePassTitle = new Label("\uD83D\uDD11 Change Password");
        changePassTitle.getStyleClass().add("d-title");

        PasswordField currentPassField = new PasswordField();
        currentPassField.setPromptText("Current password");

        PasswordField newPassField = new PasswordField();
        newPassField.setPromptText("New password");

        PasswordField confirmPassField = new PasswordField();
        confirmPassField.setPromptText("Confirm new password");

        Button changePassBtn = new Button("Change Password \uD83D\uDD11");
        changePassBtn.getStyleClass().add("btn");
        // ================= CHANGE PASSWORD =================
        changePassBtn.setOnAction(e -> {
            String current = currentPassField.getText();
            String newPass = newPassField.getText();
            String confirm = confirmPassField.getText();

            if(current.isEmpty() || newPass.isEmpty() || confirm.isEmpty()){
                new Alert(Alert.AlertType.ERROR, "Please fill all password fields").show();
                return;
            }

            if(!newPass.equals(confirm)){
                new Alert(Alert.AlertType.ERROR, "New passwords do not match").show();
                return;
            }

            if(current.equals(newPass)){
                new Alert(Alert.AlertType.ERROR, "New password must be different").show();
                return;
            }


            boolean success = auth.changePassword(auth.getCurrentUserId(), current, newPass);

            if(success){
                new Alert(Alert.AlertType.INFORMATION, "Password changed successfully").show();
                currentPassField.clear();
                newPassField.clear();
                confirmPassField.clear();
            }else{
                new Alert(Alert.AlertType.ERROR, "Current password is incorrect").show();
            }
        });




        // ================= SAVE =================
        saveBtn.setOnAction(e -> {
            try{

                if (facultyComboBox.getValue() == null || majorComboBox.getValue() == null) {
                    alert("Please select faculty and major");
                    return;
                }

                profile.setFirstName(firstNameField.getText());
                profile.setLastName(lastNameField.getText());
                profile.setNickName(nickNameField.getText());
                profile.setGender(sexBox.getValue());
                profile.setBirthDate(birthPicker.getValue());
                profile.setFaculty(facultyComboBox.getValue());
                profile.setMajor(majorComboBox.getValue());

                profile.setSleepTime((double)sleepSlider.getValue());
                profile.setWakeTime((double)wakeSlider.getValue());
                profile.setCleanliness((double)cleanSlider.getValue());
                profile.setNoiseTolerance((double)noiseSlider.getValue());
                profile.setSocialLevel((double) socialSlider.getValue());

                List<String> interests = new ArrayList<>(
                        interestList.getSelectionModel().getSelectedItems()
                );
                profile.setInterests(interests);

                profileService.saveProfiles();

                new Alert(Alert.AlertType.INFORMATION,"Profile updated!").show();

            }catch(Exception ex){
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });


        // ================= DELETE =================
        deleteBtn.setOnAction(e -> {

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                    "Delete your account permanently?\nThis cannot be undone.");

            confirm.showAndWait().ifPresent(res -> {
                if(res == ButtonType.OK){

                    // ⭐ ลบ account
                    auth.deleteAccount(id);

                    // ⭐ ลบ profile
                    profileService.deleteProfile(id);

                    new Alert(Alert.AlertType.INFORMATION,
                            "Account deleted successfully").show();

                    // กลับหน้า login เพราะ account หายแล้ว
                    new LoginView(auth, profileService, app).show(stage);
                }
            });
        });


        backBtn.setOnAction(e -> app.showHome(stage));

        // ===== LAYOUT =====
        HBox btnBar = new HBox(15, backBtn, deleteBtn, saveBtn);
        btnBar.setPadding(new Insets(20,0,0,0));
        btnBar.setAlignment(Pos.CENTER);

        VBox content = new VBox(15,
                title, subtitle,

                firstNameLbl, firstNameField,
                lastNameLbl, lastNameField,
                nicknameLbl, nickNameField,
                sexLbl, sexBox,
                birthDateLbl, birthPicker,
                facultyLbl, facultyComboBox,
                majorLbl, majorComboBox,

                sleepLbl, sleepHint, sleepSlider,
                wakeLbl, wakeHint, wakeSlider,
                cleanLbl, cleanHint, cleanSlider,
                noiseLbl, noiseHint, noiseSlider,
                socialLbl, socialHint, socialSlider,

                interestsLbl, interestHint, currentInterestLabel, interestList,


                changePassTitle,
                currentPassField,
                newPassField,
                confirmPassField,
                changePassBtn,

                btnBar
        );


        content.setPadding(new Insets(20));
        content.setMaxWidth(600);

        StackPane centerWrapper = new StackPane(content);
        centerWrapper.getStyleClass().add("glass-card");

        ScrollPane scroll = new ScrollPane(centerWrapper);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

// ⭐ content ของหน้า profile
        StackPane contentWrapper = new StackPane(scroll);
        contentWrapper.setPadding(new Insets(20));

// ⭐ สร้างหน้าใหม่ = TopBar + Content
        VBox page = new VBox(
                gui.components.TopBar.create(stage, auth, profileService, app),
                contentWrapper
        );

        Scene scene = new Scene(page,1000,700);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("My Profile");
        stage.show();
    }

    private void alert(String msg){
        new Alert(Alert.AlertType.ERROR, msg).show();
    }
}
