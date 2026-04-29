module com.litzysystems.mensajepolimorfismo {
    requires javafx.controls;
    requires javafx.fxml;

    // Esto permite que JavaFX lea tus vistas FXML
    opens com.litzysystems.mensajepolimorfismo to javafx.fxml;

    // ESTA ES LA LÍNEA CLAVE: Permite que JavaFX acceda a tus controladores
    opens com.litzysystems.mensajepolimorfismo.controller to javafx.fxml;

    // Exporta el paquete principal para que se pueda ejecutar
    exports com.litzysystems.mensajepolimorfismo;
}
