package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AuctionHouse {
    private Auctioneer auctioneer;
    private List<AbstractBidder> bidders;
    private AbstractBidder highestBidder;
    private int highestBid;

    // EFFECTS: constructs auction house with auctioneer and no bidders,
    //          with a highest bid of 0.0 and no associated bidder
    public AuctionHouse(Auctioneer auctioneer) {
        this.auctioneer = auctioneer;
        this.bidders = new ArrayList<>();
        this.highestBidder = null;
        this.highestBid = 0;
    }

    // MODIFIES: this
    // EFFECTS: adds bidder to this auction house
    public void addBidder(AbstractBidder bidder) {
        bidders.add(bidder);
        bidder.addObserver(auctioneer);
    }

    // MODIFIES: this
    // EFFECTS: conducts a round of bidding and updates the
    //          highest bidder and highest bid at end of round;
    //          bidders are invited to bid in random order
    public void doBiddingRound() {
        int highestBidSoFar = auctioneer.getHighestBidSoFar();
        Collections.shuffle(bidders);

        for (AbstractBidder bidder : bidders) {
            bidder.makeBid(highestBidSoFar);
        }

        highestBidder = auctioneer.getHighestBidderSoFar();
        highestBid = auctioneer.getHighestBidSoFar();
    }

    public AbstractBidder getHighestBidder() {
        return highestBidder;
    }

    public int getHighestBid() {
        return highestBid;
    }
}
