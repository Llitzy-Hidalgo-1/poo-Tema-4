module com.litzysystems.animalpolimorfismo {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.litzysystems.animalpolimorfismo to javafx.fxml;
    opens com.litzysystems.animalpolimorfismo.controller to javafx.fxml;
    exports com.litzysystems.animalpolimorfismo;
    exports com.litzysystems.animalpolimorfismo.controller;
}