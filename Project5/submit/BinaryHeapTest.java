import org.junit.*;
import static org.junit.Assert.*;

/**
 * BinaryHeapTest tests the functionality of the BinaryHeap class,
 * ensuring that all heap operations conform to the max-heap property.
 * This includes insertion, removal, peeking, clearing, and checking
 * size and emptiness. Tests are done using Integer and String types.
 * 
 * The class uses JUnit 4 and verifies that the binary heap maintains
 * expected behavior through a variety of scenarios.
 * 
 * @author  Sai Mudigonda
 * @version Apr 22, 2025
 */
public class BinaryHeapTest {
    private BinaryHeap<Integer> intHeap;
    private BinaryHeap<String> strHeap;

    /**
     * setup() method, runs before each of your test methods.
     * Use this method to recreate the objects needed for
     * testing your class.
     */
    @Before
    public void setup() {
        intHeap = new BinaryHeap<>();
        strHeap = new BinaryHeap<>();
    }

    /**
     * Tests insertion and removal in a max-heap of integers.
     * Ensures that elements come out in descending order.
     */
    @Test
    public void testInsertAndRemoveInteger() {
        intHeap.insert(10);
        intHeap.insert(40);
        intHeap.insert(20);
        intHeap.insert(5);
        intHeap.insert(70);

        assertEquals((Integer) 70, intHeap.remove());
        assertEquals((Integer) 40, intHeap.remove());
        assertEquals((Integer) 20, intHeap.remove());
        assertEquals((Integer) 10, intHeap.remove());
        assertEquals((Integer) 5, intHeap.remove());
        assertTrue(intHeap.isEmpty());
    }

    /**
     * Tests insertion and removal in a max-heap of strings.
     * Ensures that strings are removed in reverse alphabetical order.
     */
    @Test
    public void testInsertAndRemoveString() {
        strHeap.insert("E");
        strHeap.insert("A");
        strHeap.insert("K");
        strHeap.insert("B");

        assertEquals("K", strHeap.remove());
        assertEquals("E", strHeap.remove());
        assertEquals("B", strHeap.remove());
        assertEquals("A", strHeap.remove());
        assertTrue(strHeap.isEmpty());
    }

    /**
     * Tests the peek method to ensure it returns the max value
     * without modifying the heap structure.
     */
    @Test
    public void testPeek() {
        intHeap.insert(30);
        intHeap.insert(50);
        intHeap.insert(10);

        assertEquals((Integer) 50, intHeap.peek());
        assertEquals(3, intHeap.size()); // Heap should remain unchanged
    }

    /**
     * Tests isEmpty and size on a heap before and after insert/clear.
     */
    @Test
    public void testIsEmptyAndSize() {
        assertTrue(intHeap.isEmpty());
        intHeap.insert(1);
        intHeap.insert(2);
        assertEquals(2, intHeap.size());
        assertFalse(intHeap.isEmpty());

        intHeap.clear();
        assertTrue(intHeap.isEmpty());
        assertEquals(0, intHeap.size());
    }

    /**
     * Tests the remove method when called on an empty heap.
     * Should return null.
     */
    @Test
    public void testRemoveFromEmptyHeap() {
        assertNull(intHeap.remove());
    }

    /**
     * Tests the peek method when called on an empty heap.
     * Should return null.
     */
    @Test
    public void testPeekFromEmptyHeap() {
        assertNull(intHeap.peek());
    }

    /**
     * Tests that inserting a null element does not affect the heap.
     */
    @Test
    public void testInsertNull() {
        intHeap.insert(null);
        assertTrue(intHeap.isEmpty());
        assertEquals(0, intHeap.size());
    }
}