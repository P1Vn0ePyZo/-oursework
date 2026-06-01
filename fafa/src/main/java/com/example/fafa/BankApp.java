package com.example.fafa;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import java.io.IOException;

public class BankApp extends Application {
    public static Stage primaryStage;
    public static Scene componentTypes;
    public static Scene computers;
    public static Scene performanceMeasurements;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;

        componentTypes = createScene("component-type-view.fxml");
        computers = createScene("computer-view.fxml");
        performanceMeasurements = createScene("performance-measurement-view.fxml");

        primaryStage.setMinWidth(1200);
        primaryStage.setMinHeight(675);
        primaryStage.setTitle("PC Performance Management System");
        primaryStage.getIcons().add(new Image(BankApp.class.getResourceAsStream("PC.png")));

        componentTypes.getStylesheets().add("base-styles.css");
        computers.getStylesheets().add("base-styles.css");
        performanceMeasurements.getStylesheets().add("base-styles.css");

        primaryStage.setScene(performanceMeasurements);
        primaryStage.show();
    }

    private Scene createScene(String name) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(BankApp.class.getResource(name));
        return new Scene(fxmlLoader.load());
    }

    public static void main(String[] args) {
        launch();
    }
}