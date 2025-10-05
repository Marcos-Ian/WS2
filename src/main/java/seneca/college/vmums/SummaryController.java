package seneca.college.vmums;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import seneca.college.vmums.models.MaintenanceRecord;
import seneca.college.vmums.models.UsageLog;
import seneca.college.vmums.models.Vehicle;
import seneca.college.vmums.storage.DataStorage;

public class SummaryController {

    @FXML
    private ComboBox<String> dataTypeComboBox;

    @FXML
    private TextArea summaryTextArea;

    @FXML
    private Button closeButton;

    @FXML
    private void initialize() {
        // Fill dropdown with summary options
        dataTypeComboBox.getItems().addAll(
                "Vehicles",
                "Maintenance Records",
                "Usage Logs"
        );

        dataTypeComboBox.setOnAction(e -> showSummary());
        closeButton.setOnAction(e -> closeWindow());
    }

    private void showSummary() {
        String choice = dataTypeComboBox.getValue();
        StringBuilder summary = new StringBuilder();

        if ("Vehicles".equals(choice)) {
            for (Vehicle v : DataStorage.getVehicles()) {
                summary.append(v).append("\n");
            }
        } else if ("Maintenance Records".equals(choice)) {
            for (MaintenanceRecord r : DataStorage.getMaintenanceRecords()) {
                summary.append(r).append("\n");
            }
        } else if ("Usage Logs".equals(choice)) {
            for (UsageLog l : DataStorage.getUsageLogs()) {
                summary.append(l).append("\n");
            }
        }

        summaryTextArea.setText(summary.toString().isEmpty()
                ? "No records available."
                : summary.toString());
    }

    private void closeWindow() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}
