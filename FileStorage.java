
package tourism.storage;

import java.io.*;
import java.util.ArrayList;
import tourism.model.TouristPlace;

public class FileStorage {

    private static final String FILE_NAME = "tourist_places.txt";

    public static void savePlaces(ArrayList<TouristPlace> places) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (TouristPlace p : places) {

                writer.write(
                    p.getId() + "|" +
                    p.getName() + "|" +
                    p.getLocation() + "|" +
                    p.getCategory() + "|" +
                    p.getRating()
                );

                writer.newLine();
            }

            System.out.println("Records saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving records: " + e.getMessage());
        }
    }

    public static ArrayList<TouristPlace> loadPlaces() {

        ArrayList<TouristPlace> places = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return places;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length != 5) {
                    continue;
                }

                try {
                    int id = Integer.parseInt(data[0]);
                    double rating = Double.parseDouble(data[4]);

                    if (id <= 0 || rating < 0 || rating > 5
                            || data[1].trim().isEmpty()
                            || data[2].trim().isEmpty()
                            || data[3].trim().isEmpty()) {
                        continue;
                    }

                    TouristPlace p = new TouristPlace(
                        id, data[1], data[2], data[3], rating
                    );

                    places.add(p);

                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading records: " + e.getMessage());
        }

        return places;
    }
}

