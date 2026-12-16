package impl;

import exceptions.CollectionEmptyException;
import exceptions.CollectionFullException;
import exceptions.NullArgumentException;

import interfaces.IPendingRequestCollection;

/**
 * Class representing a collection of pending requests using a BST.
 */
public class BSTPendingRequestCollection implements IPendingRequestCollection {

    private BSTNode root;
    private int numberOfRequests;

    private static final int DEFAULT_SIZE = 10;

    public BSTPendingRequestCollection() {
        root = null;
        numberOfRequests = 0;
    }

    @Override
    public void addRequest(PendingRequest request) throws CollectionFullException, NullArgumentException {
        if (numberOfRequests == DEFAULT_SIZE) {
            throw new CollectionFullException();
        }
        else if (request == null) {
            throw new NullArgumentException();
        }
        BSTNode node = new BSTNode(request);

        if (root == null) {
            root = node;
        }
        else {
            appendRequest(node, root);
        }
        numberOfRequests++;
    }

    // Helper method that iterates through the tree by comparing the urgency of requests.
    private void appendRequest(BSTNode newNode, BSTNode parent) {
        BSTNode nextNode = getNextNode(newNode, parent);
        BSTNode currentParent = parent;

        // Traverses through the tree until a spot to insert the new node is found.
        while (nextNode != null) {
            currentParent = nextNode;
            nextNode = getNextNode(newNode, currentParent);
        }
        if (newNode.getElement().urgency() < currentParent.getElement().urgency()) {
            currentParent.setLeft(newNode);
        }
        else {
            currentParent.setRight(newNode);
        }
    }

    // Returns the child of a node dependent on the urgency of the request stored in the current node and the request stored in the new node.
    private BSTNode getNextNode(BSTNode newNode, BSTNode parent) {
        if (newNode.getElement().urgency() < parent.getElement().urgency()) {
            return parent.getLeft();
        }
        else {
            return parent.getRight();
        }
    }

   @Override
    public PendingRequest getNextRequest() throws CollectionEmptyException {
        if (root == null) {
            throw new CollectionEmptyException();
        }
        BSTNode priorNode = getNextRequestParent();
        BSTNode nextRequestNode = null;

        // Ensures the program runs as expected when the root node is the leftmost node.
        if (priorNode == null) {
            nextRequestNode = root;
            root = root.getRight();
        }

        // Covers cases where the root is not the leftmost node.
        else {
            nextRequestNode = priorNode.getLeft();

            // Prevents the program from losing the right subtree of the leftmost node.
            priorNode.setLeft(nextRequestNode.getRight());
        }

        numberOfRequests--;
        return nextRequestNode.getElement();
    }

    @Override
    public PendingRequest peekAtNextRequest() throws CollectionEmptyException {
        if (root == null) {
            throw new CollectionEmptyException();
        }
        BSTNode priorNode = getNextRequestParent();
        BSTNode nextRequestNode = null;
        if (priorNode == null) {
            nextRequestNode = root;
        }
        else {
           nextRequestNode = priorNode.getLeft();
        }
        return nextRequestNode.getElement();

    }

    // Returns the parent node of the leftmost node in the tree.
    private BSTNode getNextRequestParent() {
        BSTNode nextNode = root;
        BSTNode priorNode = null;
        while (nextNode.getLeft() != null) {
            priorNode = nextNode;
            nextNode = nextNode.getLeft();
        }
        return priorNode;
    }

    @Override
    public int getNumberOfRequestsPending() {
        return numberOfRequests;
    }

    @Override
    public void clearRequests() {
        root = null;
        numberOfRequests = 0;
    }

}
