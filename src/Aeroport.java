/**
 * Classe modèle (POJO) pour stocker les informations d'un aéroport.
 * Elle contient les 5 attributs principaux issus du CSV.
 */
public class Aeroport {

    // --- 5 Attributs ---
    // Ils sont "private" pour respecter l'encapsulation.
    private String code; // Code IATA ou ident (ex: "ORY")
    private String name; // Le nom complet (ex: "Orly")
    private double latitude;
    private double longitude;
    private String iso_country; // Le code pays (ex: "FR")

    /**
     * Constructeur de la classe Aeroport.
     * Il initialise les 5 attributs.
     *
     * @param code        Le code IATA ou ident
     * @param name        Le nom complet de l'aéroport
     * @param latitude    La latitude en degrés
     * @param longitude   La longitude en degrés
     * @param iso_country Le code pays (ex: "FR", "US", "CN")
     */
    public Aeroport(String code, String name, double latitude, double longitude, String iso_country) {
        this.code = code;
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.iso_country = iso_country;
    }

    // --- 5 Méthodes "Getters" ---
    // Ce sont les 5 méthodes qui permettent de lire les attributs.

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getIso_country() {
        return iso_country;
    }

    /**
     * Méthode "bonus" pour afficher l'objet facilement.
     */
    @Override
    public String toString() {
        return "Aeroport {" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", iso_country='" + iso_country + '\'' +
                '}';
    }
}