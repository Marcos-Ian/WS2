/**********************************************
 // Workshop #2
 // Last Name: Araujo Carneiro
 // First Name: Marcos Ian
 // ID: 153220223
 // Section: APD545
 // This assignment represents my own work in accordance with Seneca Academic Policy.
 // Signature
 // Date: 12/06/2025
 // **********************************************/
package seneca.college.vmums;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import seneca.college.vmums.models.*;
import seneca.college.vmums.storage.DataStorage;

import java.time.LocalDate;

public class MainController {

    // Vehicle fields
    @FXML private TextField modelField;
    @FXML private TextField makeField;
    @FXML private TextField yearField;
    @FXML private ComboBox<String> typeComboBox;

    // Maintenance fields
    @FXML private DatePicker maintenanceDatePicker;
    @FXML private TextField maintenanceDescriptionField;
    @FXML private TextField maintenanceCostField;

    // Usage fields
    @FXML private DatePicker startDatePicker;
    @FXML private DatePicker endDatePicker;
    @FXML private TextField kmDrivenField;

    // Buttons
    @FXML private Button clearButton;
    @FXML private Button saveButton;
    @FXML private Button viewSummaryButton;

    @FXML
    private void initialize() {
        typeComboBox.setItems(FXCollections.observableArrayList("Sedan", "SUV", "Truck", "Van"));

        clearButton.setOnAction(e -> clearForm());
        saveButton.setOnAction(e -> saveRecord());
        viewSummaryButton.setOnAction(e -> showSummaryWindow());
    }

    private void clearForm() {
        modelField.clear();
        makeField.clear();
        yearField.clear();
        typeComboBox.getSelectionModel().clearSelection();

        maintenanceDatePicker.setValue(null);
        maintenanceDescriptionField.clear();
        maintenanceCostField.clear();

        startDatePicker.setValue(null);
        endDatePicker.setValue(null);
        kmDrivenField.clear();
    }

    private void saveRecord() {
        // Create and store Vehicle
        String model = modelField.getText().trim();
        String make = makeField.getText().trim();
        String year = yearField.getText().trim();
        String type = typeComboBox.getValue();

        Vehicle vehicle = null;
        if (!model.isEmpty() && !make.isEmpty() && !year.isEmpty() && type != null) {
            vehicle = new Vehicle(model, make, year, type);
            DataStorage.addVehicle(vehicle);
        }

        // Create and store MaintenanceRecord
        LocalDate mDate = maintenanceDatePicker.getValue();
        String mDesc = maintenanceDescriptionField.getText().trim();
        String mCostText = maintenanceCostField.getText().trim();

        if (vehicle != null && mDate != null && !mDesc.isEmpty() && !mCostText.isEmpty()) {
            try {
                double mCost = Double.parseDouble(mCostText);
                MaintenanceRecord record = new MaintenanceRecord(vehicle, mDate, mDesc, mCost);
                DataStorage.addMaintenanceRecord(record);
            } catch (NumberFormatException ignored) {
                // Optionally show user feedback about invalid cost input
            }
        }


        // Create and store UsageLog
        LocalDate start = startDatePicker.getValue();
        LocalDate end = endDatePicker.getValue();
        String kmText = kmDrivenField.getText().trim();

        if (vehicle != null && start != null && end != null && !kmText.isEmpty()) {
            try {
                int km = Integer.parseInt(kmText);
                UsageLog log = new UsageLog(vehicle, start, end, km);
                DataStorage.addUsageLog(log);
            } catch (NumberFormatException ignored) {}
        }


        clearForm();
    }

    private void showSummaryWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("summary-view.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Summary");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
