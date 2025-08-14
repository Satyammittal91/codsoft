package Task4;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Step 1: User inputs
            System.out.print("Enter base currency (e.g., USD, INR, EUR): ");
            String baseCurrency = sc.next().toUpperCase();

            System.out.print("Enter target currency (e.g., USD, INR, EUR): ");
            String targetCurrency = sc.next().toUpperCase();

            System.out.print("Enter amount to convert: ");
            double amount = sc.nextDouble();

            // Step 2: Fetch exchange rate from API
            String urlStr = "https://api.exchangerate-api.com/v4/latest/" + baseCurrency;
            URI uri = URI.create(urlStr);
            URL url = uri.toURL();
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Step 3: Read API response
            Scanner urlScanner = new Scanner(url.openStream());
            StringBuilder jsonResponse = new StringBuilder();
            while (urlScanner.hasNext()) {
                jsonResponse.append(urlScanner.nextLine());
            }
            urlScanner.close();

            // Step 4: Extract exchange rate (manual parsing)
            String json = jsonResponse.toString();
            String searchKey = "\"" + targetCurrency + "\":";
            int index = json.indexOf(searchKey);
            if (index == -1) {
                System.out.println(" Currency not found in API response.");
                return;
            }
            int startIndex = index + searchKey.length();
            int endIndex = json.indexOf(",", startIndex);
            if (endIndex == -1) { // last element in JSON
                endIndex = json.indexOf("}", startIndex);
            }
            String rateStr = json.substring(startIndex, endIndex).trim();
            double exchangeRate = Double.parseDouble(rateStr);

            // Step 5: Convert currency
            double convertedAmount = amount * exchangeRate;

            // Step 6: Display result
            System.out.printf(" %.2f %s = %.2f %s%n", amount, baseCurrency, convertedAmount, targetCurrency);

        } catch (Exception e) {
            System.out.println(" Error: " + e.getMessage());
            System.out.println("Check your internet connection or currency codes.");
        }

        sc.close();
    }
}
