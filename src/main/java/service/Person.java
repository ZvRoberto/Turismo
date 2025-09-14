package service;

import java.util.ArrayList;
import java.util.List;

public class Person {
    private String firstName;
    private String lastName;
    private Profile profile;
    private List<Photo> photos;
    private List<Place> places;

    public Person(String firstName, String lastName, Profile profile) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.profile = profile;
        this.photos = new ArrayList<>();
        this.places = new ArrayList<>();
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public Profile getProfile() { return profile; }
    public List<Photo> getPhotos() { return photos; }
    public List<Place> getPlaces() { return places; }

    public void addPhoto(Photo photo) {
        photos.add(photo);
    }

    public void addPlace(Place place) {
        places.add(place);
    }
}
