module com.litzysystems.personapoli {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.litzysystems.personapoli to javafx.fxml;
    opens com.litzysystems.personapoli.controller to javafx.fxml;
    exports com.litzysystems.personapoli;
    exports com.litzysystems.personapoli.controller;

}



