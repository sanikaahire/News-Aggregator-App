package com.example.view;

import com.example.MainApp;
import com.example.controller.LoginController;
import com.example.controller.SignupController;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class SignUpView extends Application {

    private Stage c2w_primaryStage;
    private TextField c2w_emailField;
    private PasswordField c2w_passwordField;
    private MainApp c2w_mainApp;
    private Stage c2w_stage;

    public SignUpView() {
    }

    @Override
    public void start(Stage c2w_primaryStage) {
        this.c2w_primaryStage = c2w_primaryStage;
        openAuthWindow();
    }

    public void openAuthWindow() {
        SignUpView signUpView = new SignUpView(c2w_primaryStage);
        signUpView.show();
    }

    public void openMainAppWindow() {
        c2w_primaryStage = new Stage();
        NewsView newsView = new NewsView(this, c2w_primaryStage);
        newsView.show();
    }

    public SignUpView(Stage c2w_primaryStage) {
        this.c2w_stage = c2w_primaryStage;

        c2w_emailField = new TextField();
        c2w_emailField.setPromptText("Enter your email");
        c2w_emailField.setFocusTraversable(false);

        c2w_passwordField = new PasswordField();
        c2w_passwordField.setPromptText("Enter your password");
        c2w_passwordField.setFocusTraversable(false);

        Button c2w_signUpButton = new Button("Sign Up");
        Button c2w_loginButton = new Button("Login");

        String c2w_buttonStyle = "-fx-background-color: #2196f3; -fx-text-fill: white;-fx-font-size: 16;"
                + " -fx-background-radius: 24; -fx-padding: 8 32 8 32;";

        c2w_signUpButton.setStyle(c2w_buttonStyle);
        c2w_loginButton.setStyle(c2w_buttonStyle);

        c2w_signUpButton.setOnMouseEntered(e ->
                c2w_signUpButton.setStyle(c2w_buttonStyle + ";-fx-background-color: #1769aa;"));
        c2w_signUpButton.setOnMouseExited(e ->
                c2w_signUpButton.setStyle(c2w_buttonStyle));
        c2w_loginButton.setOnMouseEntered(e ->
                c2w_loginButton.setStyle(c2w_buttonStyle + ";-fx-background-color: #1769aa;"));
        c2w_loginButton.setOnMouseExited(e ->
                c2w_loginButton.setStyle(c2w_buttonStyle));

        SignupController signupController = new SignupController();

        c2w_signUpButton.setOnAction(event -> {
            String email = c2w_emailField.getText();
            String password = c2w_passwordField.getText();
            SignupController.Result result = signupController.signup(email, password);

            if (!result.c2w_success) {
                showAlert(Alert.AlertType.ERROR, result.c2w_message);
            } else {
                c2w_stage.close();
                openMainAppWindow();
            }
        });

        c2w_loginButton.setOnAction(event -> {
            String email = c2w_emailField.getText();
            String password = c2w_passwordField.getText();
            LoginController.Result result = new LoginController().login(email, password);

            if (!result.c2w_success) {
                showAlert(Alert.AlertType.ERROR, result.c2w_message);
            } else {
                c2w_stage.close();
                openMainAppWindow();
            }
        });

        Image backgroundImage = new Image("file:src/main/resources/Designer.png");
        BackgroundImage background = new BackgroundImage(backgroundImage,
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT, new BackgroundSize(1.0, 1.0, true, false, false, false));
        Pane pane = new Pane();
        pane.setBackground(new Background(background));

        VBox layout = new VBox(18);
        layout.setPadding(new Insets(60, 60, 60, 60));
        layout.setMaxWidth(408);
        layout.setStyle("-fx-background-color: rgba(255,255,255,0.92);"
                + "-fx-background-radius: 24;"
                + "-fx-effect: dropshadow(gaussian, #2196f3, 18, 0.2, 8, 4);");

        Label titleLabel = new Label("News on NewsApp");
        titleLabel.setStyle("-fx-font-size: 28; -fx-font-weight: bold; -fx-text-fill: #1769aa;");

        Label emailLabel = new Label("Email");
        emailLabel.setStyle("-fx-font-size: 16; -fx-text-fill: #333;");

        Label passwordLabel = new Label("Password");
        passwordLabel.setStyle("-fx-font-size: 16; -fx-text-fill: #333;");

        c2w_emailField.setStyle("-fx-font-size: 16; -fx-background-radius: 12; -fx-padding: 8;");
        c2w_passwordField.setStyle("-fx-font-size: 16; -fx-background-radius: 12; -fx-padding: 8;");

        // FIXED: Removed duplicate c2w_signUpButton
        layout.getChildren().addAll(
                titleLabel, emailLabel,
                c2w_emailField, passwordLabel,
                c2w_passwordField, c2w_signUpButton,
                c2w_loginButton
        );

        layout.setAlignment(Pos.CENTER);

        pane.getChildren().add(layout);
        layout.layoutXProperty().bind(pane.widthProperty().subtract(layout.widthProperty()).divide(2));
        layout.layoutYProperty().bind(pane.heightProperty().subtract(layout.heightProperty()).divide(2));

        Scene scene = new Scene(pane, 545, 800);
        c2w_stage.setScene(scene);
        c2w_stage.setTitle("News App");
        c2w_stage.setResizable(false);
    }

    public void show() {
        c2w_stage.show();
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(type == Alert.AlertType.ERROR ? "Error" : "Info");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
