package model;

public class IPod {

    private String name;

    // TODO: add fields to represent this iPod's collections of Movies, Photos, and Songs;
    // assume that you want to store each of the three collections separately

    public IPod(String name) {
        this.name = name;
    }

    // getters
    public String getName() {
        return name;
    }

    // TODO: apply Iterator Design Pattern so that iPod is iterable over all of its media collections
}