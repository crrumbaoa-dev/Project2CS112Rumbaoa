package cs112.project2.CountryGDP;

import java.util.Comparator;

public class MyLinkedList<E> {

	Node<E> head;
	Node<E> last;
	int size;

	public MyLinkedList() {
		this.head = null;
		this.last = null;
		this.size = 0;
	}

	public void add(E data) {
		Node<E> n = new Node<>(data);
		if(size == 0) {
			this.head = n;
			this.last = n;
		} else {
			this.last.setNext(n);
			this.last = n;
		}
		this.size++;
	}

	public E get(int index) {
		if(index < 0 || index >= size) {
			throw new IndexOutOfBoundsException();
		}
		Node<E> mover = head;
		for(int i = 0; i < index; i++) {
			mover = mover.getNext();
		}
		return mover.getData();
	}

	public boolean contains(E findMe) {
		Node<E> mover = head;
		while(mover != null) {
			if(mover.getData().equals(findMe)) {
				return true;
			}
			mover = mover.getNext();
		}
		return false;
	}

	public int getSize() {
		return size;
	}

	public void insert(E data, int index) {
		if(index < 0 || index >= size) {
			throw new IndexOutOfBoundsException();
		}
		Node<E> newNode = new Node<>(data);
		if(index == 0) {
			newNode.setNext(head);
			head = newNode;
		} else {
			Node<E> mover = head;
			for(int i = 0; i < index - 1; i++) {
				mover = mover.getNext();
			}
			newNode.setNext(mover.getNext());
			mover.setNext(newNode);
		}
		size++;
	}

	public void remove(int index) {
		if(index < 0 || index >= size) {
			throw new IndexOutOfBoundsException();
		}
		if(index == 0) {
			head = head.getNext();
		} else {
			Node<E> mover = head;
			for(int i = 0; i < index - 1; i++) {
				mover = mover.getNext();
			}
			if(mover.getNext() == last) {
				last = mover;
			}
			mover.setNext(mover.getNext().getNext());
		}
		size--;
	}

	public MyLinkedListIterator<E> iterator() {
		return new MyLinkedListIterator<>(this);
	}

	public void printList() {
		Node<E> mover = head;
		if(mover == null) {
			System.out.println("The list is empty.");
			return;
		}
		while(mover != null) {
			System.out.print(mover.getData() + " - ");
			mover = mover.getNext();
		}
		System.out.println();
	}

	public String toString() {
		String result = "[";
		Node<E> mover = head;
		while(mover != null) {
			result += mover.getData();
			if(mover.getNext() != null) {
				result += ", ";
			}
			mover = mover.getNext();
		}
		return result + "]";
	}

	public void mergeSort(Comparator<E> comparator) {
		Object[] array = new Object[size];
		Node<E> mover = head;
		for(int i = 0; i < size; i++) {
			array[i] = mover.getData();
			mover = mover.getNext();
		}
		mergeSortHelper(array, comparator);
		mover = head;
		for(int i = 0; i < size; i++) {
			mover.setData((E) array[i]);
			mover = mover.getNext();
		}
		mover = head;
		while(mover != null && mover.getNext() != null) {
			mover = mover.getNext();
		}
		last = mover;
	}

	private void mergeSortHelper(Object[] array, Comparator<E> comparator) {
		int length = array.length;
		if(length <= 1) return;
		int middle = length / 2;
		Object[] leftArray = new Object[middle];
		Object[] rightArray = new Object[length - middle];
		int i = 0;
		int j = 0;
		for(i = 0; i < length; i++) {
			if(i < middle) {
				leftArray[i] = array[i];
			} else {
				rightArray[j] = array[i];
				j++;
			}
		}
		mergeSortHelper(leftArray, comparator);
		mergeSortHelper(rightArray, comparator);
		merge(leftArray, rightArray, array, comparator);
	}

	private void merge(Object[] leftArray, Object[] rightArray, Object[] array, Comparator<E> comparator) {
		int leftSize = array.length / 2;
		int rightSize = array.length - leftSize;
		int i = 0, l = 0, r = 0;
		while(l < leftSize && r < rightSize) {
			if(comparator.compare((E) leftArray[l], (E) rightArray[r]) <= 0) {
				array[i] = leftArray[l];
				i++;
				l++;
			} else {
				array[i] = rightArray[r];
				i++;
				r++;
			}
		}
		while(l < leftSize) {
			array[i] = leftArray[l];
			i++;
			l++;
		}
		while(r < rightSize) {
			array[i] = rightArray[r];
			i++;
			r++;
		}
	}
}