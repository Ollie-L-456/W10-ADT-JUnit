package impl;

/**
 * Class representing a BST node.
 */
public class BSTNode {

    private PendingRequest element;
    private BSTNode left;
    private BSTNode right;

    public BSTNode(PendingRequest element) {
        this(element, null, null);
    }

    public BSTNode(PendingRequest element, BSTNode left, BSTNode right) {
        this.element = element;
        this.left = left;
        this.right = right;
    }

    /**
     * Get the element in the node.
     * @return the element in the node.
     */
    public PendingRequest getElement() {
        return element;
    }

    /**
     * Set the element in the node.
     * @param element is the pending request for the node.
     */
    public void setElement(PendingRequest element) {
        this.element = element;
    }

    /**
     * Get the left child of the node.
     * @return the left child of the node.
     */
    public BSTNode getLeft() {
        return left;
    }

    /**
     * Set the left child in the node.
     * @param left is the left child for the node.
     */
    public void setLeft(BSTNode left) {
        this.left = left;
    }

    /**
     * Get the right child of the node.
     * @return the right child of the node.
     */
    public BSTNode getRight() {
        return right;
    }

    /**
     * Set the right child in the node.
     * @param right is the right child for the node.
     */
    public void setRight(BSTNode right) {
        this.right = right;
    }
}
