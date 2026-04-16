package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KeyLogger extends Application {
    @Override
    public void start(Stage stage){

        TextField input = new TextField();
        TextArea log = new TextArea();
        log.setEditable(false);
        log.setPrefRowCount(5);

        Button clear = new Button("Clear Log");
        clear.setOnAction(e-> log.clear());
        input.setOnKeyPressed(e-> log.appendText("PRESSED | Code: "+ e.getCode() + " | Shift: " + e.isShiftDown() + " | Ctrl: " + e.isControlDown() + "\n"));
        input.setOnKeyReleased(e -> log.appendText("RELEASED | Code: " + e.getCode() + "\n"));
        input.setOnKeyTyped(e -> log.appendText("TYPED | Char: " + e.getCharacter() + "\n"));

        VBox root = new VBox(10, input, log, clear);
        root.setStyle("-fx-padding: 20;");
        stage.setScene(new Scene(root, 420, 320));
        stage.setTitle("Key Logger");
        stage.show();

    }
    public static void main(String[] args){
        launch();
    }
}
