package model;

public abstract class AbstractBidder extends Subject {
    public enum Event {
        BID, DECLINE
    }

    protected String name;
    protected int personalBid;

    // EFFECTS: constructs bidder with given name
    public AbstractBidder(String name) {
        this.name = name;
        this.personalBid = 0;
    }

    // getters
    public String getName() {
        return name;
    }

    public int getPersonalBid() {
        return personalBid;
    }

    // MODIFIES: this
    // EFFECTS: makes a bid greater than currentBid and notifies observers
    //          of an Event.BID event or declines to bid and notifies
    //          observers of an Event.DECLINE event
    protected abstract void makeBid(int currentBid);
}
