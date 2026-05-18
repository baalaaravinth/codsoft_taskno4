import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class CurrencyConverter {

    public double convertCurrency(String base,
                                  String target,
                                  double amount) {

        try {

            String apiUrl =
                    "https://api.exchangerate-api.com/v4/latest/" + base;

            URL url = new URL(apiUrl);

            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    connection.getInputStream()));

            StringBuilder response = new StringBuilder();

            String line;

            while ((line = reader.readLine()) != null) {

                response.append(line);
            }

            reader.close();

            String jsonData = response.toString();

            String searchKey = "\"" + target + "\":";

            int index = jsonData.indexOf(searchKey);

            if (index == -1) {

                System.out.println("Invalid Currency Code.");
                return -1;
            }

            int start =
                    index + searchKey.length();

            int end =
                    jsonData.indexOf(",", start);

            double exchangeRate =
                    Double.parseDouble(
                            jsonData.substring(start, end));

            return amount * exchangeRate;

        } catch (Exception e) {

            System.out.println("Error Fetching Exchange Rate.");
            return -1;
        }
    }
}