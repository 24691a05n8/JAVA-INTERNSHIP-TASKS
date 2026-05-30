import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class RestApiClient {

    public static void main(String[] args) {

        try {

            String apiUrl =
                    "https://api.agify.io/?name=heena";

           URL url = java.net.URI.create(apiUrl).toURL();

            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    connection.getInputStream()));

            String line;
            StringBuilder response =
                    new StringBuilder();

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            String result = response.toString();

            System.out.println("Structured Response");
            System.out.println("-------------------");
            System.out.println(result);

            connection.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}