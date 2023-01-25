package model;

public class IPod {

    private String name;

    // TODO: add fields to represent this iPod's collections of Movies, Photos, and Songs

    public IPod(String name) {
        this.name = name;
    }

    // getters
    public String getName() {
        return name;
    }

    // TODO: apply Iterator Design Pattern so that iPod is iterable over all its media items
}