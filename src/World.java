import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class World {

    private ArrayList<Aeroport> list;

    /**
     * Constructeur de la classe World.
     * CORRIGÉ pour suivre la logique de parsing du PDF (replaceAll puis split).
     */
    public World(String fileName) {
        this.list = new ArrayList<Aeroport>();

        try (BufferedReader buf = new BufferedReader(new FileReader(fileName))) {

            // 1. Lire la première ligne (l'en-tête) et l'ignorer
            String s = buf.readLine();

            // 2. Boucler tant qu'il y a des lignes de données
            while ((s = buf.readLine()) != null) {

                // 3. Enlever les guillemets (selon le PDF)
                s = s.replaceAll("\"", "");

                // 4. Séparer la ligne en champs
                String fields[] = s.split(",");

                // 5. Vérifier que nous avons assez de champs (évite les erreurs)
                if (fields.length < 13) {
                    continue; // Ligne mal formée, on passe à la suivante
                }

                // 6. Filtrer par type "large_airport"
                if (fields[1].equals("large_airport")) {

                    try {
                        // 7. Extraire les données
                        String code = fields[9];        // "iata_code"
                        String name = fields[2];        // "name"
                        String iso_country = fields[5]; // "iso_country"

                        // --- C'EST LA CORRECTION IMPORTANTE ---
                        // La longitude est dans fields[11]
                        // La latitude est dans fields[12]
                        // On utilise trim() pour enlever les espaces
                        double longitude = Double.parseDouble(fields[11].trim());
                        double latitude = Double.parseDouble(fields[12].trim());

                        // 8. On crée et on ajoute l'aéroport
                        Aeroport airport = new Aeroport(code, name, latitude, longitude, iso_country);
                        this.list.add(airport);

                    } catch (NumberFormatException e) {
                        // Si longitude/latitude ne sont pas des nombres, on ignore cette ligne
                        // System.err.println("Erreur format nombre (ligne ignorée): " + s);
                    } catch (Exception e) {
                        // Autre erreur sur la ligne
                        // System.err.println("Erreur ligne (ignorée): " + s);
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier CSV !");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Une erreur inattendue est survenue.");
            e.printStackTrace();
        }

        System.out.println("Chargement terminé: " + this.list.size() + " 'large_airport' chargés.");
    }

    // --- LE RESTE DE LA CLASSE NE CHANGE PAS ---

    /**
     * Permet aux autres classes (ex: la vue 3D) de récupérer la liste complète.
     */
    public ArrayList<Aeroport> getList() {
        return this.list;
    }

    /**
     * Calcule la distance en kilomètres entre deux aéroports.
     */
    public double distance(Aeroport a1, Aeroport a2) {
        final int R = 6371; // Rayon de la Terre

        double latDistance = Math.toRadians(a2.getLatitude() - a1.getLatitude());
        double lonDistance = Math.toRadians(a2.getLongitude() - a1.getLongitude());

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(a1.getLatitude())) * Math.cos(Math.toRadians(a2.getLatitude()))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return R * c;
    }

    /**
     * Recherche un aéroport dans la liste par son code IATA.
     */
    public Aeroport findByCode(String code) {
        for (Aeroport airport : this.list) {
            if (airport.getCode().equalsIgnoreCase(code)) {
                return airport;
            }
        }
        return null;
    }

    /**
     * Trouve l'aéroport le plus proche d'un point géographique donné (latitude, longitude).
     */
    public Aeroport findNearestAirport(double latitude, double longitude) {
        Aeroport referencePoint = new Aeroport("REF", "Reference", latitude, longitude, "");
        Aeroport nearestAirport = null;
        double minDistance = Double.MAX_VALUE;

        for (Aeroport airport : this.list) {
            // On s'assure que l'aéroport a un code IATA (demandé par le PDF)
            if (!airport.getCode().isEmpty()) {
                double d = distance(referencePoint, airport);
                if (d < minDistance) {
                    minDistance = d;
                    nearestAirport = airport;
                }
            }
        }
        return nearestAirport;
    }
}