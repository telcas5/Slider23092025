package es.telmocas;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App extends Application {


    private static final Logger logger = LoggerFactory.getLogger(App.class);


    @Override
    public void start(Stage stage) {
        try {
            logger.debug("Intentando cargar FXML");
            FXMLLoader loaded = new FXMLLoader(getClass().getResource("/fxml/slider23Sep.fxml"));
            Scene scene = new Scene(loaded.load());
            logger.info("FXML cargado");

            // Comprobar que el archivo de CSS existe y si no mostrar una alerta
            logger.debug("Buscando archivo CSS");
            var archivoCSS = getClass().getResource("/css/estilo.css");
            if (archivoCSS != null) {
                logger.info("CSS cargado");
                scene.getStylesheets().add(archivoCSS.toExternalForm());
            } else {
                logger.error("No ha podido cargar CSS");
                new Alert(Alert.AlertType.INFORMATION, "No se ha podido cargar el CSS").showAndWait();
            }

            logger.info("Cargando aplicación");
            stage.setTitle("Slider 23092025");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();

        } catch (Exception e) {
            logger.error("Error al cargar la aplicación", e);
            new Alert(Alert.AlertType.ERROR, "Error al cargar la aplicación").showAndWait();
        }
    }

    public static void main(String[] args) {
        logger.info("Iniciando aplicacion");
        launch();
    }

}