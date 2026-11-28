import com.google.gson.JsonObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;

public class ProductInfo {

    public String retrieveProduct(String url) {
        // "CARTSCOUT_API_KEY" is declared as an environment variable to prevent the API key from being displayed on GitHub
        String apiKey = System.getenv("CARTSCOUT_API_KEY");

        /**
         * Ran into prior bugs when trying to retrieve information utilizing only Gson, so utilized JsonObjects instead.
         * This will help me extract data and store them into individual variables, which help me store them as products
         * more easily. This will be showcased more thoroughly in the Main.java file.
         */

        JsonObject body = new JsonObject();
        body.addProperty("url", url);

        try (HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://cartscout-api.p.rapidapi.com/api/v1/products/extract"))
                    .header("X-RapidAPI-Key", apiKey)
                    .header("X-RapidAPI-Host", "cartscout-api.p.rapidapi.com")
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            return response.body();

        // Error handling here in case there are problems with the API or too many requests being processed at once
        } catch (IOException e) {
            IO.println("Failed to connect to the CartScout API");
        } catch (InterruptedException e) {
            IO.println("Request for url was interrupted");
        }
        return null;
    }

}