# Trees DSA — Patterns and Notes

Companion to `Trees_DSA_Complete_Roadmap.md` and `Trees_DSA_Problem_Sheet.xlsx`. Problem numbers like `#12` are the S.No. of the master list (250 problems).

## 1. Terminology and formulas

| Idea | Fact |
|---|---|
| Nodes and edges | A tree with n nodes has n - 1 edges |
| Depth vs height | Depth counts down from the root; height counts down to the deepest leaf. A single node has height 0 (edges) or 1 (nodes). State which one you use |
| Perfect binary tree of height h (edges) | 2^(h+1) - 1 nodes, 2^h leaves |
| Max nodes at level L (root = 0) | 2^L |
| Min height of a binary tree with n nodes | floor(log2 n) |
| Full binary tree | leaves = internal nodes + 1 |
| Complete tree in an array (1-indexed) | parent = i // 2, children = 2i and 2i + 1 |
| Complete tree in an array (0-indexed) | parent = (i - 1) // 2, children = 2i + 1 and 2i + 2 |
| Number of BST shapes with n keys | Catalan number C(2n, n) / (n + 1) |
| Inorder of a BST | Strictly increasing sequence (if no duplicates) |
| Unique tree from traversals | Inorder + preorder, or inorder + postorder. Preorder + postorder is unique only for full trees |
| Skewed tree | height = n - 1, so recursion depth = n |

## 2. Complexity cheat sheet

| Operation | Time | Space |
|---|---|---|
| Any traversal | O(n) | O(h) |
| BFS | O(n) | O(w) |
| BST search/insert/delete | O(h); O(log n) if balanced | O(h) recursive, O(1) iterative |
| Morris traversal | O(n) | O(1) |
| Build heap (heapify) | O(n) | O(1) |
| Heap push/pop | O(log n) | O(1) |
| Trie insert/search | O(L) | O(total characters) |
| Segment tree build / query / update | O(n) / O(log n) / O(log n) | O(n) |
| Fenwick tree update / prefix query | O(log n) | O(n) |
| Binary lifting build / query | O(n log n) / O(log n) | O(n log n) |
| Euler tour | O(n) | O(n) |
| AVL insert/delete | O(log n) | O(log n) recursive |
| Count nodes in complete tree | O(log^2 n) | O(log n) |

## 3. Code templates (Python)

### Recursion with a return value (bottom-up)

```python
def solve(node):
    if not node:
        return BASE
    left = solve(node.left)
    right = solve(node.right)
    # update the global answer here if it uses both sides
    return combine(left, right, node.val)   # what the PARENT needs
```

### Top-down state

```python
def dfs(node, state):
    if not node:
        return
    new_state = update(state, node.val)
    dfs(node.left, new_state)
    dfs(node.right, new_state)
```

### Iterative inorder

```python
def inorder(root):
    st, cur, out = [], root, []
    while cur or st:
        while cur:
            st.append(cur)
            cur = cur.left
        cur = st.pop()
        out.append(cur.val)
        cur = cur.right
    return out
```

### Level order (one level at a time)

```python
from collections import deque
def levels(root):
    if not root:
        return []
    q, res = deque([root]), []
    while q:
        level = []
        for _ in range(len(q)):
            node = q.popleft()
            level.append(node.val)
            if node.left:  q.append(node.left)
            if node.right: q.append(node.right)
        res.append(level)
    return res
```

### Validate BST (bounds)

```python
def valid(node, lo=float('-inf'), hi=float('inf')):
    if not node:
        return True
    if not (lo < node.val < hi):
        return False
    return valid(node.left, lo, node.val) and valid(node.right, node.val, hi)
```

### Backtracking on paths

```python
def paths(node, path, res):
    if not node:
        return
    path.append(node.val)
    if not node.left and not node.right:
        res.append(path[:])
    paths(node.left, path, res)
    paths(node.right, path, res)
    path.pop()          # undo
```

### Path sum with prefix sums (any downward path)

