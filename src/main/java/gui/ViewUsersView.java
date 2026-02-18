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
import java.util.List;

public class ViewUsersView {

    private ProfileService profileService;
    private AuthService auth;
    private MainApp app;

    public ViewUsersView(ProfileService profileService, AuthService auth, MainApp app){
        this.profileService = profileService;
        this.auth = auth;
        this.app = app;
    }

    public void show(Stage stage) {

        // ===== TITLE =====
        Label title = new Label("👥 All Users");
        title.getStyleClass().add("title");

        Label subtitle = new Label("Browse everyone in RoomMatch+");
        subtitle.getStyleClass().add("subtitle");

        Label search = new Label("Search : ");
        search.getStyleClass().add("d-title");

        TextField searchField = new TextField();
        searchField.setPromptText("Search name, nickname, faculty, major...");
        searchField.getStyleClass().add("search-box");
        searchField.setPrefWidth(300);



        // ===== LIST VIEW =====
        ListView<UserProfile> listView = new ListView<>();
        listView.getStyleClass().add("user-list");
        listView.setPrefHeight(520);

        List<UserProfile> allUsers = profileService.getAllProfiles();
        listView.getItems().addAll(allUsers);

        // ================= SEARCH FUNCTION =================
        searchField.textProperty().addListener((obs, oldVal, newVal) -> {

            listView.getItems().clear();

            String keyword = newVal.toLowerCase().trim();

            for (UserProfile u : allUsers) {

                String first = u.getFirstName() == null ? "" : u.getFirstName().toLowerCase();
                String last = u.getLastName() == null ? "" : u.getLastName().toLowerCase();
                String nick = u.getNickName() == null ? "" : u.getNickName().toLowerCase();
                String faculty = u.getFaculty() == null ? "" : u.getFaculty().toLowerCase();
                String major = u.getMajor() == null ? "" : u.getMajor().toLowerCase();

                if (first.contains(keyword) ||
                        last.contains(keyword) ||
                        nick.contains(keyword) ||
                        faculty.contains(keyword) ||
                        major.contains(keyword)) {

                    listView.getItems().add(u);
                }
            }

            // ⭐ ถ้าลบข้อความ → แสดงทั้งหมดอีกครั้ง
            if (keyword.isEmpty()) {
                listView.getItems().setAll(allUsers);
            }
        });

        HBox searchBar = new HBox(15, search, searchField);
        searchBar.setPadding(new Insets(20,0,0,0));
        searchBar.setAlignment(Pos.CENTER_LEFT);


        // ===== USER CARD CELL =====
        listView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(UserProfile user, boolean empty) {
                super.updateItem(user, empty);

                if (empty || user == null) {
                    setGraphic(null);
                    return;
                }

                Label name = new Label(
                        user.getFirstName() + " " + user.getLastName() +
                                " (" + user.getNickName() + ") "
                );
                name.getStyleClass().add("card-name");

                Label faculty = new Label(user.getFaculty() + " • " + user.getMajor());
                faculty.getStyleClass().add("card-sub");

                Label lifestyle = new Label(
                        "Sleep " + user.getSleepTime() +
                                "  |  Clean " + user.getCleanliness() +
                                "  |  Social " + user.getSocialLevel()
                );
                lifestyle.getStyleClass().add("card-small");

                VBox card = new VBox(10, name, faculty, lifestyle);
                card.getStyleClass().add("user-card");

                setGraphic(card);
            }
        });

        // ===== BUTTONS =====

        Button backBtn = new Button("← Back");
        backBtn.getStyleClass().add("back-btn");

        // ===== DELETE LOGIC =====


        backBtn.setOnAction(e -> app.showHome(stage));

        // ===== BUTTON BAR =====
        HBox btnBar = new HBox(15, backBtn);
        btnBar.setPadding(new Insets(10,0,0,0));

        // ===== CONTENT =====
        VBox content = new VBox(15,
                title,
                subtitle,
                searchBar,
                listView,
                btnBar
        );

        content.setPadding(new Insets(20));
        content.setMaxWidth(700);

        // ===== GLASS CARD =====
        StackPane centerWrapper = new StackPane(content);
        centerWrapper.getStyleClass().add("glass-card");
        centerWrapper.setPadding(new Insets(30));


        // ⭐ content ของหน้า ViewUsers
        StackPane contentWrapper = new StackPane(centerWrapper);
        contentWrapper.setPadding(new Insets(20));

// ⭐ ใส่ TopBar ด้านบน
        VBox page = new VBox(
                gui.components.TopBar.create(stage, auth, profileService, app),
                contentWrapper
        );

        Scene scene = new Scene(page,1000,700);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("View Users");
        stage.show();


    }
}
