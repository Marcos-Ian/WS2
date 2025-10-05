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
package seneca.college.vmums.models;

import java.time.LocalDate;

public class MaintenanceRecord {
    private Vehicle vehicle;
    private LocalDate date;
    private String description;
    private double cost;

    public MaintenanceRecord(Vehicle vehicle, LocalDate date, String description, double cost) {
        this.vehicle = vehicle;
        this.date = date;
        this.description = description;
        this.cost = cost;
    }

    public Vehicle getVehicle() { return vehicle; }

    public LocalDate getDate() { return date; }

    public String getDescription() { return description; }

    public double getCost() { return cost; }

    @Override
    public String toString() {
        return String.format("%s | %s | %s ($%.2f)",
                vehicle.getModel(), date, description, cost);
    }
}
