// Implements a BST with BinaryNode nodes

public class MyBST<E extends Comparable<E>> {

	private BinaryNode<E> root; // holds the root of this BST

	// Constructor: creates an empty BST.
	public MyBST() {
		root = null;
	}

	public BinaryNode<E> getRoot() {
		return root;
	}

	public int getHeight() {
		if (root == null) {
			return -1;
		}
		return root.getHeight();
	}

	// Returns true if this BST contains value; otherwise returns false.
	public boolean contains(E value) {
		BinaryNode<E> currentNode = root;
		while (currentNode != null) {
			if (value.compareTo(currentNode.getValue()) == 0) {
				return true;
			} else if (value.compareTo((E) currentNode.getValue()) > 0) {
				currentNode = currentNode.getRight();
			} else {
				currentNode = currentNode.getLeft();
			}
		}
		return false;
	}

	// Adds value to this BST, unless this tree already holds value.
	// Returns true if value has been added; otherwise returns false.
	public boolean add(E value) {
		if (root == null) {
			root = new BinaryNode<>(value);
			return true;
		}
		BinaryNode<E> currentNode = root;
		while (true) {
			int comparison = value.compareTo(currentNode.getValue());
			if (comparison == 0) {
				return false;
			}
			if (comparison < 0) {
				if (!currentNode.hasLeft()) {
					currentNode.setLeft(new BinaryNode<>(value));
					return true;
				}
				currentNode = currentNode.getLeft();
			} else {
				if (!currentNode.hasRight()) {
					currentNode.setRight(new BinaryNode<>(value));
					return true;
				}
				currentNode = currentNode.getRight();
			}
		}
	}

	// Removes value from this BST. Returns true if value has been
	// found and removed; otherwise returns false.
	// If removing a node with two children: replace it with the
	// largest node in the left subtree.
	public boolean remove(E value) {
		BinaryNode<E> currentNode = root;
		while (currentNode != null) {
			int comparison = value.compareTo(currentNode.getValue());
			if (comparison == 0) {
				break;
			}
			if (comparison < 0) {
				currentNode = currentNode.getLeft();
			} else {
				currentNode = currentNode.getRight();
			}
		}
		if (currentNode == null) {
			return false;
		}
		if (currentNode.hasLeft() && currentNode.hasRight()) {
			BinaryNode<E> predecessor = currentNode.getLeft();
			while (predecessor.hasRight()) {
				predecessor = predecessor.getRight();
			}
			currentNode.setValue(predecessor.getValue());
			currentNode = predecessor;
		}
		BinaryNode<E> child;
		if (currentNode.hasLeft()) {
			child = currentNode.getLeft();
		} else {
			child = currentNode.getRight();
		}
		BinaryNode<E> parent = currentNode.getParent();
		if (parent == null) {
			root = child;

			if (root != null) {
				root.setParent(null);
			}
		} else if (parent.getLeft() == currentNode) {
			parent.setLeft(child);
		} else {
			parent.setRight(child);
		}
		currentNode.setParent(null);
		currentNode.setLeft(null);
		currentNode.setRight(null);
		return true;
	}

	// Returns the minimum in the tree
	public E min() {
		if (root == null) {
			return null;
		}
		BinaryNode<E> currentNode = root;
		while (currentNode.hasLeft()) {
			currentNode = currentNode.getLeft();
		}
		return currentNode.getValue();
	}

	// Returns the maximum in the tree.
	public E max() {
		if (root == null) {
			return null;
		}
		BinaryNode<E> currentNode = root;
		while (currentNode.hasRight()) {
			currentNode = currentNode.getRight();
		}
		return currentNode.getValue();
	}

	// Returns a bracket-surrounded, comma separated list of the contents of the
	// nodes, in order
	// e.g. [Apple, Cranberry, Durian, Mango]
	public String toString() {
		StringBuilder result = new StringBuilder("[");
		toStringHelper(root, result);
		return result.append("]").toString();
	}

	private void toStringHelper(BinaryNode<E> node, StringBuilder result) {
		if (node == null) {
			return;
		}
		toStringHelper(node.getLeft(), result);
		if (result.length() > 1) {
			result.append(", ");
		}
		result.append(node.getValue());
		toStringHelper(node.getRight(), result);
	}
}
