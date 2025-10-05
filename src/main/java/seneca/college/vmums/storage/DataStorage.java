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
package seneca.college.vmums.storage;
import seneca.college.vmums.models.MaintenanceRecord;
import seneca.college.vmums.models.UsageLog;
import seneca.college.vmums.models.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class DataStorage {

    private static final List<Vehicle> vehicles = new ArrayList<>();
    private static final List<MaintenanceRecord> maintenanceRecords = new ArrayList<>();
    private static final List<UsageLog> usageLogs = new ArrayList<>();

    // Vehicle Methods
    public static void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    public static List<Vehicle> getVehicles() {
        return vehicles;
    }

    // Maintenance Methods
    public static void addMaintenanceRecord(MaintenanceRecord record) {
        maintenanceRecords.add(record);
    }

    public static List<MaintenanceRecord> getMaintenanceRecords() {
        return maintenanceRecords;
    }

    // Usage Log Methods
    public static void addUsageLog(UsageLog log) {
        usageLogs.add(log);
    }

    public static List<UsageLog> getUsageLogs() {
        return usageLogs;
    }
}
