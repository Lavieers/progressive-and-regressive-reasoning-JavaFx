package com.example.si;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));


        Scene scene = new Scene(fxmlLoader.load(), 800, 600);


        stage.setTitle("System ekspertowy. Wnioskowanie progresywne i regresywne.");


        stage.setScene(scene);


        stage.show();

        stage.setResizable(false);


        HelloController controller = fxmlLoader.getController();
        controller.setStage(stage);
    }


    public static void main(String[] args) {
        launch();
    }
}
