// Vehicle.java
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

public class Vehicle {
    private String model;
    private String make;
    private String year;
    private String type;

    public Vehicle(String model, String make, String year, String type) {
        this.model = model;
        this.make = make;
        this.year = year;
        this.type = type;
    }

    public String getModel() { return model; }

    public String getMake() { return make; }

    public String getYear() { return year; }

    public String getType() { return type; }

    @Override
    public String toString() { return model + " (" + make + ", " + year + ", " + type + ")"; }
}
