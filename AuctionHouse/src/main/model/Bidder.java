package model;

import java.util.Random;

public class Bidder extends AbstractBidder {
    private int maxBid;

    // EFFECTS: constructs bidder with given name and maximum bid (in $)
    public Bidder(String name, int maxBid) {
        super(name);
        this.maxBid = maxBid;
    }

    public int getMaxBid() {
        return maxBid;
    }

    // MODIFIES: this
    // EFFECTS: if currentHighestBid is less than maximum bid,
    //          generates a bid and notifies observers of an Event.BID event;
    //          otherwise declines to bid and notifies observers of
    //          an Event.DECLINE event.
    @Override
    public void makeBid(int currentHighestBid) {
        // TODO: complete the implementation of this method
        if (currentHighestBid < maxBid) {
            generateBid(currentHighestBid);
            notifyObservers(Event.BID);
        } else {
            notifyObservers(Event.DECLINE);
        }
    }

    // MODIFIES: this
    // EFFECTS: generates a random bid in range [currentBid + 1, currentBid + 10]
    //
    private void generateBid(int currentBid) {
        Random rand = new Random();
        personalBid = Math.min(maxBid, rand.nextInt(10) + (currentBid + 1));
    }
}



