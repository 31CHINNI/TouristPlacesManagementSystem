
package tourism.service;

import java.util.*;

import tourism.model.TouristPlace;
import tourism.storage.FileStorage;

public class TouristManagementSystem {

    private ArrayList<TouristPlace> places;

    private HashMap<Integer, TouristPlace> placeMap;

    private Stack<Integer> recentSearches;

    private Queue<Integer> travelQueue;

    public TouristManagementSystem() {

        places = FileStorage.loadPlaces();

        placeMap = new HashMap<>();
        recentSearches = new Stack<>();
        travelQueue = new LinkedList<>();

        for (TouristPlace p : places) {
            placeMap.put(p.getId(), p);
        }
    }

    // ADD TOURIST PLACE

    public void addPlace(int id, String name, String location,
                         String category, double rating) {

        if (id <= 0 || name.trim().isEmpty()
                || location.trim().isEmpty()
                || category.trim().isEmpty()
                || name.contains("|") || location.contains("|")
                || category.contains("|")
                || rating < 0 || rating > 5) {

            System.out.println("Invalid tourist place details.");
            return;
        }

        if (placeMap.containsKey(id)) {
            System.out.println("ID already exists.");
            return;
        }

        TouristPlace p = new TouristPlace(
            id, name, location, category, rating
        );

        places.add(p);
        placeMap.put(id, p);

        FileStorage.savePlaces(places);

        System.out.println("Tourist place added successfully!");
    }

    // VIEW ALL PLACES

    public void viewPlaces() {

        if (places.isEmpty()) {
            System.out.println("No tourist places available.");
            return;
        }

        for (TouristPlace p : places) {
            p.display();
        }
    }

    // SEARCH PLACE

    public void searchPlace(int id) {

        TouristPlace p = placeMap.get(id);

        if (p != null) {

            System.out.println("Tourist place found!");

            p.display();

            recentSearches.push(id);

        } else {
            System.out.println("Tourist place not found.");
        }
    }

    // UPDATE PLACE

    public void updatePlace(int id, String name,
            String location, String category, double rating) {

        TouristPlace p = placeMap.get(id);

        if (p == null) {
            System.out.println("Tourist place not found.");
            return;
        }

        if (name.trim().isEmpty() || location.trim().isEmpty()
                || category.trim().isEmpty()
                || name.contains("|") || location.contains("|")
                || category.contains("|")
                || rating < 0 || rating > 5) {

            System.out.println("Invalid details.");
            return;
        }

        p.setName(name);
        p.setLocation(location);
        p.setCategory(category);
        p.setRating(rating);

        FileStorage.savePlaces(places);

        System.out.println("Tourist place updated successfully!");
    }

    // DELETE PLACE

    public void deletePlace(int id) {

        TouristPlace p = placeMap.get(id);

        if (p == null) {
            System.out.println("Tourist place not found.");
            return;
        }

        places.remove(p);
        placeMap.remove(id);

        FileStorage.savePlaces(places);

        System.out.println("Tourist place deleted successfully!");
    }

    // SORT BY RATING

    public void sortPlaces() {

        places.sort(
            (p1, p2) ->
                Double.compare(p2.getRating(), p1.getRating())
        );

        System.out.println("Places sorted by highest rating.");

        viewPlaces();
    }

    // ADD DESTINATION TO QUEUE

    public void addToTravelQueue(int id) {

        if (placeMap.containsKey(id)) {

            travelQueue.offer(id);

            System.out.println("Destination added to travel plan.");

        } else {
            System.out.println("Tourist place not found.");
        }
    }

    // VIEW TRAVEL QUEUE

    public void viewTravelQueue() {

        if (travelQueue.isEmpty()) {
            System.out.println("Travel plan is empty.");
            return;
        }

        System.out.println("Your Travel Plan:");

        for (int id : travelQueue) {

            TouristPlace p = placeMap.get(id);

            if (p != null) {
                System.out.println(p.getName());
            }
        }
    }

    // VISIT NEXT DESTINATION

    public void visitNextDestination() {

        if (travelQueue.isEmpty()) {
            System.out.println("No destinations available.");
            return;
        }

        int id = travelQueue.poll();

        TouristPlace p = placeMap.get(id);

        if (p != null) {
            System.out.println("Next destination: " + p.getName());
        }
    }

    // RECENT SEARCHES USING STACK

    public void viewRecentSearches() {

        if (recentSearches.isEmpty()) {
            System.out.println("No recent searches.");
            return;
        }

        System.out.println("Recently Searched Places:");

        for (int id : recentSearches) {

            TouristPlace p = placeMap.get(id);

            if (p != null) {
                System.out.println(p.getName());
            }
        }
    }
}

