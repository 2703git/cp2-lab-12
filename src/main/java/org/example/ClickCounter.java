package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.text.Font;

public class ClickCounter extends Application {
    private int count = 0;

    @Override
    public void start(Stage stage) {
        Label label = new Label("Clicks: 0");
        label.setFont(Font.font(24));

        Button button = new Button("Click me!");
        button.setOnAction(e -> {  count++;   label.setText("Clicks: " + count); });

        VBox root = new VBox(20, label, button);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 30;");

        stage.setTitle("Click Counter");
        stage.setScene(new Scene(root, 300, 200));
        stage.show();

    }
    public static void main(String[] args) {
        launch();
    }
}