```python
def count_paths(root, k):
    seen = {0: 1}
    def dfs(node, cur):
        if not node:
            return 0
        cur += node.val
        total = seen.get(cur - k, 0)
        seen[cur] = seen.get(cur, 0) + 1
        total += dfs(node.left, cur) + dfs(node.right, cur)
        seen[cur] -= 1  # undo
        return total
    return dfs(root, 0)
```

### Morris inorder

```python
def morris_inorder(root):
    out, cur = [], root
    while cur:
        if not cur.left:
            out.append(cur.val)
            cur = cur.right
        else:
            pred = cur.left
            while pred.right and pred.right is not cur:
                pred = pred.right
            if not pred.right:
                pred.right = cur      # make thread
                cur = cur.left
            else:
                pred.right = None     # remove thread
                out.append(cur.val)
                cur = cur.right
    return out
```

### Trie

```python
class Trie:
    def __init__(self):
        self.root = {}
    def insert(self, w):
        node = self.root
        for ch in w:
            node = node.setdefault(ch, {})
        node['#'] = True
    def starts_with(self, p):
        node = self.root
        for ch in p:
            if ch not in node:
                return False
            node = node[ch]
        return True
```

### Fenwick tree (1-indexed)

```python
class BIT:
    def __init__(self, n):
        self.n, self.t = n, [0] * (n + 1)
    def add(self, i, v):
        while i <= self.n:
            self.t[i] += v
            i += i & -i
    def prefix(self, i):
        s = 0
        while i > 0:
            s += self.t[i]
            i -= i & -i
        return s
```

### Segment tree (iterative, sum)

```python
class Seg:
    def __init__(self, a):
        self.n = len(a)
        self.t = [0] * self.n + a[:]
        for i in range(self.n - 1, 0, -1):
            self.t[i] = self.t[2 * i] + self.t[2 * i + 1]
    def update(self, i, v):
        i += self.n
        self.t[i] = v
        while i > 1:
            i //= 2
            self.t[i] = self.t[2 * i] + self.t[2 * i + 1]
    def query(self, l, r):          # [l, r)
        res, l, r = 0, l + self.n, r + self.n
        while l < r:
            if l & 1: res += self.t[l]; l += 1
            if r & 1: r -= 1; res += self.t[r]
            l //= 2; r //= 2
        return res
```

### Binary lifting

```python
LOG = 17
up = [[-1] * n for _ in range(LOG)]       # up[0][v] = parent of v
for j in range(1, LOG):
    for v in range(n):
        if up[j - 1][v] != -1:
            up[j][v] = up[j - 1][up[j - 1][v]]

def kth_ancestor(v, k):
    for j in range(LOG):
        if v != -1 and (k >> j) & 1:
            v = up[j][v]
    return v
```

### Euler tour (iterative, avoids recursion limit)

```python
def euler(adj, root=0):
    n = len(adj)
    tin, tout, t = [0] * n, [0] * n, 0
    st = [(root, -1, 0)]
    while st:
        v, p, state = st.pop()
        if state == 0:
            tin[v] = t; t += 1
            st.append((v, p, 1))
            for u in adj[v]:
                if u != p:
                    st.append((u, v, 0))
        else:
            tout[v] = t           # subtree of v = [tin[v], tout[v])
    return tin, tout
```

### Rerooting skeleton (sum of distances idea)

```python
# pass 1 (post-order): size[v], down[v] = sum of distances to nodes inside subtree
# pass 2 (pre-order):  ans[root] = down[root]
#                      ans[child] = ans[parent] - size[child] + (n - size[child])
```

## 4. Pattern guide

For each pattern: when to use it, how to spot it, complexity, and examples from the master list (Must Do first).

### DFS Recursion

