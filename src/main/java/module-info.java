module com.example.si {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;

    opens com.example.si to javafx.fxml;
    exports com.example.si;
}