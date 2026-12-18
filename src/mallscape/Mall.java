
package mallscape;

public class Mall {

    private String name;
    private String city;
    private String description;

    // Constructor
    public Mall(String name, String city, String description) {

        this.name = name;
        this.city = city;
        this.description = description;
    }

    // Get Mall Name
    public String getName() {
        return name;
    }

    // Get City
    public String getCity() {
        return city;
    }

    // Get Description
    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return name + " - " + city;
    }
}
