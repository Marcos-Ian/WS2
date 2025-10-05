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

public class UsageLog {
    private Vehicle vehicle;
    private LocalDate startDate;
    private LocalDate endDate;
    private int kilometersDriven;

    public UsageLog(Vehicle vehicle, LocalDate startDate, LocalDate endDate, int kilometersDriven) {
        this.vehicle = vehicle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.kilometersDriven = kilometersDriven;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public int getKilometersDriven() {
        return kilometersDriven;
    }

    @Override
    public String toString() { return String.format("%-10s | %-10s to %-10s | %d km",  vehicle.getModel(), startDate, endDate, kilometersDriven); }
}
