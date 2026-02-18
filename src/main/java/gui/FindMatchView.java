package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.UserProfile;
import service.AuthService;
import service.ProfileService;
import service.RoommateMatcher;

import java.util.List;
import java.util.Map;

public class FindMatchView {

    private ProfileService profileService;
    private AuthService auth;
    private MainApp app;
    private RoommateMatcher matcher = new RoommateMatcher();
    private Map<UserProfile, Double> currentResults;

    public FindMatchView(ProfileService profileService, AuthService auth, MainApp app){
        this.profileService = profileService;
        this.auth = auth;
        this.app = app;
    }

    public void show(Stage stage) {

        // ===== FILTER BOX =====
        ComboBox<String> filterBox = new ComboBox<>();
        filterBox.getItems().addAll(
                "All faculty & major",
                "Same faculty & major",
                "Same faculty"

        );
        filterBox.setValue("All faculty & major");

        Button findBtn = new Button("\uD83D\uDD0D Find Best Roommates");
        findBtn.getStyleClass().add("btn");

        Button backBtn = new Button("← Back");
        backBtn.getStyleClass().add("back-btn");
        backBtn.setOnAction(e -> app.showHome(stage));

        ListView<UserProfile> resultList = new ListView<>();
        resultList.setPrefHeight(330);
        resultList.getStyleClass().add("user-list");

        // ================= FIND MATCH =================
        findBtn.setOnAction(e -> {

            resultList.getItems().clear();

            String myId = auth.getCurrentUserId();
            UserProfile me = profileService.getProfile(myId);
            String mode = filterBox.getValue();

            List<UserProfile> allUsers = profileService.getAllProfiles();

            // ⭐ filter ก่อน match
            List<UserProfile> filtered = allUsers.stream()
                    .filter(u -> !u.getStudentID().equals(me.getStudentID())) // ไม่เอาตัวเอง
                    .filter(u -> u.getGender().equals(me.getGender()))        // เพศเดียวกัน
                    .filter(u -> {
                        if(mode.equals("Same faculty & major"))
                            return u.getFaculty().equals(me.getFaculty()) &&
                                    u.getMajor().equals(me.getMajor());

                        if(mode.equals("Same faculty"))
                            return u.getFaculty().equals(me.getFaculty());

                        return true; // Ignore faculty
                    })
                    .toList();

            currentResults = matcher.findMatches(me, filtered);
            resultList.getItems().addAll(currentResults.keySet());
        });

        // ===== RESULT CARD =====
        resultList.setCellFactory(param -> new ListCell<>(){
            protected void updateItem(UserProfile user, boolean empty){
                super.updateItem(user, empty);
                if(empty || user == null){ setGraphic(null); return; }

                double score = currentResults.getOrDefault(user,0.0);

                Label name = new Label(user.getName()+ " (" + user.getNickName() + ")\u00A0");
                name.getStyleClass().add("card-name");
                name.setMaxWidth(Double.MAX_VALUE); // ให้ชื่อยืดได้

                Label major = new Label(user.getFaculty()+" • "+user.getMajor());
                major.getStyleClass().add("card-sub");

                Label percent = new Label(String.format("%.0f%%\u00A0", score));
                percent.getStyleClass().add("match-percent");

// ฝั่งซ้าย (ให้กินพื้นที่ทั้งหมดที่เหลือ)
                VBox left = new VBox(5, name, major);
                HBox.setHgrow(left, Priority.ALWAYS);

// spacer ดัน % ไปขวา
                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);

// ฝั่งขวา (%)
                StackPane right = new StackPane(percent);
                right.setPrefWidth(90);          // กำหนดพื้นที่ % แบบพอดี ไม่ต้องเยอะ
                right.setMinWidth(90);
                right.setAlignment(Pos.CENTER_RIGHT);

// แถวการ์ด
                HBox layout = new HBox(15, left, spacer, right);
                layout.setAlignment(Pos.CENTER_LEFT);

// การ์ด
                VBox wrapper = new VBox(layout);
                wrapper.getStyleClass().add("user-card");
                wrapper.setPadding(new Insets(18));   // padding ที่พอดีจริง

                setPrefWidth(0);
                setGraphic(wrapper);

            }
        });

        // ===== TITLE =====
        Label title = new Label("\uD83D\uDC96 Find Roommates");
        title.getStyleClass().add("title");

        Label subtitle = new Label("Find the best matches for you");
        subtitle.getStyleClass().add("subtitle");

        VBox content = new VBox(15,
                title,
                subtitle,
                filterBox,
                findBtn,
                resultList,
                backBtn
        );
        content.setPadding(new Insets(20));

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background:transparent; -fx-background-color:transparent;");

        StackPane contentWrapper = new StackPane(scroll);
        contentWrapper.setPadding(new Insets(20));

// ⭐ ใส่ TopBar
        VBox page = new VBox(
                gui.components.TopBar.create(stage, auth, profileService, app),
                contentWrapper
        );

        Scene scene = new Scene(page,1000,700);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Find Matches");
        stage.show();

    }

}
