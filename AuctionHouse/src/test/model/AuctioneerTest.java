package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class AuctioneerTest {
    private Auctioneer auctioneer;
    private Bidder bidder;

    @BeforeEach
    void setUp() {
        auctioneer = new Auctioneer("Paul");
        bidder = new Bidder("Jae", 50);
    }

    @Test
    void testConstructor() {
        assertEquals("Paul", auctioneer.getName());
        assertEquals(0, auctioneer.getHighestBidSoFar());
        assertNull(auctioneer.getHighestBidderSoFar());
    }

    @Test
    void testUpdateWithBid() {
        bidder.addObserver(auctioneer);
        bidder.makeBid(5);
        assertEquals(bidder.getPersonalBid(), auctioneer.getHighestBidSoFar());
        assertEquals(bidder, auctioneer.getHighestBidderSoFar());
    }

    @Test
    void testUpdateWithDecline() {
        bidder.addObserver(auctioneer);
        bidder.makeBid(50);
        assertEquals(0, auctioneer.getHighestBidSoFar());
        assertNull(auctioneer.getHighestBidderSoFar());
    }

    @Test
    void testOpenBidding() {
        bidder.addObserver(auctioneer);
        bidder.makeBid(5);
        assertEquals(bidder.getPersonalBid(), auctioneer.getHighestBidSoFar());
        assertEquals(bidder, auctioneer.getHighestBidderSoFar());
        auctioneer.openBidding();
        assertEquals(0, auctioneer.getHighestBidSoFar());
        assertNull(auctioneer.getHighestBidderSoFar());
    }
}