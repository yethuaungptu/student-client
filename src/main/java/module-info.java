module com.example.student_client {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires com.almasb.fxgl.all;
    requires com.fasterxml.jackson.databind;

    // Open root package (if FXML exists there)
    opens com.example.student_client to javafx.fxml;

    // 🔴 REQUIRED: open controller package
    opens com.example.student_client.controller to javafx.fxml;
    opens com.example.student_client.model to javafx.base,com.fasterxml.jackson.databind;

    exports com.example.student_client;
}
