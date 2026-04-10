package org.example.week11_lab2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LayoutExplorer extends Application {

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        // TOP
        Button fileB = new Button("File");
        Button saveB = new Button("Save");
        Button cancelB = new Button("Cancel");
        HBox topBox = new HBox(10, fileB, saveB, cancelB);
        topBox.setPadding(new Insets(10));
        topBox.setStyle("-fx-background-color: gold;");

        root.setTop(topBox);

        //  LEFT
        Label courses = new Label("Courses");
        Label c1 = new Label("CS101");
        Label c2 = new Label("CS201");
        Label c3 = new Label("CS221");
        Label c4 = new Label("CS301");
        VBox leftBox = new VBox(8, courses, c1, c2, c3, c4);
        leftBox.setPadding(new Insets(10));

        root.setLeft(leftBox);

        // CENTER
        Label firstName = new Label("First Name:");
        TextField firstField = new TextField();

        Label lastName = new Label("Last Name:");
        TextField lastField = new TextField();
        GridPane centerGrid = new GridPane();
        centerGrid.setAlignment(Pos.CENTER);

        centerGrid.setHgap(5);
        centerGrid.setVgap(5);
        centerGrid.setPadding(new Insets(10));
        centerGrid.add(firstName, 0, 0);
        centerGrid.add(firstField, 1, 0);
        centerGrid.add(lastName, 0, 1);
        centerGrid.add(lastField, 1, 1);

        root.setCenter(centerGrid);

        Scene scene = new Scene(root, 450, 300);
        stage.setTitle("Layout Explorer");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}