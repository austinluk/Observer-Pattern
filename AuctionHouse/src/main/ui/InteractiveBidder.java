package ui;

import model.AbstractBidder;

import java.util.Scanner;

public class InteractiveBidder extends AbstractBidder {
    private Scanner userInput;

    public InteractiveBidder(String name, Scanner userInput) {
        super(name);
        this.userInput = userInput;
    }

    // MODIFIES: this
    // EFFECTS: makes a bid greater than currentBid and notifies observers
    //          of an Event.BID event
    @Override
    public void makeBid(int currentHighestBid) {
        generateBid(currentHighestBid);
        // TODO: notify observers bid was made
    }

    // MODIFIES: this
    // EFFECTS: repeatedly prompts user until bid greater than
    //          currentHighestBid is entered
    private void generateBid(int currentHighestBid) {
        int bid = -1;

        while (bid <= currentHighestBid) {
            System.out.print("Enter your bid: $");
            bid = userInput.nextInt();
        }

        personalBid = bid;
    }
}
