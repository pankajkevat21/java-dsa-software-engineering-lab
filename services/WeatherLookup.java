package services;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WeatherLookup {
    private static final HttpClient CLIENT = HttpClient.newHttpClient();

    static String request(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .GET()
            .build();

        HttpResponse<String> response = CLIENT.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new IOException("API request failed with status " + response.statusCode());
        }

        return response.body();
    }

    static String extract(String json, String key) {
        Pattern pattern = Pattern.compile("\\\"" + Pattern.quote(key) + "\\\"\\s*:\\s*(?:\\\"([^\\\"]*)\\\"|([-+]?\\d+(?:\\.\\d+)?))");
        Matcher matcher = pattern.matcher(json);

        if (!matcher.find()) {
            throw new IllegalArgumentException("Could not find '" + key + "' in API response.");
        }

        return matcher.group(1) != null ? matcher.group(1) : matcher.group(2);
    }

    static String weatherDescription(int weatherCode) {
        return switch (weatherCode) {
            case 0 -> "Clear sky";
            case 1, 2, 3 -> "Mainly clear, partly cloudy, or overcast";
            case 45, 48 -> "Fog";
            case 51, 53, 55, 56, 57 -> "Drizzle";
            case 61, 63, 65, 66, 67 -> "Rain";
            case 71, 73, 75, 77 -> "Snow";
            case 80, 81, 82 -> "Rain showers";
            case 85, 86 -> "Snow showers";
            case 95 -> "Thunderstorm";
            case 96, 99 -> "Thunderstorm with hail";
            default -> "Unknown weather condition";
        };
    }

    static void showWeather(String city) throws IOException, InterruptedException {
        String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);
        String geocodingUrl = "https://geocoding-api.open-meteo.com/v1/search?name="
            + encodedCity + "&count=1&language=en&format=json";
        String locationJson = request(geocodingUrl);

        if (!locationJson.contains("\"results\"")) {
            System.out.println("Location not found.");
            return;
        }

        String locationName = extract(locationJson, "name");
        String country = extract(locationJson, "country");
        String latitude = extract(locationJson, "latitude");
        String longitude = extract(locationJson, "longitude");

        String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude="
            + latitude + "&longitude=" + longitude
            + "&current=temperature_2m,relative_humidity_2m,weather_code,wind_speed_10m"
            + "&timezone=auto";
        String weatherJson = request(weatherUrl);
        int currentStart = weatherJson.indexOf("\"current\":");

        if (currentStart < 0) {
            throw new IOException("Current weather data is missing from the API response.");
        }

        String currentJson = weatherJson.substring(currentStart);

        double temperature = Double.parseDouble(extract(currentJson, "temperature_2m"));
        double humidity = Double.parseDouble(extract(currentJson, "relative_humidity_2m"));
        int weatherCode = Integer.parseInt(extract(currentJson, "weather_code"));
        double windSpeed = Double.parseDouble(extract(currentJson, "wind_speed_10m"));
        String updatedAt = extract(currentJson, "time");

        System.out.println("\nWeather for " + locationName + ", " + country);
        System.out.println("Updated: " + updatedAt);
        System.out.printf("Temperature: %.1f°C%n", temperature);
        System.out.println("Condition: " + weatherDescription(weatherCode));
        System.out.printf("Humidity: %.0f%%%n", humidity);
        System.out.printf("Wind speed: %.1f km/h%n", windSpeed);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a city: ");
            String city = scanner.nextLine().trim();

            if (city.isEmpty()) {
                System.out.println("City cannot be empty.");
                return;
            }

            showWeather(city);
        } catch (IOException | InterruptedException | IllegalArgumentException exception) {
            System.out.println("Unable to fetch weather: " + exception.getMessage());
        }
    }
}
