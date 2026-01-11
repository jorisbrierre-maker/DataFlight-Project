public class Main {

    /**
     * Méthode principale (main) : le point d'entrée de notre programme.
     * C'est ici que nous allons tester nos classes Aeroport et World.
     */
    public static void main(String[] args) {

        System.out.println("--- Début du test de la classe World ---");

        // 1. Créer une instance de World, en lui donnant le chemin du fichier CSV.
        // Le constructeur de World va s'exécuter et charger les aéroports.
        World world = new World("data/airport-codes_no_comma.csv");

        // 2. Afficher le nombre d'aéroports chargés (on s'attend à environ 1100)
        System.out.println("Nombre d'aéroports (large_airport) chargés : " + world.getList().size());

        // 3. Test de findByCode() (Section 4.3 du PDF)
        String orlyCode = "ORY";
        Aeroport orly = world.findByCode(orlyCode);
        if (orly != null) {
            System.out.println("Test findByCode('ORY') : Trouvé !");
            // On utilise la méthode toString() qu'on a définie dans Aeroport
            System.out.println(orly.toString());
        } else {
            System.out.println("Test findByCode('ORY') : Echec, aéroport non trouvé.");
        }

        // 4. Test de findNearestAirport() (Coordonnées de l'ENSEA)
        double ensea_lat = 49.04353;
        double ensea_lon = 2.06886;

        System.out.println("\nTest findNearestAirport() depuis l'ENSEA (lat=" + ensea_lat + ", lon=" + ensea_lon + ")...");
        Aeroport nearest = world.findNearestAirport(ensea_lat, ensea_lon);

        if (nearest != null) {
            System.out.println("Aéroport le plus proche trouvé :");
            System.out.println(nearest.toString());

            // 5. Test de distance() (Bonus : on calcule la distance)
            // On s'assure qu'Orly a été trouvé pour faire ce test
            if (orly != null) {
                double dist = world.distance(orly, nearest);
                System.out.printf("\nDistance entre l'aéroport trouvé (%s) et Orly (%s) : %.2f km\n",
                        nearest.getCode(), orly.getCode(), dist);
            }

        } else {
            System.out.println("Test findNearestAirport() : Echec, aucun aéroport trouvé.");
        }

        System.out.println("\n--- Fin du test ---");
    }
}