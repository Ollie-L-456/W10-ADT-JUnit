# W10-ADT-JUnit
Java priority collection ADT for pending requests, implemented two ways (circular array and binary search tree) with a shared interface and a JUnit test suite. CS2001 Week 10 practical.
 Pending Request Collection – ADT with JUnit (CS2001 W10)

A Java implementation of an abstract data type (ADT) for storing **pending analysis requests**
and retrieving them in order of urgency. The same interface is implemented two ways, an
**array-based circular queue** and a **binary search tree (BST)**, and both are checked
by one shared JUnit 5 test suite.

Built for the CS2001 Week 10 practical.

## How it works
Each `PendingRequest` (a Java `record`) has a description and an **urgency from 1 to 5**,
where **1 is the most urgent**. Urgency outside that range is rejected.

The collection holds up to **10 requests** and supports:

| Method | What it does |
|---|---|
| `addRequest(request)` | Adds a request (throws if full or `null`) |
| `getNextRequest()` | Removes and returns the most urgent request |
| `peekAtNextRequest()` | Returns the most urgent request without removing it |
| `getNumberOfRequestsPending()` | Number of requests stored |
| `clearRequests()` | Empties the collection |

If two requests have the same urgency, the one added first is returned first.

## Implementations

### `ArrayPendingRequestCollection`: circular array
- Requests are stored in a fixed-size array that wraps around, using a `front` index.
- Adding is O(1); finding the most urgent request is a linear scan, O(n).
- After removal, the elements in front are shifted along so that insertion order is kept for ties.

### `BSTPendingRequestCollection`: binary search tree
- Requests are ordered by urgency; equal urgencies go to the right subtree.
- The most urgent request is the **leftmost node**, so add and remove are O(h),
  where h is the tree's height (O(log n) when balanced, O(n) in the worst case).
- Removal handles the edge cases where the root is the leftmost node and where the
  leftmost node has a right subtree that must be kept.

## Project Structure

code/
├── src/
│ ├── interfaces/ IPendingRequestCollection.java
│ ├── impl/ PendingRequest, ArrayPendingRequestCollection,
│ │ BSTPendingRequestCollection, BSTNode
│ ├── exceptions/ CollectionFullException, CollectionEmptyException,
│ │ NullArgumentException
│ └── tests/ JUnit tests
└── lib/ junit-platform-console-standalone jar


## Testing
There are **29 JUnit tests**:
- Using Test-Driven Development implemented through JUnit
- `PendingRequestCollectionTest` (22 tests): shared behaviour such as adding, removing, peeking,
  retrieval order, invalid input, full/empty collections and clearing
- `ArrayPendingRequestCollectionTest` (2 tests): capacity and wrap-around (circular) behaviour
- `BSTPendingRequestCollectionTest` (5 tests): tree edge cases, e.g. the root being the
  leftmost/rightmost node and keeping right subtrees intact on removal

## How to Run
From the `code` folder:
```bash
# Compile
javac -d bin -cp lib/junit-platform-console-standalone-6.1.3.jar src/*/*.java

# Run all tests
java -jar lib/junit-platform-console-standalone-6.1.3.jar execute -cp bin --scan-class-path
```

## What I Learned
- Separating an ADT's **interface** from its **implementations**
- Implementing a priority-ordered collection with a circular array and with a BST
- Comparing time complexity of the two approaches
- Writing JUnit tests, including tests for exceptions and edge cases
- Using custom checked exceptions and Java records
