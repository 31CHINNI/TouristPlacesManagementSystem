
package tourism.model;

public class TouristPlace {

    private int id;
    private String name;
    private String location;
    private String category;
    private double rating;

    public TouristPlace(int id, String name, String location,
                        String category, double rating) {

        this.id = id;
        this.name = name;
        this.location = location;
        this.category = category;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getCategory() {
        return category;
    }

    public double getRating() {
        return rating;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void display() {

        System.out.println("------------------------------");
        System.out.println("ID       : " + id);
        System.out.println("Name     : " + name);
        System.out.println("Location : " + location);
        System.out.println("Category : " + category);
        System.out.println("Rating   : " + rating);
        System.out.println("------------------------------");
    }
}

