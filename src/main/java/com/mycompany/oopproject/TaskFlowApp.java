package com.mycompany.oopproject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class TaskFlowApp extends Application {

    private Stage primaryStage;

    @Override
    public void start(Stage stage) {

        primaryStage = stage;

        showLogin();

        primaryStage.setTitle("TASKFLOW");
        primaryStage.setWidth(900);
        primaryStage.setHeight(650);
        primaryStage.setResizable(true);
        primaryStage.show();
    }

    private void showLogin() {

        Label title = new Label("TASKFLOW");
        title.setStyle(
                "-fx-font-size: 32px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #2563eb;"
        );

        Label subtitle = new Label("Task Management System");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(280);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(280);

        Button loginButton = new Button("LOGIN");
        loginButton.setMaxWidth(280);
        loginButton.setStyle(
                "-fx-background-color: #2563eb;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;"
        );

        Label messageLabel = new Label();

        loginButton.setOnAction(event -> {

            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.equals("admin")
                    && password.equals("taskflow")) {

                showDashboard();

            } else {

                messageLabel.setText("Username atau password salah!");
                messageLabel.setStyle("-fx-text-fill: red;");
            }
        });

        passwordField.setOnAction(event -> loginButton.fire());

        VBox root = new VBox(
                15,
                title,
                subtitle,
                usernameField,
                passwordField,
                loginButton,
                messageLabel
        );

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #f8fafc;");

        Scene scene = new Scene(root, 900, 650);

        primaryStage.setScene(scene);
    }

    
    private void showDashboard() {

    try {

        java.net.URL fxmlLocation = getClass().getResource(
                "/com/mycompany/oopproject/TaskFlowView.fxml"
        );

        if (fxmlLocation == null) {
            throw new IOException(
                    "TaskFlowView.fxml tidak ditemukan di resources!"
            );
        }

        FXMLLoader loader = new FXMLLoader(fxmlLocation);

        Scene scene = new Scene(loader.load(), 1000, 700);

        primaryStage.setScene(scene);

    } catch (IOException e) {

        DialogHelper.showError(
                "Application Error",
                "Gagal membuka dashboard: " + e.getMessage()
        );
    }
}
    public static void main(String[] args) {
        launch(args);
    }
}