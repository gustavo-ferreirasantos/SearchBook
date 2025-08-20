module com.demo.application {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.google.gson;

    opens org.demo.application to javafx.fxml, com.google.gson;
    exports org.demo.application;
}