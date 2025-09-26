import java.util.ListIterator;
import java.util.NoSuchElementException;

public class TwoWayLinkedList<E> implements MyList<E> {
    private Node<E> head, tail;
    private int size = 0;

    public TwoWayLinkedList() {}

    @Override
    public void add(int index, E e) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        if (index == size) {
            Node<E> newNode = new Node<>(e);
            if (tail == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.previous = tail;
                tail = newNode;
            }
        } else {
            Node<E> current = getNodeAt(index);
            Node<E> newNode = new Node<>(e);
            newNode.next = current;
            newNode.previous = current.previous;
            if (current.previous == null) head = newNode;
            else current.previous.next = newNode;
            current.previous = newNode;
        }
        size++;
    }

    @Override
    public void add(E e) { add(size, e); }

    @Override
    public void clear() { head = tail = null; size = 0; }

    @Override
    public boolean contains(Object e) { return indexOf(e) >= 0; }

    @Override
    public E get(int index) { return getNodeAt(index).element; }

    @Override
    public int indexOf(Object e) {
        int i = 0;
        for (Node<E> x = head; x != null; x = x.next, i++)
            if (e.equals(x.element)) return i;
        return -1;
    }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public int lastIndexOf(E e) {
        int i = size - 1;
        for (Node<E> x = tail; x != null; x = x.previous, i--)
            if (e.equals(x.element)) return i;
        return -1;
    }

    @Override
    public boolean remove(Object e) {
        for (Node<E> x = head; x != null; x = x.next) {
            if (e.equals(x.element)) { unlink(x); return true; }
        }
        return false;
    }

    @Override
    public E remove(int index) {
        Node<E> n = getNodeAt(index);
        E val = n.element;
        unlink(n);
        return val;
    }

    @Override
    public Object set(int index, E e) {
        Node<E> n = getNodeAt(index);
        E old = n.element;
        n.element = e;
        return old;
    }

    @Override
    public int size() { return size; }

    private Node<E> getNodeAt(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        Node<E> x;
        if (index < size / 2) {
            x = head;
            for (int i = 0; i < index; i++) x = x.next;
        } else {
            x = tail;
            for (int i = size - 1; i > index; i--) x = x.previous;
        }
        return x;
    }

    private void unlink(Node<E> x) {
        Node<E> next = x.next;
        Node<E> prev = x.previous;
        if (prev == null) head = next; else prev.next = next;
        if (next == null) tail = prev; else next.previous = prev;
        size--;
    }

    @Override
    public java.util.Iterator<E> iterator() {
        return new java.util.Iterator<E>() {
            Node<E> current = head;
            public boolean hasNext() { return current != null; }
            public E next() {
                E val = current.element;
                current = current.next;
                return val;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node<E> x = head; x != null; x = x.next) {
            sb.append(x.element);
            if (x.next != null) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    private static class Node<E> {
        E element;
        Node<E> next, previous;
        Node(E e) { element = e; }
    }
}