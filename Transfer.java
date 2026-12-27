import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

public class Transfer {


    private static final Map<String, Double> rates = new HashMap<>();


    public static boolean fetchRates() {
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://open.er-api.com/v6/latest/USD")).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String json = response.body();
            rates.put("USD", 1.0);

            for (String currency : new String[]{"EUR", "GBP", "CAD"}) {
                String key = "\"" + currency + "\":";
                int idx = json.indexOf(key, json.indexOf("\"rates\""));
                int start = idx + key.length();
                int end = json.indexOf(",", start);
                rates.put(currency, Double.parseDouble(json.substring(start, end).trim()));
            }// end for
            return true;
        } catch (Exception e) {
            System.out.print("Failed to fetch exchange rates: " + e.getMessage());
            return false;
        }// end try catch
    }// end fetchRates

    public static double convert(double amount, String from, String to) {
        return (amount / rates.get(from.toUpperCase())) * rates.get(to.toUpperCase());
    }// end convert method




}// end Transfer Class
