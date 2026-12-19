import java.util.*;

public class Chapter32Verify {
    public static void main(String[] args) {
        System.out.println("=== Queue empty behavior ===");
        Queue<String> q = new ArrayDeque<>();
        System.out.println("poll empty: " + q.poll() + ", peek empty: " + q.peek());
        try {
            q.remove();
        } catch (NoSuchElementException ex) {
            System.out.println("remove empty threw: " + ex.getClass().getSimpleName());
        }
        try {
            q.offer(null);
        } catch (NullPointerException ex) {
            System.out.println("ArrayDeque offer(null) threw: " + ex.getClass().getSimpleName());
        }

        System.out.println("=== PriorityQueue min-heap vs toString vs poll order ===");
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int x : new int[]{30, 10, 50, 20, 40}) minHeap.offer(x);
        System.out.println("toString (heap array, NOT sorted): " + minHeap);
        List<Integer> polled = new ArrayList<>();
        while (!minHeap.isEmpty()) polled.add(minHeap.poll());
        System.out.println("polled (sorted asc): " + polled);

        System.out.println("=== PriorityQueue max-heap ===");
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.addAll(List.of(30, 10, 50, 20, 40));
        System.out.println("maxHeap peek = " + maxHeap.peek() + ", poll = " + maxHeap.poll());
    }
}
