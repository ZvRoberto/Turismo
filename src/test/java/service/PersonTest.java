package service;

import org.junit.Test;
import static org.junit.Assert.*;

public class PersonTest {

    @Test
    public void createPersonAndAddPhotoAndPlace() {
        Profile profile = new Profile("Turista", "Le gusta viajar y la comida mexicana");
        Person person = new Person("Roberto", "Medrano", profile);

        Photo photo = new Photo("jpg", "/images/r1.jpg", 76);
        Place place = new Place("Playa Delfines", "Mexico", "1111-2223");

        person.addPhoto(photo);
        person.addPlace(place);

        assertEquals("Juan", person.getFirstName());
        assertEquals(1, person.getPhotos().size());
        assertEquals(1, person.getPlaces().size());
    }
}
