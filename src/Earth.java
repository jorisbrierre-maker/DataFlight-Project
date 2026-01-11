import javafx.animation.AnimationTimer;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;
import java.util.ArrayList;

public class Earth extends Group {
    private Sphere sph;
    private Rotate ry;
    private ArrayList<Sphere> yellowSphere;

    public Earth() {
        this.sph = new Sphere(300); // Rayon de 300 pixels
        this.yellowSphere = new ArrayList<>();

        this.ry = new Rotate(0, Rotate.Y_AXIS); // Axe de rotation Y
        this.getTransforms().add(ry);

        PhongMaterial earthMaterial = new PhongMaterial();
        earthMaterial.setDiffuseMap(new Image("file:data/earth.png")); //
        this.sph.setMaterial(earthMaterial);
        this.getChildren().add(sph);

        new AnimationTimer() {
            @Override
            public void handle(long time) {
                // Un tour complet en 15 secondes (15 milliards de ns) [cite: 282]
                double angle = (time % 15_000_000_000L) * 360.0 / 15_000_000_000L;
                ry.setAngle(angle);
            }
        }.start();
    }

    public Sphere createSphere(Aeroport a, Color color) {
        Sphere s = new Sphere(2); // Rayon de 2 [cite: 314]
        s.setMaterial(new PhongMaterial(color));

        double R = 300; // Rayon de la Terre
        double lat = a.getLatitude();
        double lon = a.getLongitude();

        // --- CORRECTION GÉOMÉTRIQUE ET EMPIRIQUE ---
        // On applique le facteur correctif (environ 1.1) pour aligner la texture
        double radLat = Math.toRadians(lat * 1.1);
        double radLon = Math.toRadians(lon);

        /* * Formules corrigées pour JavaFX (Y vers le bas) :
         * X = R * cos(lat) * sin(lon)
         * Y = -R * sin(lat)
         * Z = -R * cos(lat) * cos(lon)
         *
         */
        s.setTranslateX(R * Math.cos(radLat) * Math.sin(radLon));
        s.setTranslateY(-R * Math.sin(radLat));
        s.setTranslateZ(-R * Math.cos(radLat) * Math.cos(radLon));

        return s;
    }

    public void displayRedSphere(Aeroport a) {
        this.getChildren().add(createSphere(a, Color.RED)); //
    }

    public void displayYellowSphere(Aeroport a) {
        Sphere s = createSphere(a, Color.YELLOW);
        this.yellowSphere.add(s);
        this.getChildren().add(s);
    }

    public Sphere getSph() { return sph; }
}