- **When to use:** Use when the answer for a node depends on the answers of its children, or when you only need to visit every node once.
- **How to recognize it:** The problem says 'for every node', 'in the subtree', 'path from root', or can be defined recursively.
- **Time:** O(n)  ·  **Space:** O(h) call stack (O(n) worst case)
- **Problems tagged with this pattern:** 71
- **Start with:** #7 Invert Binary Tree (Easy); #8 Merge Two Binary Trees (Easy); #14 Binary Tree Preorder Traversal (Easy); #15 Binary Tree Inorder Traversal (Easy); #16 Binary Tree Postorder Traversal (Easy); #40 Maximum Depth of Binary Tree (Easy); #41 Minimum Depth of Binary Tree (Easy); #59 Path Sum (Easy)

### DFS Iterative

- **When to use:** Use when the tree can be very deep, or when you must pause between nodes (iterators, kth element).
- **How to recognize it:** Words like 'iterator', 'next()', 'without recursion', 'O(h) extra space'.
- **Time:** O(n)  ·  **Space:** O(h)
- **Problems tagged with this pattern:** 9
- **Start with:** #91 Two Sum IV - Input is a BST (Easy); #21 Binary Search Tree Iterator (Medium); #90 Kth Smallest Element in a BST (Medium); #23 Minimum Distance Between BST Nodes (Easy); #137 N-ary Tree Preorder Traversal (Easy); #138 N-ary Tree Postorder Traversal (Easy); #22 Verify Preorder Serialization of a Binary Tree (Medium); #24 Binary Search Tree to Greater Sum Tree (Medium)

### BFS / Queue

- **When to use:** Use when the answer depends on levels, shortest steps, or left-to-right order by depth.
- **How to recognize it:** 'Level', 'row', 'minimum depth', 'right side view', 'next right pointer'.
- **Time:** O(n)  ·  **Space:** O(w), w = max width (up to n/2)
- **Problems tagged with this pattern:** 34
- **Start with:** #28 Average of Levels in Binary Tree (Easy); #41 Minimum Depth of Binary Tree (Easy); #104 Symmetric Tree (Easy); #25 Binary Tree Level Order Traversal (Medium); #30 Find Bottom Left Tree Value (Medium); #31 Populating Next Right Pointers in Each Node (Medium); #33 Maximum Width of Binary Tree (Medium); #50 Binary Tree Right Side View (Medium)

### Two DFS Passes

- **When to use:** Use when each node needs information from both its subtree and from outside it (parent side).
- **How to recognize it:** 'For every node, compute ...', distances to all nodes, rooting and un-rooting a tree.
- **Time:** O(n)  ·  **Space:** O(h)
- **Problems tagged with this pattern:** 11
- **Start with:** #224 Tree Diameter (Easy); #128 Tree Distances (Medium); #205 Company Queries II (Medium); #211 Distance Queries (Medium); #49 Height of Binary Tree After Subtree Removal Queries (Hard); #126 Count Number of Possible Root Nodes (Hard); #127 Minimum Edge Reversals So Every Node Is Reachable (Hard); #216 A and B and Lecture Rooms (Hard)

### Bottom-Up Tree DP

- **When to use:** Use when a node's answer is built from its children's answers; return a tuple or number from each call.
- **How to recognize it:** 'Maximum/minimum over subtrees', 'pick or skip', 'validate and also return min/max/sum'.
- **Time:** O(n)  ·  **Space:** O(h)
- **Problems tagged with this pattern:** 36
- **Start with:** #42 Balanced Binary Tree (Easy); #43 Diameter of Binary Tree (Easy); #74 Lowest Common Ancestor of Deepest Leaves (Medium); #117 Longest Univalue Path (Medium); #118 House Robber III (Medium); #120 Distribute Coins in Binary Tree (Medium); #116 Binary Tree Maximum Path Sum (Hard); #119 Binary Tree Cameras (Hard)

### Top-Down Tree DP

- **When to use:** Use when state flows from the root down (bounds, path sums, previous direction).
- **How to recognize it:** 'Along the path', 'compared to ancestors', 'valid range for each node'.
- **Time:** O(n)  ·  **Space:** O(h)
- **Problems tagged with this pattern:** 6
- **Start with:** #44 Maximum Difference Between Node and Ancestor (Medium); #87 Validate Binary Search Tree (Medium); #67 Longest ZigZag Path in a Binary Tree (Medium); #69 Linked List in Binary Tree (Medium); #235 Most Profitable Path in a Tree (Medium); #49 Height of Binary Tree After Subtree Removal Queries (Hard)

