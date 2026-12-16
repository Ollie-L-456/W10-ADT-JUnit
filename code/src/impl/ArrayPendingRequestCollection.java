package impl;

import exceptions.CollectionEmptyException;
import exceptions.CollectionFullException;
import exceptions.NullArgumentException;

import interfaces.IPendingRequestCollection;

/**
 * Class representing a collection of pending requests using an array.
 */
public class ArrayPendingRequestCollection implements IPendingRequestCollection {
    private PendingRequest[] queue;
    private int numberOfRequests;
    private int front;

    private static final int DEFAULT_SIZE = 10;

    public ArrayPendingRequestCollection() {
        queue = new PendingRequest[DEFAULT_SIZE];
        front = 0;
        numberOfRequests = 0;
    }

    @Override
    public void addRequest(PendingRequest request) throws CollectionFullException, NullArgumentException {
        if (numberOfRequests == queue.length) {
            throw new CollectionFullException();
        }
        else if (request == null) {
            throw new NullArgumentException();
        }

        queue[(front + numberOfRequests) % queue.length] = request;
        numberOfRequests++;
    }

    @Override
    public PendingRequest getNextRequest() throws CollectionEmptyException {

        // Calls the "peekAtNextRequest" method to avoid repetitve code.
        PendingRequest nextRequest = peekAtNextRequest();
        shiftQueue(getNextRequestIndex());
        numberOfRequests--;
        return nextRequest;
    }

    // Shifts the queue up 1 from the front to the index that has just been removed to maintain order of the queue given a space requirement.
    private void shiftQueue(int index) {

        // Iterates backwards through the array moving each element between the front index and the provided index up 1 index.
        while (index != front) {
            int prior = ((index - 1) + queue.length) % queue.length;
            queue[index] = queue[prior];
            index = prior;
        }
        queue[front] = null;
        front = (front + 1) % queue.length;
    }

    @Override
    public PendingRequest peekAtNextRequest() throws CollectionEmptyException {
        if (numberOfRequests == 0) {
            throw new CollectionEmptyException();
        }
        return queue[getNextRequestIndex()];
    }

    // Returns the index of the next request.
    private int getNextRequestIndex() throws CollectionEmptyException {
        if (numberOfRequests == 0) {
            throw new CollectionEmptyException();
        }

        int indexOfNextRequest = front;
        int i = 0;
        int j = front;

        // Uses "i" as a counter since only the indices from front to ((front + numberOfRequests -1) % queue.length) must be checked.
        while (i < numberOfRequests - 1) {
            j = (j + 1) % queue.length;
            if (queue[j].urgency() < queue[indexOfNextRequest].urgency()) {
                indexOfNextRequest = j;
            }
            i++;
        }
        return indexOfNextRequest;
    }

    @Override
    public int getNumberOfRequestsPending() {
        return numberOfRequests;
    }

    @Override
    public void clearRequests() {
        queue = new PendingRequest[DEFAULT_SIZE];
        front = 0;
        numberOfRequests = 0;
    }

}

