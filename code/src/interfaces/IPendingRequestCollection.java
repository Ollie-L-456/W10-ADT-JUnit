package interfaces;

import impl.PendingRequest;

import exceptions.CollectionEmptyException;
import exceptions.CollectionFullException;
import exceptions.NullArgumentException;

/**
 * Interface for a collection of pending analysis requests.
 */
public interface IPendingRequestCollection {

    /**
     * Add a request to the collection.
     * @param request is the new pending request to be added to the collection.
     * @throws CollectionFullException if the collection is already at capacity.
     * @throws NullArgumentException if the request to be added is null.
     */
    void addRequest(PendingRequest request) throws CollectionFullException, NullArgumentException;

    /**
     * Remove a pending request with the highest urgency from the collection and return it.
     * @return a pending request with the highest urgency from the collection.
     * @throws CollectionEmptyException if the collection is empty.
     */
    PendingRequest getNextRequest() throws CollectionEmptyException;

    /**
     * Return a pending request with the highest urgency from the collection but do not remove it.
     * @return a pending request with the highest urgency from the collection.
     * @throws CollectionEmptyException if the collection is empty.
     */
    PendingRequest peekAtNextRequest() throws CollectionEmptyException;

    /**
     * Return the number of pending requests in the collection.
     * @return the number of pending requests in the collection.
     */
    int getNumberOfRequestsPending();

    /**
     * Delete all the pending requests in the collection.
     */
    void clearRequests();
}