### Backtracking

- **When to use:** Use when you must list or count paths and the current path changes as you go deeper.
- **How to recognize it:** 'All root-to-leaf paths', 'sequence from root', need to undo state when leaving a node.
- **Time:** O(n) for state work, O(n * L) when copying paths  ·  **Space:** O(h) plus the output
- **Problems tagged with this pattern:** 12
- **Start with:** #62 Binary Tree Paths (Easy); #60 Path Sum II (Medium); #147 Word Search II (Hard); #20 Smallest String Starting From Leaf (Medium); #65 Pseudo-Palindromic Paths in a Binary Tree (Medium); #73 Step-By-Step Directions From a Binary Tree Node to Another (Medium); #81 Unique Binary Search Trees II (Medium); #102 All Possible Full Binary Trees (Medium)

### BST Properties

- **When to use:** Use when the tree is a BST and you can discard half the tree at each step or rely on sorted inorder.
- **How to recognize it:** 'BST', 'sorted', 'closest value', 'range sum', 'kth smallest'.
- **Time:** O(h) per query, O(n) for full scans  ·  **Space:** O(h)
- **Problems tagged with this pattern:** 31
- **Start with:** #77 Convert Sorted Array to Binary Search Tree (Easy); #84 Search in a Binary Search Tree (Easy); #91 Two Sum IV - Input is a BST (Easy); #21 Binary Search Tree Iterator (Medium); #72 Lowest Common Ancestor of a Binary Search Tree (Medium); #85 Insert into a Binary Search Tree (Medium); #86 Delete Node in a BST (Medium); #87 Validate Binary Search Tree (Medium)

### Prefix Sum on Trees

- **When to use:** Use for 'sum of a downward path equals k' and path-count problems; store running sums in a hashmap along the current path.
- **How to recognize it:** 'Number of paths with sum k', 'palindrome path parity', 'difference on tree'.
- **Time:** O(n)  ·  **Space:** O(h) for the map
- **Problems tagged with this pattern:** 6
- **Start with:** #61 Path Sum III (Medium); #173 Count of Range Sum (Hard); #200 Max Sum of Rectangle No Larger Than K (Hard); #212 Counting Paths (Hard); #214 Minimum Edge Weight Equilibrium Queries in a Tree (Hard); #243 Count Paths That Can Form a Palindrome in a Tree (Hard)

### Binary Search on Trees

- **When to use:** Use when a structure (BST order, complete tree height, sorted inorder) lets you pick left or right each step.
- **How to recognize it:** 'Closest', 'floor/ceil', 'count nodes in a complete tree', 'k-th'.
- **Time:** O(log n) to O(log^2 n) per query  ·  **Space:** O(1) to O(h)
- **Problems tagged with this pattern:** 12
- **Start with:** #131 Count Complete Tree Nodes (Easy); #72 Lowest Common Ancestor of a Binary Search Tree (Medium); #82 Closest Nodes Queries in a Binary Search Tree (Medium); #111 Find Elements in a Contaminated Binary Tree (Medium); #134 Path In Zigzag Labelled Binary Tree (Medium); #151 Search Suggestions System (Medium); #178 Queue Reconstruction by Height (Medium); #186 Kth Smallest Element in a Sorted Matrix (Medium)

### Tree Construction

- **When to use:** Use when given traversals or descriptions and asked to rebuild the tree.
- **How to recognize it:** 'Construct', 'recover', 'from preorder and inorder', 'from descriptions'.
- **Time:** O(n) with a hashmap  ·  **Space:** O(n)
- **Problems tagged with this pattern:** 14
- **Start with:** #77 Convert Sorted Array to Binary Search Tree (Easy); #94 Construct Binary Tree from Preorder and Inorder Traversal (Medium); #95 Construct Binary Tree from Inorder and Postorder Traversal (Medium); #97 Construct Binary Search Tree from Preorder Traversal (Medium); #98 Maximum Binary Tree (Medium); #78 Convert Sorted List to Binary Search Tree (Medium); #79 Balance a Binary Search Tree (Medium); #96 Construct Binary Tree from Preorder and Postorder Traversal (Medium)

