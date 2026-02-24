module com.kurz {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires java.sql;
    
    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;

    opens com.kurz to javafx.fxml;
    exports com.kurz;

    opens com.kurz.objects to javafx.fxml;
    exports com.kurz.objects;
}