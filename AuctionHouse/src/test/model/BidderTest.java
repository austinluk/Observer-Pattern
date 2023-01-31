package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class BidderTest {
    private Bidder bidder;

    @BeforeEach
    void setUp() {
        bidder = new Bidder("Paul Jones", 300);
    }

    @Test
    void testConstructor() {
        assertEquals("Paul Jones", bidder.getName());
        assertEquals(0, bidder.getPersonalBid());
        assertEquals(300.00, bidder.getMaxBid());
    }

    @Test
    void testMakeBid() {
        TestObserver observer = new TestObserver();
        bidder.addObserver(observer);
        bidder.makeBid(100);
        assertTrue(bidder.getPersonalBid() > 100);
        assertTrue(observer.notified);
        assertEquals(AbstractBidder.Event.BID, observer.event);
        assertEquals(bidder, observer.bidder);
    }

    @Test
    void testMakeBidMaxExceeded() {
        TestObserver observer = new TestObserver();
        bidder.addObserver(observer);
        bidder.makeBid(500);
        assertEquals(0, bidder.getPersonalBid());
        assertTrue(observer.notified);
        assertEquals(AbstractBidder.Event.DECLINE, observer.event);
        assertEquals(bidder, observer.bidder);
    }

    private static class TestObserver implements Observer {
        private boolean notified;
        private AbstractBidder.Event event;
        private AbstractBidder bidder;

        public TestObserver() {
            notified = false;
            event = null;
        }

        @Override
        public void update(Subject subject, Object object) {
            notified = true;
            this.bidder = (AbstractBidder) subject;
            this.event = (AbstractBidder.Event) object;
        }
    }
}