### Tree Flattening

- **When to use:** Use when asked to turn a tree into a list or reorder pointers in place.
- **How to recognize it:** 'Flatten', 'linked list', 'in place', 'increasing order tree'.
- **Time:** O(n)  ·  **Space:** O(1) to O(h)
- **Problems tagged with this pattern:** 3
- **Start with:** #112 Flatten Binary Tree to Linked List (Medium); #113 Increasing Order Search Tree (Easy); #115 Binary Tree to DLL (Hard)

### Binary Lifting

- **When to use:** Use for many ancestor or LCA queries on a rooted tree.
- **How to recognize it:** 'k-th ancestor', 'LCA of many pairs', 'jump up', queries up to 1e5.
- **Time:** O(n log n) build, O(log n) query  ·  **Space:** O(n log n)
- **Problems tagged with this pattern:** 10
- **Start with:** #204 Company Queries I (Medium); #205 Company Queries II (Medium); #211 Distance Queries (Medium); #136 Cycle Length Queries in a Tree (Hard); #203 Kth Ancestor of a Tree Node (Hard); #206 Tree Queries (Hard); #212 Counting Paths (Hard); #214 Minimum Edge Weight Equilibrium Queries in a Tree (Hard)

### Euler Tour

- **When to use:** Use when queries or updates are on whole subtrees; the subtree becomes a contiguous array range.
- **How to recognize it:** 'Update all nodes in subtree', 'sum of subtree', 'is u an ancestor of v'.
- **Time:** O(n) build; O(log n) with BIT/segment tree  ·  **Space:** O(n)
- **Problems tagged with this pattern:** 7
- **Start with:** #207 Subtree Queries (Medium); #208 Path Queries (Medium); #206 Tree Queries (Hard); #209 Propagating Tree (Hard); #210 New Year Tree (Hard); #213 Maximum Genetic Difference Query (Hard); #237 Minimum Score After Removals on a Tree (Hard)

### Segment Tree Queries

- **When to use:** Use for range queries with point or range updates on an array.
- **How to recognize it:** 'Range sum/min/max', 'update then query', many online queries.
- **Time:** O(n) build, O(log n) per op  ·  **Space:** O(n)
- **Problems tagged with this pattern:** 13
- **Start with:** #161 Range Sum Query - Mutable (Medium); #171 Count of Smaller Numbers After Self (Hard); #160 Range Sum Query - Immutable (Easy); #162 My Calendar I (Medium); #168 Dynamic Range Minimum Queries (Medium); #169 Range Update Queries (Medium); #163 Falling Squares (Hard); #164 The Skyline Problem (Hard)

### Trie Operations

- **When to use:** Use for many string queries by prefix, wildcard search, or XOR with a bit trie.
- **How to recognize it:** 'Prefix', 'starts with', 'dictionary of words', 'maximum XOR'.
- **Time:** O(L) per op  ·  **Space:** O(total characters)
- **Problems tagged with this pattern:** 17
- **Start with:** #145 Implement Trie (Prefix Tree) (Medium); #146 Design Add and Search Words Data Structure (Medium); #149 Replace Words (Medium); #153 Maximum XOR of Two Numbers in an Array (Medium); #147 Word Search II (Hard); #148 Longest Common Prefix (Easy); #150 Map Sum Pairs (Medium); #151 Search Suggestions System (Medium)

### Other patterns that appear in the sheet

