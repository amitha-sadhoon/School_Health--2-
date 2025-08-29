import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.util.List;

public class EmailSendingController {

    @FXML
    private ListView<String> recipientListView;

    @FXML
    private TextArea emailContentArea;

    private ObservableList<String> recipients = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Initialize the ListView with the recipients
        recipientListView.setItems(recipients);

        // TODO: Fetch potential recipients (students/teachers at risk) from the database
        List<String> potentialRecipients = fetchPotentialRecipients();
        recipients.addAll(potentialRecipients);
    }

    private List<String> fetchPotentialRecipients() {
        // TODO: Implement logic to fetch potential recipients from the database
        // This should return a list of email addresses of students/teachers at risk
        return List.of("student1@example.com", "student2@example.com", "teacher1@example.com");
    }

    @FXML
    private void handleSend() {
        List<String> selectedRecipients = recipientListView.getSelectionModel().getSelectedItems();
        String emailContent = emailContentArea.getText();

        if (selectedRecipients.isEmpty()) {
            showAlert("Error", "Please select at least one recipient.");
            return;
        }

        if (emailContent.isEmpty()) {
            showAlert("Error", "Please enter email content.");
            return;
        }

        // TODO: Implement email sending logic
        for (String recipient : selectedRecipients) {
            sendEmail(recipient, "Health Alert", emailContent);
        }

        showAlert("Success", "Emails sent successfully.");
        clearFields();
    }

    private void sendEmail(String recipient, String subject, String content) {
        // TODO: Implement actual email sending logic using JavaMail API
        System.out.println("Sending email to: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Content: " + content);
    }

    @FXML
    private void handleBack() {
        // Close the current window and return to the main screen
        Stage stage = (Stage) recipientListView.getScene().getWindow();
        stage.close();
        // TODO: Implement logic to show the main screen
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void clearFields() {
        recipientListView.getSelectionModel().clearSelection();
        emailContentArea.clear();
    }
}