package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import exceptions.CollectionEmptyException;
import exceptions.CollectionFullException;
import exceptions.NullArgumentException;

import impl.PendingRequest;
import interfaces.IPendingRequestCollection;
import impl.ArrayPendingRequestCollection;

/**
 * Tests for ArrayPendingRequestCollection implementation.
 */
public class ArrayPendingRequestCollectionTest extends PendingRequestCollectionTest {


    @Override
    public IPendingRequestCollection makeCollection() {
        return new ArrayPendingRequestCollection();
    }

    /* ... TO DO: write any tests specifically for the array implementation ... */

    /**
    * Set up collection before each test.
    */
    @BeforeEach
    public void setupCollection() {
        collection = makeCollection();
    }

    /**
     * Tests the queue can handle the maximum number of requests.
     */
    @Test
    public void maxRequests() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        Random randGen = new Random();
        for (int i = 0; i < 10; i++) {
            int urgencyVal = randGen.nextInt(5) + 1;
            collection.addRequest(new PendingRequest("analysis" + i, urgencyVal));
        }
        assertAll("at capacity",
            () -> assertEquals(10, collection.getNumberOfRequestsPending()),
            () -> assertNotNull(collection.peekAtNextRequest()),
            () -> assertEquals(collection.peekAtNextRequest(), collection.getNextRequest())
        );
    }

    /**
     * Tests the queue is circular.
     */
    @Test
    public void isCircular() throws CollectionFullException, CollectionEmptyException, NullArgumentException {
        Random randGen = new Random();
        for (int i = 0; i < 12; i++) {
            int urgencyVal = randGen.nextInt(5) + 1;
            collection.addRequest(new PendingRequest("analysis" + i, urgencyVal));
            if (i % 3 == 0) {
                collection.getNextRequest();
            }
        }
        assertAll("Retrieve remaining requests",
            () -> {
                while (collection.getNumberOfRequestsPending() != 0) {
                    assertNotNull(collection.getNextRequest());
                }
            }
        );
    }


}
