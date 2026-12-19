import java.util.*;

public class M5BankVerify {
    // Q6: Two Sum (unsorted, HashMap)
    static int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length < 2) return new int[]{-1, -1};
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            long needLong = (long) target - nums[i];
            if (needLong >= Integer.MIN_VALUE && needLong <= Integer.MAX_VALUE) {
                Integer j = seen.get((int) needLong);
                if (j != null) return new int[]{j, i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    // Q7: Top K Frequent Elements (min-heap of size K)
    static List<Integer> topKFrequent(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) return List.of();
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : nums) freq.merge(x, 1, Integer::sum);
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap =
                new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            minHeap.offer(e);
            if (minHeap.size() > k) minHeap.poll();
        }
        List<Integer> res = new ArrayList<>();
        while (!minHeap.isEmpty()) res.add(minHeap.poll().getKey());
        Collections.reverse(res);
        return res;
    }

    // Q8: Valid Parentheses (ArrayDeque stack)
    static boolean isValidParens(String s) {
        if (s == null) return false;
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '[' || ch == '{') stack.push(ch);
            else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) return false;
                char open = stack.pop();
                if ((ch == ')' && open != '(') || (ch == ']' && open != '[') || (ch == '}' && open != '{')) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }

    // Q9: Kth Largest Element (min-heap of size K)
    static int kthLargest(int[] nums, int k) {
        if (nums == null || k <= 0 || k > nums.length) throw new IllegalArgumentException("Invalid k");
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int x : nums) {
            minHeap.offer(x);
            if (minHeap.size() > k) minHeap.poll();
        }
        return minHeap.peek();
    }

    // Q10: Merge Overlapping Intervals
    static int[][] mergeIntervals(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return new int[0][0];
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] cur : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < cur[0]) {
                merged.add(new int[]{cur[0], cur[1]});
            } else {
                int[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], cur[1]);
            }
        }
        return merged.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        System.out.println("Q6 twoSum: " + Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));
        System.out.println("Q7 topKFrequent: " + topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2));
        System.out.println("Q8 valid('()[]{}'): " + isValidParens("()[]{}") + ", valid('(]'): " + isValidParens("(]"));
        System.out.println("Q9 kthLargest([3,2,1,5,6,4], 2): " + kthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
        System.out.println("Q10 mergeIntervals: " + Arrays.deepToString(mergeIntervals(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}})));
    }
}
