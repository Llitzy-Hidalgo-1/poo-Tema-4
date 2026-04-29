module com.litzysystems.tiendapolimorfismo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    
    opens com.litzysystems.tiendapolimorfismo.controller to javafx.fxml;

    opens com.litzysystems.tiendapolimorfismo to javafx.fxml;
    exports com.litzysystems.tiendapolimorfismo;
}