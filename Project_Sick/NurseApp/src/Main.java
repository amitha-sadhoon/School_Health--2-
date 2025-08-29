//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SicknessTrackerApp extends Application {

    public void start(Stage primaryStage) throws Exception {
        // Load the FXML file for the login screen
        Parent root = FXMLLoader.load(getClass().getResource("LoginScreen.fxml"));

        // Set the scene and show the stage
        primaryStage.setTitle("Sickness Tracker - Login");
        primaryStage.setScene(new Scene(root, 300, 200));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}