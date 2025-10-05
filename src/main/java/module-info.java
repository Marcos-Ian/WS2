module seneca.college.vmums {
    requires javafx.controls;
    requires javafx.fxml;


    opens seneca.college.vmums to javafx.fxml;
    exports seneca.college.vmums;
}