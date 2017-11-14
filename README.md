# Binary search tree operations in Java

Every key in a node's left subtree must be smaller than its key, and every key in its right subtree must be larger. This implementation stores distinct integers. Inserting an existing key or deleting an absent key leaves the tree unchanged. Assign the return value of insert and delete to the root because either operation can change it.

Deletion replaces a leaf with an empty subtree and a one-child node with its child. For a node with two children, copy the smallest key from its right subtree, then delete that successor from its old position.

Validation checks each node against bounds inherited from all its ancestors. For example, a root of 8 with left child 3 and grandchild 10 on the right of 3 is invalid because 10 lies in the left subtree of 8.

Inorder traversal visits keys in sorted order. To find the kth-smallest key, keep an explicit stack and stop at the kth visit. Ranks start at one; an out-of-range rank throws IllegalArgumentException.

## Big O complexity

Let n be the node count and h the tree height. A balanced tree has logarithmic height. This implementation does not rebalance, so sorted insertions can produce a chain of height n.

| Operation | Worst-case time | Auxiliary space |
| --- | --- | --- |
| Lookup | O(h) | O(1) |
| Insert or delete | O(h) | O(h) recursion stack |
| Validate | O(n) | O(h) recursion stack |
| Inorder traversal | O(n) | O(h), plus O(n) output |
| Kth-smallest, valid rank k | O(min(n, h + k)) | O(h) |

## Run

```sh
javac BinarySearchTree.java
java BinarySearchTree
```

Expected output

```text
true
6
[1, 3, 4, 6, 7, 10, 13, 14]
true
```
