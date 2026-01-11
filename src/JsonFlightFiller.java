import javax.json.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class JsonFlightFiller {
    private ArrayList<Flight> list;

    public JsonFlightFiller(String jsonString, World w) {
        this.list = new ArrayList<>();
        try {
            // Lecture du flux JSON [cite: 340, 341]
            InputStream is = new ByteArrayInputStream(jsonString.getBytes(StandardCharsets.UTF_8));
            JsonReader rdr = Json.createReader(is);
            JsonObject obj = rdr.readObject();
            JsonArray results = obj.getJsonArray("data"); // Le champ "data" contient les vols [cite: 343]

            for (JsonObject result : results.getValuesAs(JsonObject.class)) {
                try {
                    // Extraction des données du vol
                    JsonObject flightObj = result.getJsonObject("flight");
                    int number = Integer.parseInt(flightObj.getString("number", "0"));

                    JsonObject airlineObj = result.getJsonObject("airline");
                    String airlineName = airlineObj.getString("name", "");
                    String airlineCode = airlineObj.getString("iata", "");

                    // Récupération des codes IATA de départ et d'arrivée
                    String depIata = result.getJsonObject("departure").getString("iata", "");
                    String arrIata = result.getJsonObject("arrival").getString("iata", "");

                    // Extraction et parsing des dates (Format ISO)
                    String arrTimeStr = result.getJsonObject("arrival").getString("scheduled", "");
                    String depTimeStr = result.getJsonObject("departure").getString("scheduled", "");

                    DateTimeFormatter formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
                    LocalDateTime arrTime = LocalDateTime.parse(arrTimeStr, formatter);
                    LocalDateTime depTime = LocalDateTime.parse(depTimeStr, formatter);

                    // On retrouve les objets Aeroport dans le World [cite: 73]
                    Aeroport depAir = w.findByCode(depIata);
                    Aeroport arrAir = w.findByCode(arrIata);

                    if (depAir != null && arrAir != null) {
                        list.add(new Flight(airlineCode, airlineName, arrTime, depTime, number, arrAir, depAir));
                    }
                } catch (Exception e) {
                    // Ignorer les vols dont les données sont incomplètes
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Flight> getList() { return list; }
}