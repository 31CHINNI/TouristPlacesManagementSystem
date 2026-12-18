package tourism;

import java.util.*;

class TouristPlace {
    int id;
    String name;
    String location;
    String category;
    double rating;

    TouristPlace(int id, String name, String location,
                 String category, double rating) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.category = category;
        this.rating = rating;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Category: " + category);
        System.out.println("Rating: " + rating);
        System.out.println("-------------------------");
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<TouristPlace> places = new ArrayList<>();
    static HashMap<String, TouristPlace> placeMap = new HashMap<>();
    static Stack<String> recentSearches = new Stack<>();
    static Queue<String> travelQueue = new LinkedList<>();

    static void addPlace() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Place Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Rating: ");
        double rating = sc.nextDouble();

        TouristPlace p = new TouristPlace(
            id, name, location, category, rating
        );

        places.add(p);
        placeMap.put(name.toLowerCase(), p);

        System.out.println("Tourist place added successfully!");
    }

    static void viewPlaces() {
        if (places.isEmpty()) {
            System.out.println("No tourist places available.");
            return;
        }

        for (TouristPlace p : places) {
            p.display();
        }
    }

    static void searchPlace() {
        sc.nextLine();

        System.out.print("Enter place name to search: ");
        String name = sc.nextLine();

        TouristPlace p = placeMap.get(name.toLowerCase());

        if (p != null) {
            System.out.println("Place Found!");
            p.display();
            recentSearches.push(p.name);
        } else {
            System.out.println("Place not found.");
        }
    }

    static void updatePlace() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (TouristPlace p : places) {
            if (p.id == id) {
                placeMap.remove(p.name.toLowerCase());

                System.out.print("Enter new name: ");
                p.name = sc.nextLine();

                System.out.print("Enter new location: ");
                p.location = sc.nextLine();

                System.out.print("Enter new category: ");
                p.category = sc.nextLine();

                System.out.print("Enter new rating: ");
                p.rating = sc.nextDouble();

                placeMap.put(p.name.toLowerCase(), p);

                System.out.println("Place updated successfully!");
                return;
            }
        }

        System.out.println("Place not found.");
    }

    static void deletePlace() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        Iterator<TouristPlace> it = places.iterator();

        while (it.hasNext()) {
            TouristPlace p = it.next();

            if (p.id == id) {
                placeMap.remove(p.name.toLowerCase());
                it.remove();
                System.out.println("Place deleted successfully!");
                return;
            }
        }

        System.out.println("Place not found.");
    }

    static void sortPlaces() {
        places.sort(
            (a, b) -> Double.compare(b.rating, a.rating)
        );

        System.out.println("Places sorted by highest rating!");
        viewPlaces();
    }

    static void addToTravelQueue() {
        sc.nextLine();

        System.out.print("Enter destination name: ");
        String name = sc.nextLine();

        if (placeMap.containsKey(name.toLowerCase())) {
            travelQueue.offer(name);
            System.out.println("Destination added to travel plan!");
        } else {
            System.out.println("Place not found.");
        }
    }

    static void viewTravelQueue() {
        System.out.println("Your Travel Plan: " + travelQueue);
    }

    static void viewRecentSearches() {
        System.out.println("Recent Searches: " + recentSearches);
    }

    public static void main(String[] args) {

        places.add(new TouristPlace(
            1, "Taj Mahal", "Agra", "Historical", 4.9
        ));

        places.add(new TouristPlace(
            2, "Goa Beach", "Goa", "Beach", 4.5
        ));

        places.add(new TouristPlace(
            3, "Hampi", "Karnataka", "Historical", 4.8
        ));

        for (TouristPlace p : places) {
            placeMap.put(p.name.toLowerCase(), p);
        }

        int choice;

        do {
            System.out.println("\n===== TOURIST PLACES MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Tourist Place");
            System.out.println("2. View All Places");
            System.out.println("3. Search Place");
            System.out.println("4. Update Place");
            System.out.println("5. Delete Place");
            System.out.println("6. Sort Places by Rating");
            System.out.println("7. Add Destination to Travel Plan");
            System.out.println("8. View Travel Plan");
            System.out.println("9. View Recent Searches");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addPlace(); break;
                case 2: viewPlaces(); break;
                case 3: searchPlace(); break;
                case 4: updatePlace(); break;
                case 5: deletePlace(); break;
                case 6: sortPlaces(); break;
                case 7: addToTravelQueue(); break;
                case 8: viewTravelQueue(); break;
                case 9: viewRecentSearches(); break;
                case 0: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}


