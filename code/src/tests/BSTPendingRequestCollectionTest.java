package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exceptions.CollectionEmptyException;
import exceptions.CollectionFullException;
import exceptions.NullArgumentException;

import impl.PendingRequest;
import interfaces.IPendingRequestCollection;
import impl.BSTPendingRequestCollection;

/**
 * Tests for BSTPendingRequestCollection implementation.
 */
public class BSTPendingRequestCollectionTest extends PendingRequestCollectionTest {

    @Override
    public IPendingRequestCollection makeCollection() {
        return new BSTPendingRequestCollection();
    }

    /* ... TO DO: write any tests specifically for the BST implementation ... */
    @BeforeEach
    public void setupCollection() {
        collection = makeCollection();
    }

    /**
     * Tests the right subtree of a node is not deleted upon retrieval.
     */
    @Test
    public void checkRightSubTree() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request1 = new PendingRequest("W001", 3);
        PendingRequest request2 = new PendingRequest("L002", 1);
        PendingRequest request3 = new PendingRequest("A003", 2);
        PendingRequest request4 = new PendingRequest("Q004", 2);
        collection.addRequest(request1);
        collection.addRequest(request2);
        collection.addRequest(request3);
        collection.addRequest(request4);
        assertAll("retrieve 3 requests",
            () -> assertEquals(request2, collection.getNextRequest()),
            () -> assertEquals(request3, collection.getNextRequest()),
            () -> assertEquals(request4, collection.getNextRequest())
        );
    }

    /**
     * Tests the program correctly handles cases where the leftmost node is the root.
     */
    @Test
    public void rootIsLeftMostNode() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request1 = new PendingRequest("L001", 1);
        PendingRequest request2 = new PendingRequest("L002", 2);
        collection.addRequest(request1);
        collection.addRequest(request2);
        assertAll("retrieve both requests",
            () -> assertEquals(request1, collection.getNextRequest()),
            () -> assertEquals(request2, collection.getNextRequest())
        );
    }

    /**
     * Tests the program correctly handles cases where the rightmost node is the root.
     */
    @Test
    public void rootIsRightMostNode() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request1 = new PendingRequest("R001", 5);
        PendingRequest request2 = new PendingRequest("R002", 2);
        collection.addRequest(request1);
        collection.addRequest(request2);
        assertAll("retrieve both requests",
            () -> assertEquals(request2, collection.getNextRequest()),
            () -> assertEquals(request1, collection.getNextRequest())
        );
    }

    /**
     * Tests the program correctly handles cases where the leftmost node is the root multiple times.
     */
    @Test
    public void multipleNodeRootIsLeftMostNode() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request1 = new PendingRequest("L001", 1);
        PendingRequest request2 = new PendingRequest("L002", 2);
        PendingRequest request3 = new PendingRequest("L003", 1);
        PendingRequest request4 = new PendingRequest("L004", 5);
        PendingRequest request5 = new PendingRequest("L005", 3);
        collection.addRequest(request1);
        collection.addRequest(request2);
        collection.addRequest(request3);
        collection.addRequest(request4);
        collection.addRequest(request5);
        assertAll("retrieve all requests",
            () -> assertEquals(request1, collection.getNextRequest()),
            () -> assertEquals(request3, collection.getNextRequest()),
            () -> assertEquals(request2, collection.getNextRequest()),
            () -> assertEquals(request5, collection.getNextRequest()),
            () -> assertEquals(request4, collection.getNextRequest())
        );
    }

    /**
     * Tests the program correctly handles cases where the rightmost node is the root multiple times.
     */
    @Test
    public void multipleNodeRootIsRightMostNode() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        PendingRequest request1 = new PendingRequest("R001", 5);
        PendingRequest request2 = new PendingRequest("R002", 4);
        PendingRequest request3 = new PendingRequest("R003", 4);
        PendingRequest request4 = new PendingRequest("R004", 3);
        PendingRequest request5 = new PendingRequest("R005", 3);
        collection.addRequest(request1);
        collection.addRequest(request2);
        collection.addRequest(request3);
        collection.addRequest(request4);
        collection.addRequest(request5);
        assertAll("retrieve all requests",
            () -> assertEquals(request4, collection.getNextRequest()),
            () -> assertEquals(request5, collection.getNextRequest()),
            () -> assertEquals(request2, collection.getNextRequest()),
            () -> assertEquals(request3, collection.getNextRequest()),
            () -> assertEquals(request1, collection.getNextRequest())
        );
    }

}
