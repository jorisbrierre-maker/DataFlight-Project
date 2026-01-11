import javafx.application.Application;
import javafx.scene.AmbientLight;
import javafx.scene.PerspectiveCamera;
import javafx.scene.Scene;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.PickResult;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Interface extends Application {
    private double mousePosX;
    private double mousePosY;

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("DataFlight - Catch me if you can!");

        // Initialisation des données et du groupe Earth
        World world = new World("data/airport-codes_no_comma.csv");
        Earth earthGroup = new Earth();

        // Configuration de la Scène avec buffer de profondeur activé
        // On utilise directement earthGroup comme racine pour la gestion 3D
        Scene theScene = new Scene(earthGroup, 800, 600, true);
        theScene.setFill(Color.BLACK);

        // Mise en place de la caméra Perspective
        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-1000);
        camera.setNearClip(0.1);
        camera.setFarClip(2000.0);
        camera.setFieldOfView(35);
        theScene.setCamera(camera);

        // Ajout d'une lumière ambiante pour rendre les objets visibles
        earthGroup.getChildren().add(new AmbientLight(Color.WHITE));

        // Gestion des événements (Zoom et Clic)
        theScene.addEventHandler(MouseEvent.ANY, event -> {

            // Gestion du Zoom et Mouvement (Drag vertical)
            if (event.getEventType() == MouseEvent.MOUSE_PRESSED) {
                mousePosX = event.getSceneX();
                mousePosY = event.getSceneY();
            }
            if (event.getEventType() == MouseEvent.MOUSE_DRAGGED) {
                double deltaY = event.getSceneY() - mousePosY;
                camera.setTranslateZ(camera.getTranslateZ() + deltaY);
                mousePosY = event.getSceneY();
            }

            // Identification de l'aéroport par CLIC DROIT (SECONDARY)
            if (event.getButton() == MouseButton.SECONDARY && event.getEventType() == MouseEvent.MOUSE_CLICKED) {
                PickResult res = event.getPickResult();

                // Vérification que le clic a bien touché la sphère
                if (res.getIntersectedNode() == earthGroup.getSph() && res.getIntersectedTexCoord() != null) {
                    double u = res.getIntersectedTexCoord().getX();
                    double v = res.getIntersectedTexCoord().getY();

                    // Conversion des coordonnées de texture en Latitude/Longitude (Listing 8) [cite: 5, 302]
                    double lat = 180 * (0.5 - v);
                    double lon = 360 * (u - 0.5);

                    // Recherche de l'aéroport le plus proche (Ordre : Latitude, Longitude)
                    Aeroport nearest = world.findNearestAirport(lat, lon);
                    if (nearest != null) {
                        System.out.println("Aéroport trouvé : " + nearest.getCode());
                        earthGroup.displayRedSphere(nearest);
                    }
                }
            }
        });

        primaryStage.setScene(theScene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}