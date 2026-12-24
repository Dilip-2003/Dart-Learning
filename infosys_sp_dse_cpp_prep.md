# Infosys SP / DSE Coding Assessment — 16-Day C++ Prep Guide

## 1. Key Dates & Exam Details
- **Email Received:** 22 December 2026
- **Preference Submission Deadline:** **26 December 2026** *(submit ASAP)*
- **Date & Location Preference Form:** [Infosys Preference Survey](https://surveys.infosysapps.com/r/a/testlocationpreferencejan2027)
- **Assessment Date:** **10 January 2027** (in-person, proctored)
- **Roles:** Specialist Programmer (Trainee) & Digital Specialist Engineer (Trainee)
- **Next Stage:** In-person interview (for shortlisted candidates)
- **Queries Email:** `talent.acquisition@infosys.com` *(emails to other addresses won't receive replies)*

---

## 2. Assessment Pattern & Strategy
- **Format:** 3 coding questions in **3 hours** *(exact format may vary slightly by drive)*
- **Language:** C++ *(great choice for large constraints like `N <= 10^5` / `10^6` and strict TLE limits)*
- **Typical Breakdown:**
  | Question | Weightage | Difficulty | Common Topics |
  | :--- | :--- | :--- | :--- |
  | **Q1** | ~20 Marks | Easy / Easy-Med | Arrays, Strings, Hashing, Prefix Sum, Kadane's, Basic Math, Simulation |
  | **Q2** | ~30 Marks | Medium | **Greedy** (intervals, allocation, custom sorting), Two Pointers, Sliding Window, Binary Search on Answer, Bit Manipulation (XOR) |
  | **Q3** | ~50 Marks | Medium-Hard / Hard | **Dynamic Programming** (1D/2D, grid, knapsack/subset, strings/LCS/Edit Distance, LIS, `mod 1e9+7`) or **Graphs/Grids** (BFS/DFS, multi-source BFS, Topo Sort, Dijkstra) |

- **Exam-Day Time Plan (3 Hours):**
  1. **0–30 min:** Solve **Q1** cleanly and verify edge cases (`N = 0/1`, negative values, integer overflow).
  2. **30–90 min:** Solve **Q2** (sorting/greedy/two pointers/binary search).
  3. **90–180 min:** Attack **Q3**. First write a clean brute-force/recursive solution to lock in **partial marks**, then memoize/tabulate/optimize.
- **Important Note:** Infosys rarely asks exact verbatim LeetCode problems—expect extra constraints (e.g., parity rules, custom costs, or `mod 1e9+7`). Partial test cases count!

---

## 3. C++ Starter Template & Must-Know STL

```cpp
#include <bits/stdc++.h>
using namespace std;

using ll = long long;
const ll MOD = 1e9 + 7;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    // Solve here
    return 0;
}
```
*(Note: If a platform ever rejects `#include <bits/stdc++.h>`, include `<iostream>`, `<vector>`, `<string>`, `<algorithm>`, `<unordered_map>`, `<map>`, `<unordered_set>`, `<set>`, `<queue>`, `<stack>`, `<climits>` explicitly.)*

**Must-Know STL:**
- `vector<ll>`, `string`, `pair<int, int>`
- `unordered_map` / `map`, `unordered_set` / `set` *(use `map` if worst-case hash collisions ever matter)*
- `sort(v.begin(), v.end())` and custom comparator:
  ```cpp
  sort(a.begin(), a.end(), [](const auto &x, const auto &y) {
      return x.second < y.second;
  });
  ```
- `priority_queue<int>` (max-heap) & `priority_queue<int, vector<int>, greater<int>>` (min-heap)
- `stack`, `queue`, `deque`
- `lower_bound` / `upper_bound` on sorted vectors
- Bitwise: `x ^ x == 0`, `(x >> i) & 1`, `__builtin_popcount(x)`

---

## 4. The 5 Starting Skeletons (So You Don't Freeze)

### A. Prefix Sum + HashMap
```cpp
unordered_map<ll, int> freq;
freq[0] = 1;
ll preSum = 0, count = 0;
for (int x : nums) {
    preSum += x;
    if (freq.count(preSum - k)) count += freq[preSum - k];
    freq[preSum]++;
}
```

### B. Sliding Window (Two Pointers)
```cpp
int l = 0;
for (int r = 0; r < n; r++) {
    // 1. Add nums[r] to window state
    while (/* window is invalid */) {
        // 2. Remove nums[l] from window state
        l++;
    }
    // 3. Update answer using (r - l + 1)
}
```

### C. Binary Search on Answer
```cpp
ll low = /* min possible ans */, high = /* max possible ans */, ans = high;
while (low <= high) {
    ll mid = low + (high - low) / 2;
    if (canDo(mid)) {
        ans = mid;
        high = mid - 1; // minimize answer (use low = mid + 1 to maximize)
    } else {
        low = mid + 1;
    }
}
```

### D. Pick / Not-Pick Recursion + Memoization
```cpp
int solve(int i, int target, vector<int>& arr, vector<vector<int>>& dp) {
    if (target == 0) return 1;
    if (i < 0) return 0;
    if (dp[i][target] != -1) return dp[i][target];

    int notPick = solve(i - 1, target, arr, dp);
    int pick = 0;
    if (arr[i] <= target) {
        pick = solve(i - 1, target - arr[i], arr, dp);
    }
    return dp[i][target] = pick + notPick; // or max/min depending on problem
}
```

### E. Grid BFS (4-Directional)
```cpp
int dr[4] = {-1, 0, 1, 0};
int dc[4] = {0, 1, 0, -1};
queue<pair<int, int>> q;
// Push starting cell(s) and mark visited
while (!q.empty()) {
    auto [r, c] = q.front();
    q.pop();
    for (int d = 0; d < 4; d++) {
        int nr = r + dr[d], nc = c + dc[d];
        if (nr >= 0 && nr < n && nc >= 0 && nc < m && /* valid & unvisited */) {
            // mark visited and q.push({nr, nc});
        }
    }
}
```

---

## 5. Exact `take U forward` (Striver) Playlists to Follow (In Order)

Do **not** try to finish all 300+ videos. Follow these in exact order—deep DS/Algo theory, intuition, brute → better → optimal, complexity analysis, and C++ code.

- Companion site: [takeuforward.org](https://takeuforward.org)

| Order | Resource | Link | Why it removes coding fear | How much to watch (16-day scope) |
| :--- | :--- | :--- | :--- | :--- |
| **1** | **Complete C++ STL (1 Video)** | [Watch C++ STL in 1 Video](https://www.youtube.com/watch?v=RRVYpIET_RU) | Eliminates syntax freeze (`vector`, `map`, `set`, `priority_queue`, `sort`, comparators + TC) | **Full video** (Day 1 — pause & type every container) |
| **2** | **Arrays** | [Arrays Playlist](https://www.youtube.com/playlist?list=PLgUwDviBIf0rENUgX0nKzmFWNZHMHaBUg) | Rebuilds muscle memory for loops, prefix sums, Kadane's, hashing | **Selective** (Two Sum, Kadane's, Subarray Sum K, Merge Intervals) |
| **3** | **Two Pointers & Sliding Window** | [Two Pointers & Sliding Window](https://www.youtube.com/playlist?list=PLgUwDviBIf0q7vrFA_HEWcqRqMpCXzYAL) | Gives one reusable `l / r` window template for Q1–Q2 | **First 6–8 videos** |
| **4** | **Greedy Algorithms** *(Q2 core)* | [Greedy Algorithms Playlist](https://www.youtube.com/playlist?list=PLgUwDviBIf0rPG3Iokpu74c3SU1vbdS36) | Teaches sorting + local-choice thinking & custom comparators | **Core 8–10 videos** (Jump Game, N Meetings, Min Platforms, Non-overlapping Intervals) |
| **5** | **Binary Search** | [Binary Search Playlist](https://www.youtube.com/playlist?list=PLgUwDviBIf0pMFMWuJDNMAbo1QHB1B2l-) | Same `low / high / mid` template works on every BS on Answer problem | **Only "BS on Answers" videos** (Koko, Ship Packages, Aggressive Cows) |
| **6** | **Recursion** *(confidence unlock)* | [Recursion & Backtracking](https://www.youtube.com/playlist?list=PLgUwDviBIf0rGlzIn_7rsaR2FQ5e6ZOL9) | Teaches **pick / not-pick**—makes DP stop feeling scary | **First 7–8 videos** (up to Subsequence Sum / Combination Sum) |
| **7** | **Dynamic Programming** *(Q3 core)* | [DP Playlist](https://www.youtube.com/playlist?list=PLgUwDviBIf0qUlt5H_kiKYaNSqJ81PMMY) | Mechanical 4-step flow: Recursion → Memo → Tabulation → Space Opt | **Key videos only** (1D, Grid, Subset/Knapsack, Strings/LCS/Edit Distance, LIS) |
| **8** | **Graph Series** *(Q2/Q3)* | [Graph Series Playlist](https://www.youtube.com/playlist?list=PLgUwDviBIf0oE3gA41TKO2H5bHpPd7fzn) | Standard `adj[]`, `vis[]`, `queue`, and `dr[]/dc[]` boilerplate | **Key videos only** (Rep., BFS/DFS, Islands, Rotten Oranges, Topo Sort, Dijkstra) |
| *(Opt)* | **Bit Manipulation** | [Bit Manipulation Playlist](https://www.youtube.com/playlist?list=PLgUwDviBIf0rnqh8vsVDJ-WMijFjDTGCz) | XOR / bit tricks for Q2 | **First 5–6 videos** (only if you finish early) |

### Skip For Now (Low ROI in 16 Days)
- Linked Lists, deep Binary Tree variants, Trie, Segment Trees, Disjoint Set / Tarjan's / Bellman-Ford / Matrix Chain Multiplication *(unless steps 1–8 are already comfortable)*.

---

## 6. High-Yield Questions + Practice & YouTube Solutions

### Q1 Level — Arrays, Prefix Sum & Hashing *(Days 1–3)*
| Done | Problem | Practice / Notes | YouTube Solution (`take U forward`) |
| :---: | :--- | :--- | :--- |
| [ ] | **Two Sum** | [TUF Practice](https://takeuforward.org/plus/dsa/problems/two-sum) | [2 Sum — Brute, Better, Optimal](https://www.youtube.com/watch?v=UXDSeD9mN-k) |
| [ ] | **Maximum Subarray (Kadane's)** | [TUF Practice](https://takeuforward.org/plus/dsa/problems/kadane's-algorithm) | [Kadane's Algorithm + Printing Subarray](https://www.youtube.com/watch?v=AHZpyENo7k4) |
| [ ] | **Subarray Sum Equals K** | [TUF Practice](https://takeuforward.org/plus/dsa/problems/subarray-sum-equals-k) | [Subarray Sum Equals K — Optimal](https://www.youtube.com/watch?v=xvNwoz-ufXA) |

### Q2 Level — Greedy, Intervals & Binary Search on Answer *(Days 4–7)*
| Done | Problem | Practice / Notes | YouTube Solution (`take U forward`) |
| :---: | :--- | :--- | :--- |
| [ ] | **Merge Overlapping Intervals** | [TUF Guide](https://takeuforward.org/data-structure/merge-overlapping-subintervals/) | [Merge Overlapping Intervals + TC Analysis](https://www.youtube.com/watch?v=IexN60k62jo) |
| [ ] | **N Meetings in One Room** | [TUF Guide](https://takeuforward.org/data-structure/n-meetings-in-one-room-maximum-meetings-using-greedy/) | [N Meetings in One Room (Greedy)](https://www.youtube.com/watch?v=Nz4Ku9Igkhg) |
| [ ] | **Minimum Platforms** | [TUF Guide](https://takeuforward.org/data-structure/minimum-number-of-platforms-required-for-a-railway-station/) | [Minimum Platforms (Greedy)](https://www.youtube.com/watch?v=dxUwjROwnkI) |
| [ ] | **Non-overlapping Intervals** | [TUF Guide](https://takeuforward.org/data-structure/non-overlapping-intervals/) | [L8. Non Overlapping Intervals](https://www.youtube.com/watch?v=HDHQ8lAWakY) |
| [ ] | **Koko Eating Bananas** *(BS on Answer)* | Search `LeetCode 875` | [BS-12. Koko Eating Bananas](https://www.youtube.com/watch?v=qyfekrNmM50) |

### Q3 Level — Dynamic Programming *(Days 9–12 — Most Important for SP)*
| Done | Problem | Core DP Pattern | YouTube Solution (`take U forward`) |
| :---: | :--- | :--- | :--- |
| [ ] | **House Robber** | 1D DP (Pick / Not Pick) | [DP 5. House Robber](https://www.youtube.com/watch?v=GrMBfJNk_NY) |
| [ ] | **House Robber II** | Circular 1D DP | [DP 6. House Robber 2](https://www.youtube.com/watch?v=3WaxQMELSkw) |
| [ ] | **Minimum Path Sum** | 2D Grid DP | [DP 10. Minimum Path Sum in Grid](https://www.youtube.com/watch?v=t1shZ8_s6jc) |
| [ ] | **Partition Equal Subset Sum** | Subset Sum DP | [DP 15. Partition Equal Subset Sum](https://www.youtube.com/watch?v=7win3smkKbo) |
| [ ] | **0/1 Knapsack** | Classic Knapsack + 1D Space Opt | [DP 19. 0/1 Knapsack](https://www.youtube.com/watch?v=GqOmJHQZivw) |
| [ ] | **Coin Change 2** | Unbounded Knapsack / Counting | [DP 22. Coin Change 2](https://www.youtube.com/watch?v=H4zaSFK_2Iw) |
| [ ] | **Longest Common Subsequence** | DP on Strings | [DP 25. LCS](https://www.youtube.com/watch?v=NPZn9jBrX8U) |
| [ ] | **Edit Distance** | String Transformation DP | [DP 33. Edit Distance](https://www.youtube.com/watch?v=fJaKO8FbDdo) |
| [ ] | **Longest Increasing Subsequence** | LIS (`O(N^2)` → `O(N log N)`) | [DP 41. LIS (Memo)](https://www.youtube.com/watch?v=cjWnW0hdF1Y) · [DP 43. LIS (BS)](https://www.youtube.com/watch?v=on2hvxBXJH4) |

### Q2/Q3 Level — Graphs & Grids *(Days 13–14)*
| Done | Problem | Core Graph Concept | YouTube Solution (`take U forward`) |
| :---: | :--- | :--- | :--- |
| [ ] | **Number of Islands** | Grid Connected Components (BFS/DFS) | [G-8. Number of Islands](https://www.youtube.com/watch?v=m-96mezu0qs) |
| [ ] | **Rotting Oranges** | Multi-Source BFS ([TUF Practice](https://takeuforward.org/plus/dsa/problems/rotten-oranges)) | [G-10. Rotten Oranges](https://www.youtube.com/watch?v=yf3oUhkvqA0) |
| [ ] | **Course Schedule I & II** | Topo Sort / Cycle Detection ([TUF Guide](https://takeuforward.org/data-structure/course-schedule-i-prerequisite-tasks-g-24/)) | [G-24. Course Schedule I & II](https://www.youtube.com/watch?v=WAOfKpxYDJ8) |
| [ ] | **Dijkstra's Algorithm** | Shortest Path with `priority_queue` ([TUF Guide](https://takeuforward.org/data-structure/dijkstras-algorithm-using-priority-queue-g-32/)) | [G-32. Dijkstra's Algorithm (PQ)](https://www.youtube.com/watch?v=VzWyKN-Rebc) |

---

## 7. 16-Day Schedule (25 Dec 2026 → 9 Jan 2027)
- [ ] **Days 1–2 (25–26 Dec):** C++ STL video + Arrays (Maximum Subarray, Two Sum, Majority Element, Rotate Array, Product of Array Except Self) — *also submit Infosys form before 26 Dec!*
- [ ] **Day 3 (27 Dec):** Strings & Hashing (Valid Anagram, Group Anagrams, Longest Substring Without Repeating Characters, Subarray Sum Equals K)
- [ ] **Days 4–5 (28–29 Dec):** Greedy & Intervals (Merge Intervals, Non-overlapping Intervals, Boats to Save People, Car Pooling, N Meetings, Min Platforms)
- [ ] **Day 6 (30 Dec):** Two Pointers & Sliding Window (3Sum, Container With Most Water, Minimum Size Subarray Sum, Fruit Into Baskets)
- [ ] **Day 7 (31 Dec):** Binary Search (Binary Search, Search in Rotated Sorted Array, Koko Eating Bananas, Capacity To Ship Packages)
- [ ] **Day 8 (1 Jan):** Bit Manipulation & Heaps (Single Number I/II, Top K Frequent Elements, Kth Largest Element, Meeting Rooms II)
- [ ] **Day 9 (2 Jan):** Recursion (first 7–8 videos) + 1D DP (Climbing Stairs, House Robber I/II, Decode Ways, Jump Game I/II)
- [ ] **Days 10–11 (3–4 Jan):** Knapsack & Subset DP (0/1 Knapsack, Coin Change I/II, Partition Equal Subset Sum, Target Sum, Combination Sum IV)
- [ ] **Day 12 (5 Jan):** Sequence & Grid DP (LIS, LCS, Edit Distance, Unique Paths II, Minimum Path Sum)
- [ ] **Day 13 (6 Jan):** BFS / DFS on Grids (Number of Islands, Max Area of Island, Rotting Oranges, Flood Fill)
- [ ] **Day 14 (7 Jan):** Graphs Basics (Course Schedule I/II, Clone Graph, Dijkstra / Network Delay Time)
- [ ] **Day 15 (8 Jan):** **Timed Mock** — 3 unseen problems (1 Easy, 1 Greedy Med, 1 DP/Graph Hard) with a strict **3-hour timer**, no hints, no AI
- [ ] **Day 16 (9 Jan):** Light Revision — re-solve 4–5 stuck problems, review C++ template (`long long`, `MOD`, edge cases), rest early

---

## 8. Rules to Beat the Fear of Writing Code
1. **Follow the 20/80 rule:** 20% watching (at 1.25x–1.5x), 80% coding from scratch.
2. **One video → immediately write the code yourself.** Never binge 3 videos without touching the keyboard.
3. **Always try for 15–20 minutes first** before opening a video solution.
4. **Always write brute force / recursion first**—it stops panic and earns partial marks before you optimize.
5. **Keep a 1-page mistake log** of every edge case or trick you missed.
