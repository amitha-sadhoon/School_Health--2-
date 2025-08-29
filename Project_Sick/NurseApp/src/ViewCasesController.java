import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.List;

public class ViewCasesController {

    @FXML
    private TableView<Case> casesTableView;

    @FXML
    private TableColumn<Case, String> studentIdColumn;

    @FXML
    private TableColumn<Case, String> nameColumn;

    @FXML
    private TableColumn<Case, String> classColumn;

    @FXML
    private TableColumn<Case, String> sicknessColumn;

    @FXML
    private TableColumn<Case, LocalDate> dateReportedColumn;

    @FXML
    private TextField searchField;

    private ObservableList<Case> allCases = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Set up the table columns
        studentIdColumn.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        classColumn.setCellValueFactory(new PropertyValueFactory<>("className"));
        sicknessColumn.setCellValueFactory(new PropertyValueFactory<>("sickness"));
        dateReportedColumn.setCellValueFactory(new PropertyValueFactory<>("dateReported"));

        // Fetch cases from the database
        List<Case> cases = fetchCasesFromDatabase();
        allCases.addAll(cases);

        // Set the items to the TableView
        casesTableView.setItems(allCases);
    }

    private List<Case> fetchCasesFromDatabase() {
        // TODO: Implement logic to fetch cases from the database
        // This is a mock implementation
        return List.of(
                new Case("001", "John Doe", "Class A", "Flu", LocalDate.now().minusDays(2)),
                new Case("002", "Jane Smith", "Class B", "Cold", LocalDate.now().minusDays(1))
        );
    }

    @FXML
    private void handleSearch() {
        String searchTerm = searchField.getText().toLowerCase();
        ObservableList<Case> filteredCases = allCases.filtered(
                c -> c.getName().toLowerCase().contains(searchTerm) ||
                        c.getStudentId().toLowerCase().contains(searchTerm)
        );
        casesTableView.setItems(filteredCases);
    }

    @FXML
    private void handleAddNewCase() {
        // TODO: Implement navigation to Add New Case screen
        System.out.println("Navigating to Add New Case screen");
    }

    @FXML
    private void handleBack() {
        // Close the current window and return to the main screen
        Stage stage = (Stage) casesTableView.getScene().getWindow();
        stage.close();
        // TODO: Implement logic to show the main screen
    }

    // Inner class to represent a case
    public static class Case {
        private String studentId;
        private String name;
        private String className;
        private String sickness;
        private LocalDate dateReported;

        public Case(String studentId, String name, String className, String sickness, LocalDate dateReported) {
            this.studentId = studentId;
            this.name = name;
            this.className = className;
            this.sickness = sickness;
            this.dateReported = dateReported;
        }

        // Getters and setters
        public String getStudentId() { return studentId; }
        public void setStudentId(String studentId) { this.studentId = studentId; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getClassName() { return className; }
        public void setClassName(String className) { this.className = className; }
        public String getSickness() { return sickness; }
        public void setSickness(String sickness) { this.sickness = sickness; }
        public LocalDate getDateReported() { return dateReported; }
        public void setDateReported(LocalDate dateReported) { this.dateReported = dateReported; }
    }
}