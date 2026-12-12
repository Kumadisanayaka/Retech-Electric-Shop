package controller;

import javafx.application.Application;
import javafx.stage.Stage;
import scene.SceneManager;

public class Starter extends Application {

    public static void main(String[] args) {
        launch();
    }
    @Override
    public void start(Stage stage) throws Exception {
        SceneManager.setStage(stage);
        SceneManager.switchPage("/view/login_page.fxml");
        stage.setTitle("ReTech");
    }
}
