package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import exceptions.CollectionEmptyException;
import exceptions.CollectionFullException;
import exceptions.NullArgumentException;

import impl.PendingRequest;
import interfaces.IPendingRequestCollection;

/**
 * Sample tests of PendingRequestCollection implementation.
   Examples of bioanalysis techniques were taken from https://en.wikipedia.org/wiki/Bioanalysis.
 */

public abstract class PendingRequestCollectionTest {

    protected abstract IPendingRequestCollection makeCollection();

    protected IPendingRequestCollection collection;

    /**
    * Set up collection before each test.
    */
    @BeforeEach
    public void setupCollection() {
        collection = makeCollection();
    }

    /**
    * Tests empty collection.
    */
    @Test
    public void emptyCollection() {
        assertAll("empty",
            () -> assertEquals(0, collection.getNumberOfRequestsPending()),
            () -> assertThrows(CollectionEmptyException.class, () -> {
                collection.peekAtNextRequest(); })
        );
    }

    /**
    * Tests adding one valid request.
    */
    @Test
    public void addOneValidRequest() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request = new PendingRequest("LC-MS: 005", 2);
        collection.addRequest(request);
        assertAll("add one request",
            () -> assertEquals(1, collection.getNumberOfRequestsPending()),
            () -> assertEquals(request, collection.peekAtNextRequest())
        );
    }

    /**
    * Tests adding one valid request and removing it.
    */
    @Test
    public void addAndRemoveOneValidRequest() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request = new PendingRequest("LC-MS: 005", 5);
        collection.addRequest(request);
        PendingRequest result = collection.getNextRequest();
        assertAll("add and remove one request",
            () -> assertEquals(0, collection.getNumberOfRequestsPending()),
            () -> assertEquals(request, result)
        );
    }

    /**
    * Tests request retrieval.
    */
   @Test
    public void addThreeRequestsAndRemoveOne() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request1 = new PendingRequest("GC-MS: 002", 3);
        PendingRequest request2 = new PendingRequest("CE-MS: 004", 1);
        PendingRequest request3 = new PendingRequest("LC-MS: 007", 4);
        collection.addRequest(request1);
        collection.addRequest(request2);
        collection.addRequest(request3);
        PendingRequest mostUrgentRequest = collection.getNextRequest();
        assertAll("add 3 requests and remove one",
            () -> assertEquals(2, collection.getNumberOfRequestsPending()),
            () -> assertEquals(mostUrgentRequest, request2),
            () -> assertEquals(request1, collection.peekAtNextRequest())
        );
    }

    /**
    * Tests capacity of collection.
    */
    @Test
    public void addTooMany() throws CollectionFullException, NullArgumentException {
        Random randGen = new Random();
        for (int i = 0; i < 10; i++) {
            int urgencyVal = randGen.nextInt(5) + 1;
            collection.addRequest(new PendingRequest("analysis" + i, urgencyVal));
        }
        assertThrows(CollectionFullException.class, () -> {
            collection.addRequest(new PendingRequest("extra analysis", 1));
        });
    }

    /**
    * Tests removing from empty collection.
    */
    @Test
    public void removeFromEmpty() throws CollectionEmptyException {
        assertThrows(CollectionEmptyException.class, () -> {
            collection.getNextRequest();
        });
    }

    /**
    * Tests clearing requests.
    */
    @Test
    public void clearCollection() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request1 = new PendingRequest("GC-MS: 002", 3);
        PendingRequest request2 = new PendingRequest("CE-MS: 004", 1);
        PendingRequest request3 = new PendingRequest("LC-MS: 001", 1);
        collection.addRequest(request1);
        collection.addRequest(request2);
        collection.addRequest(request3);
        collection.clearRequests();
        assertEquals(0, collection.getNumberOfRequestsPending());
    }


    /* ... and more tests of your own below here to test the collection ... */

    /**
     * Tests values at construction are correct.
     */
    @Test
    public void newCollection() throws CollectionFullException, CollectionEmptyException {
        assertAll("checks fields",
            () -> assertEquals(0, collection.getNumberOfRequestsPending()),
            () -> assertThrows(CollectionEmptyException.class, () -> collection.getNextRequest()),
            () -> assertThrows(CollectionEmptyException.class, () -> collection.peekAtNextRequest())
        );
    }

    /**
     * Tests retrieving requests on an empty collection.
     */
    @Test
    public void emptyRetrieval() throws CollectionEmptyException {
        assertThrows(CollectionEmptyException.class, () -> collection.getNextRequest());
    }

    /**
     * Tests adding one invalid request.
     */
    @Test
    public void addOneInvalidRequest() throws NullArgumentException {
        assertThrows(NullArgumentException.class, () -> collection.addRequest(null));
    }

    /**
     * Tests operations for a queue of one element.
     */
    @Test
    public void oneElementQueue() throws CollectionFullException, NullArgumentException, CollectionEmptyException {
        PendingRequest request = new PendingRequest("DF002", 4);
        collection.addRequest(request);
        assertAll("one request",
            () -> assertEquals(1, collection.getNumberOfRequestsPending()),
            () -> assertEquals(request, collection.peekAtNextRequest()),
            () -> assertEquals(request, collection.getNextRequest())
        );
    }

    /**
     * Tests all requests are added.
     */
    @Test
    public void addThreeValidRequests() throws CollectionFullException, NullArgumentException {
        PendingRequest request1 = new PendingRequest("Broken leg", 3);
        PendingRequest request2 = new PendingRequest("Sore back", 1);
        PendingRequest request3 = new PendingRequest("high fever", 2);
        collection.addRequest(request1);
        collection.addRequest(request2);
        collection.addRequest(request3);
        assertEquals(3, collection.getNumberOfRequestsPending());
    }

    /**
     * Tests handling null requests.
     */
    @Test
    public void addInvalidRequests() throws CollectionFullException, NullArgumentException {
        PendingRequest request = null;
        assertThrows(NullArgumentException.class, () -> collection.addRequest(request));
    }

    /**
     * Tests handling of null requests and valid requests.
     */
    @Test
    public void addInvalidAndValidRequests() throws CollectionFullException, NullArgumentException, CollectionEmptyException {
         PendingRequest request1 = null;
         PendingRequest request2 = new PendingRequest("Q012", 4);

        assertThrows(NullArgumentException.class, () -> collection.addRequest(request1));
        collection.addRequest(request2);
        assertEquals(request2, collection.getNextRequest());
    }

    /**
     * Tests removing from an empty collection.
     */
    @Test
    public void addOneRemoveTwo() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request = new PendingRequest("ZX-CV: 008", 5);
        collection.addRequest(request);
        assertAll("add one request and retrieve two",
            () -> assertEquals(request, collection.getNextRequest()),
            () -> assertEquals(0, collection.getNumberOfRequestsPending()),
            () -> assertThrows(CollectionEmptyException.class, () -> collection.getNextRequest())
        );
    }

    /**
     * Tests correct retrieval order.
     */
    @Test
    public void addThreeRetrieveThree() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request1 = new PendingRequest("AB-CD", 5);
        PendingRequest request2 = new PendingRequest("MN-OP", 3);
        PendingRequest request3 = new PendingRequest("QX-YZ", 1);
        collection.addRequest(request1);
        collection.addRequest(request2);
        collection.addRequest(request3);
        assertAll("check order",
            () -> assertEquals(request3, collection.getNextRequest()),
            () -> assertEquals(request2, collection.getNextRequest()),
            () -> assertEquals(request1, collection.getNextRequest())
        );
    }

    /**
     * Tests all requests are retrieved in the correct order.
     */
    @Test
    public void correctRetrievalOrder() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request1 = new PendingRequest("GC-MS: 002", 3);
        PendingRequest request2 = new PendingRequest("CE-MS: 004", 1);
        PendingRequest request3 = new PendingRequest("LC-MS: 001", 1);
        PendingRequest request4 = new PendingRequest("SE-QW: 007", 3);
        PendingRequest request5 = new PendingRequest("ZX-CV: 008", 5);
        PendingRequest request6 = new PendingRequest("WR-WE: 013", 4);
        collection.addRequest(request1);
        collection.addRequest(request2);
        collection.addRequest(request3);
        collection.addRequest(request4);
        collection.addRequest(request5);
        collection.addRequest(request6);
        assertAll("check order",
            () -> assertEquals(request2, collection.getNextRequest()),
            () -> assertEquals(request3, collection.getNextRequest()),
            () -> assertEquals(request1, collection.getNextRequest()),
            () -> assertEquals(request4, collection.getNextRequest()),
            () -> assertEquals(request6, collection.getNextRequest()),
            () -> assertEquals(request5, collection.getNextRequest())
        );
    }

    /**
     * Tests the program can peek at the same request multiple times.
     */
    @Test
    public void multiplePeek() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request = new PendingRequest("JM-BOND: 007", 2);
        collection.addRequest(request);
        assertAll("three peeks",
            () -> assertEquals(request, collection.peekAtNextRequest()),
            () -> assertEquals(request, collection.peekAtNextRequest()),
            () -> assertEquals(request, collection.peekAtNextRequest())
        );
    }

    /**
     * Tests the getNumberOfRequests method is up to date for each request.
     */
    @Test
    public void numberOfRequests() throws CollectionFullException, NullArgumentException, CollectionEmptyException {
        Random randGen = new Random();
        for (int i = 0; i < 10; i++) {
            assertEquals(i, collection.getNumberOfRequestsPending());
            int urgencyVal = randGen.nextInt(5) + 1;
            collection.addRequest(new PendingRequest("analysis" + i, urgencyVal));

        }
    }

    /**
     * Tests clearing requests resets everything.
     */
    @Test
    public void clearCollectionFurther() throws CollectionFullException, NullArgumentException, CollectionEmptyException {
        PendingRequest request1 = new PendingRequest("GC-MS: 002", 3);
        PendingRequest request2 = new PendingRequest("CE-MS: 004", 1);
        PendingRequest request3 = new PendingRequest("LC-MS: 001", 1);
        PendingRequest request4 = new PendingRequest("SE-QW: 007", 3);
        PendingRequest request5 = new PendingRequest("ZX-CV: 008", 5);
        PendingRequest request6 = new PendingRequest("WR-WE: 013", 4);
        collection.addRequest(request1);
        collection.addRequest(request2);
        collection.addRequest(request3);
        collection.addRequest(request4);
        collection.addRequest(request5);
        collection.addRequest(request6);
        collection.clearRequests();
        assertAll("check fields",
            () -> assertEquals(0, collection.getNumberOfRequestsPending()),
            () -> assertThrows(CollectionEmptyException.class, () -> collection.peekAtNextRequest()),
            () -> assertThrows(CollectionEmptyException.class, () -> collection.getNextRequest()),
            () -> assertThrows(NullArgumentException .class, () -> collection.addRequest(null))
        );
    }

    /**
     * Tests the program handles requests with urgency input in ascending order.
     */
    @Test
    public void ascendingOrderRequests() throws CollectionFullException, NullArgumentException, CollectionEmptyException {
        PendingRequest request1 = new PendingRequest("A001", 1);
        PendingRequest request2 = new PendingRequest("A002", 2);
        PendingRequest request3 = new PendingRequest("A003", 3);
        PendingRequest request4 = new PendingRequest("A004", 4);
        PendingRequest request5 = new PendingRequest("A005", 5);
        collection.addRequest(request1);
        collection.addRequest(request2);
        collection.addRequest(request3);
        collection.addRequest(request4);
        collection.addRequest(request5);
        assertAll("check retrieval order",
            () -> assertEquals(request1, collection.getNextRequest()),
            () -> assertEquals(request2, collection.getNextRequest()),
            () -> assertEquals(request3, collection.getNextRequest()),
            () -> assertEquals(request4, collection.getNextRequest()),
            () -> assertEquals(request5, collection.getNextRequest())
        );
    }

    /**
     * Tests the program handles requests with urgency input in descending order.
     */
    @Test
    public void descendingOrderRequests() throws CollectionFullException, NullArgumentException, CollectionEmptyException {
        PendingRequest request1 = new PendingRequest("D001", 5);
        PendingRequest request2 = new PendingRequest("D002", 4);
        PendingRequest request3 = new PendingRequest("D003", 3);
        PendingRequest request4 = new PendingRequest("D004", 2);
        PendingRequest request5 = new PendingRequest("D005", 1);
        collection.addRequest(request1);
        collection.addRequest(request2);
        collection.addRequest(request3);
        collection.addRequest(request4);
        collection.addRequest(request5);
        assertAll("check retrieval order",
            () -> assertEquals(request5, collection.getNextRequest()),
            () -> assertEquals(request4, collection.getNextRequest()),
            () -> assertEquals(request3, collection.getNextRequest()),
            () -> assertEquals(request2, collection.getNextRequest()),
            () -> assertEquals(request1, collection.getNextRequest())
        );
    }
}
