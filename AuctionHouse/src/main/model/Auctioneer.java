package model;

public class Auctioneer implements Observer{

    private String name;

    private int highestBidSoFar;
    private AbstractBidder highestBidderSoFar;

    // EFFECTS: constructs auctioneer with given name;
    //          highest bid in round so far is $0.00 with no associated bidder
    public Auctioneer(String name) {
        this.name = name;
        this.highestBidSoFar = 0;
        this.highestBidderSoFar = null;
    }

    // getters
    public String getName() {
        return name;
    }

    public int getHighestBidSoFar() {
        return highestBidSoFar;
    }

    public AbstractBidder getHighestBidderSoFar() {
        return highestBidderSoFar;
    }


    // MODIFIES: this
    // EFFECTS: opens for bidding on new item;
    //          highest bid is set to $0.00 with no associated bidder
    public void openBidding() {
        highestBidSoFar = 0;
        highestBidderSoFar = null;
    }

    // MODIFIES: this
    // EFFECTS: accepts bid from bidder; if bid is higher than the highest
    //          accepted so far, updates the highest bid in round and sets bidder
    //          to the highest bidder so far
    public void acceptBid(AbstractBidder bidder) {
        int bid = bidder.getPersonalBid();
        if (bid > highestBidSoFar) {
            highestBidSoFar = bid;
            highestBidderSoFar = bidder;
        }
    }

    @Override
    public void update(Subject subject, Object object) {
        AbstractBidder.Event event = (AbstractBidder.Event) object;
        if (event.equals(AbstractBidder.Event.BID)) {
            acceptBid((AbstractBidder) subject);
        }
    }
}





