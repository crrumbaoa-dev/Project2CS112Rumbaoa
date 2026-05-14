package cs112.project2.CountryGDP;

import java.util.Iterator;

public class MyLinkedListIterator<E> implements Iterator<E> {

	private MyLinkedList<E> list;
	private Node<E> current;
	private Node<E> previous;
	private Node<E> beforePrevious;

	public MyLinkedListIterator(MyLinkedList<E> list) {
		this.list = list;
		this.current = list.head;
		this.previous = null;
		this.beforePrevious = null;
	}

	public boolean hasNext() {
		return current != null;
	}

	public E next() {
		beforePrevious = previous;
		previous = current;
		current = current.getNext();
		return previous.getData();
	}

	public void remove() {
		if(previous == list.head) {
			list.head = list.head.getNext();
		} else {
			beforePrevious.setNext(current);
			if(current == null) {
				list.last = beforePrevious;
			}
		}
		list.size--;
	}
}