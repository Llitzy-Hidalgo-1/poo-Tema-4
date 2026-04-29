module com.litzysystems.veiculopolimorfismo {

    requires javafx.controls;
    requires javafx.fxml;
    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.litzysystems.veiculopolimorfismo to javafx.fxml;
    exports com.litzysystems.veiculopolimorfismo;
    exports com.litzysystems.veiculopolimorfismo.clases;
    opens com.litzysystems.veiculopolimorfismo.clases to javafx.fxml;

}

