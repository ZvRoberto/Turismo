package service;

public class Profile {
    private String type;
    private String description;

    public Profile(String type, String description) {
        this.type = type;
        this.description = description;
    }

    public String getType() { return type; }
    public String getDescription() { return description; }
}


