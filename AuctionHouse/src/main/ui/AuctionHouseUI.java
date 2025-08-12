package ui;

import java.util.Scanner;
import model.*;

public class AuctionHouseUI implements Observer {
    private Scanner userInput;
    private AuctionHouse auctionHouse;

    // EFFECTS: runs an auction
    public AuctionHouseUI() {
        userInput = new Scanner(System.in);
        boolean itemSold = false;
        populateAuctionHouse();

        while (!itemSold) {
            printCurrentStateOfBidding();

            System.out.println("Would you like to start a round of bidding? (y/n): ");
            String userResponse = userInput.next();

            if (userResponse.equalsIgnoreCase("y")) {
                auctionHouse.doBiddingRound();
            } else {
                displayFinalBid();
                itemSold = true;
            }
        }
    }

    // EFFECTS: prints current state of bidding on console
    private void printCurrentStateOfBidding() {
        AbstractBidder highestBidder = auctionHouse.getHighestBidder();
        System.out.print("\nThe current highest bid is $" + auctionHouse.getHighestBid());

        if (highestBidder != null) {
            System.out.println(", placed by " + highestBidder.getName());
        } else {
            System.out.println();
        }
    }

    // MODIFIES: this
    // EFFECTS: populates auction house with one interactive bidder and
    //          automated bidders
    private void populateAuctionHouse() {
        Auctioneer auctioneer = new Auctioneer("John Smith");
        auctionHouse = new AuctionHouse(auctioneer);
        addInteractiveBidder();
        addAutomatedBidder("Anthony Smith", 45);
        addAutomatedBidder("Ian Woo", 55);
        addAutomatedBidder("Elisa Smith", 65);
        addAutomatedBidder("James Young", 5);
        addAutomatedBidder("Amy Zhong", 5);
        addAutomatedBidder("Jack Xiao", 8);
    }

    // MODIFIES: this
    // EFFECTS: adds automated bidder with name and maximum bid to
    //          auction house
    private void addAutomatedBidder(String name, int maxBid) {
        Bidder b = new Bidder(name, maxBid);
        auctionHouse.addBidder(b);
    }

    // MODIFIES: this
    // EFFECTS: prompts user for name and adds them as interactive bidder
    //          to auction house
    private void addInteractiveBidder() {
        System.out.println("Welcome!");
        System.out.println("Note that all bids at this auction house are in whole dollar amounts!");
        System.out.println("Please enter your name: ");
        String userName = userInput.next();
        InteractiveBidder interactiveBidder = new InteractiveBidder(userName, userInput);
        auctionHouse.addBidder(interactiveBidder);
    }

    // EFFECTS: displays winning bid and bidder on console
    private void displayFinalBid() {
        System.out.println();
        System.out.print("The item has been sold to " + auctionHouse.getHighestBidder().getName());
        System.out.println(" at a price of $" + auctionHouse.getHighestBid());
    }

    @Override
    public void update(Subject subject, Object object) {
        AbstractBidder bidder = (AbstractBidder) subject;
        AbstractBidder.Event event = (AbstractBidder.Event) object;

        switch (event) {
            case BID:
                System.out.println(bidder.getName() + " has placed a bid.");
                break;
            case DECLINE:
                System.out.println(bidder.getName() + " has declined a bid.");
                break;
        }
    }
}