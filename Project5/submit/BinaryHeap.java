import java.util.ArrayList;

/**
 * BinaryHeap implements a generic max-heap using an ArrayList.
 * 
 * The heap maintains the max-heap property, where the root element
 * is always the largest according to the natural ordering of the type T.
 * 
 * @param <T> the type of elements stored in the heap, which must be Comparable
 * @author Sai Mudigonda
 * @version Apr 22, 2025
 */
public class BinaryHeap<T extends Comparable<T>> implements BinaryHeapADT<T> {

    private ArrayList<T> heap;
    private int size;

    /** Constructs an empty BinaryHeap. */
    public BinaryHeap() {
        heap = new ArrayList<>();
        size = 0;
    }

    /**
     * Inserts the specified element into the heap.
     * The insertion maintains the max-heap order property.
     * 
     * @param element the element to be inserted
     */
    @Override
    public void insert(T element) {
        if (element == null) return;
        heap.add(element);
        size++;
        bubbleUp(size - 1);
    }

    /**
     * Removes and returns the root element of the heap.
     * Returns null if the heap is empty.
     * 
     * @return the removed root element or null if empty
     */
    @Override
    public T remove() {
        if (isEmpty()) return null;

        T root = heap.get(0);
        T last = heap.remove(size - 1);
        size--;

        if (!isEmpty()) {
            heap.set(0, last);
            bubbleDown(0);
        }

        return root;
    }

    /**
     * Returns, but does not remove, the root element of the heap.
     * Returns null if the heap is empty.
     * 
     * @return the root element of the heap or null if empty
     */
    @Override
    public T peek() {
        if (isEmpty()) return null;
        return heap.get(0);
    }

    /**
     * Returns the number of elements currently in the heap.
     * 
     * @return the number of elements in the heap
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Checks whether the heap is empty.
     * 
     * @return true if the heap contains no elements; false otherwise
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Clears all elements from the heap.
     */
    @Override
    public void clear() {
        heap.clear();
        size = 0;
    }

    /**
     * Bubbles up the element at the given index to restore the heap order.
     * 
     * @param index the index of the element to bubble up
     */
    private void bubbleUp(int index) {
        int current = index;
        int parentIndex = (current - 1) / 2;
    
        while (current > 0 && heap.get(current).compareTo(heap.get(parentIndex)) > 0) {
            swap(current, parentIndex);
            current = parentIndex;
            parentIndex = (current - 1) / 2;
        }
    }

    /**
     * Bubbles down the element at the given index to restore the heap order.
     * 
     * @param index the index of the element to bubble down
     */
    private void bubbleDown(int index) {
        int current = index;
    
        while (current < size) {
            int leftChild = 2 * current + 1;
            int rightChild = 2 * current + 2;
            int largest = current;
    
            if (leftChild < size && heap.get(leftChild).compareTo(heap.get(largest)) > 0) {
                largest = leftChild;
            }
    
            if (rightChild < size && heap.get(rightChild).compareTo(heap.get(largest)) > 0) {
                largest = rightChild;
            }
    
            if (largest == current) break;
    
            swap(current, largest);
            current = largest;
        }
    }
    /**
     * Swaps the values at the two given indices.
     * 
     * @param i the first index
     * @param j the second index
     */
    private void swap(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}