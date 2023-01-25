package model;


import model.media.AbstractMedia;
import model.media.Movie;
import model.media.Photo;
import model.media.Song;

public class Main {
    public static void main(String[] args) {
        IPod nano = new IPod("John");
        Movie m1 = new Movie("Dunkirk (2017)", "Christopher Nolan", "Drama", 107);
        Song s1 = new Song("Writing's on the Wall", "Sam Smith", "Ballad", 3.02);
        Photo p1 = new Photo("Moonrise", "Ansel Adams", "Landscape", "Yosemite");
        // TODO: add more examples of media files you might find on an iPod below


        // TODO: add the objects you've constructed above to the iPod (nano)

        System.out.println(nano.getName() + "'s iPod contains: ");
        // TODO: apply the Iterator Design Pattern so that the following for-each loop compiles
        for (AbstractMedia m : nano) {
            System.out.println(m.getName() + " by: " + m.getCreator());
        }

        // TODO: run the application and verify that the for-each iterates over all AbstractMedia in nano
    }


}