- **Heap / Priority Queue:** top-K, streaming median, k-way merge. O(log n) per push/pop.
- **Ordered Set / Balanced BST:** need floor/ceil or sorted neighbours with inserts and deletes. O(log n).
- **Morris Traversal:** traversal in O(1) space when the tree may be temporarily changed.
- **Fenwick Tree:** counting with prefix sums and updates (inversions, range counts).
- **Graph DFS/BFS on trees:** treat the tree as an undirected graph when nodes need parents or distances in all directions.
- **Rerooting DP:** answer for every possible root from two DFS passes.
- **Centroid / HLD / DSU on tree:** competitive programming tools, learn them last.
- **Tree hashing:** detect equal subtrees by serializing or hashing them.

## 5. How to choose an approach

| If the problem says... | Think... |
|---|---|
| 'level', 'row', 'minimum depth' | BFS |
| 'path from root', 'ancestor', 'valid range' | Top-down DFS with state |
| 'maximum/minimum in a subtree', 'pick or skip' | Bottom-up DP, return a tuple |
| 'BST', 'sorted', 'closest' | Use order; inorder or binary-search style walk |
| 'construct from traversal' | Hashmap of inorder indices + recursion |
| 'all paths' | Backtracking |
| 'sum of path equals k' | Prefix sum + hashmap |
| 'LCA' once | One DFS; many queries use binary lifting |
| 'subtree update/query' | Euler tour + BIT/segment tree |
| 'distance from every node' | Two-pass rerooting |
| 'prefix', 'dictionary', 'XOR' | Trie |
| 'iterator', 'O(h) memory' | Stack-based inorder |

## 6. Interview tricks

- **Clarify first:** Is it a BST? Are values unique? Can the tree be empty? Are node values negative? Does 'path' have to go through the root?
- **Say your state out loud:** 'The function returns the best downward path starting at this node; I update the answer with the bent path.' This is the key to most hard tree problems.
- **Pick return value vs global answer** deliberately. Use a global (or nonlocal) only for the answer that does not go back to the parent.
- **Try a tiny example** (3 nodes, a skewed tree, and a single node) before coding.
- **Use a tuple return** when you need two facts per subtree (for example size and sum, or isBST and min and max).
- **Avoid repeated height calls.** If you call height inside a recursive function, it is usually O(n^2); combine the work in one pass.
- **Use a hashmap for inorder indices** whenever you rebuild a tree.
- **For BSTs, prefer bounds over parent checks.** Check the whole subtree range, not only the child.
- **Mention the follow-ups:** iterative version, O(1) space (Morris), balanced vs skewed worst case.
- **State complexity:** time O(n), space O(h), and say that h can be n for a skewed tree.
- **Python:** set `sys.setrecursionlimit` or use an iterative version for deep trees; use `collections.deque` for BFS.

## 7. Edge cases checklist

- Empty tree (`root is None`)
- Single node
- Skewed tree (all left or all right)
- Negative values and zeros
- Duplicate values in BST questions
- Integer overflow when summing or using min/max bounds
- Node is its own ancestor/descendant (LCA, distance)
- Very deep trees (recursion limit)
- Only one child (not a leaf)
- p or q not present in the tree

## 8. Interview-essential vs optional

| Tier | What to do |
|---|---|
| Interview-essential (topics 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 20, 21, 22, 25, 31) | Solve every Must Do problem and be able to code each pattern without hints |
| Good to know (topics 19, 23, 26, 27, 32, 33, 34) | Understand the idea and solve at least a few Important problems |
| Optional / competitive (topics 24, 28, 29, 30, 35) | Only after the above, or if you target competitive programming style rounds |

## 9. Learning order that works

1. Traversals (recursive, then iterative) → 2. Height/diameter/balanced → 3. BFS and views → 4. Path sums and backtracking → 5. LCA and BST → 6. Construction and serialization → 7. Tree DP (max path sum) → 8. Tries and heaps → 9. Graph-style tree problems → 10. Advanced: segment tree, Fenwick, binary lifting, Euler tour, rerooting.

## 10. Notes on data quality

- All links in the sheet are marked **Unverified**: they were built from exact titles/IDs but not opened.
- GFG problems have no numeric ID in this list ('N/A'); search the title if a slug has changed.
- No company-specific frequency claims are made.
