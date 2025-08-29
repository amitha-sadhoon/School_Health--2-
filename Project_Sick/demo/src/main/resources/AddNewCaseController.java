import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AddNewCaseController {


    @FXML
    private TextField studentIdField;

    @FXML
    private VBox studentDetailsBox;

    @FXML
    private Label studentNameLabel;

    @FXML
    private Label classLabel;

    @FXML
    private Label currentStatusLabel;

    @FXML
    private TextField sicknessField;

    @FXML
    private void handleSearch() {
        // TODO: Implement search logic
        // Fetch student details from database
        // Update studentDetailsBox visibility and labels
    }

    @FXML
    private void handleConfirm() {
        // TODO: Implement confirmation logic
        // Add new case to database
        // Update student status
        // Show confirmation message
    }

    @FXML
    private void handleBack() {
        // TODO: Implement navigation back to main screen
    }
}