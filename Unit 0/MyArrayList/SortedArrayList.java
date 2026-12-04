import java.util.Arrays;

public class SortedArrayList<E extends Comparable<E>> extends MyArrayList<E> {

	@Override
	public boolean contains(E obj) {
		return Arrays.binarySearch(internalArray, 0, objectCount, obj) >= 0;
	}

	// May not contain more than one of the same object
	@Override
	public boolean add(E obj) {
		int index = Arrays.binarySearch(internalArray, 0, objectCount, obj);
		if (index >= 0) {
			return false;
		}
		super.add(-index - 1, obj);
		return true;
	}

	@Override
	public boolean remove(E obj) {
		int index = Arrays.binarySearch(internalArray, 0, objectCount, obj);
		if (index >= 0) {
			super.remove(index);
			return true;
		}
		return false;
	}

	@Override
	public String toString() {
		return super.toString();
	}

	public E min() {
		return this.get(0);
	}

	public E max() {
		return this.get(objectCount - 1);
	}
}
