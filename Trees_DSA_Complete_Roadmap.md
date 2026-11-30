# Trees DSA — Complete Roadmap

A topic-wise roadmap for SDE interviews, built from one master list of **250 unique problems** (45 Easy, 132 Medium, 73 Hard). The same list is in `Trees_DSA_Problem_Sheet.xlsx` and is used by `Trees_DSA_Patterns_and_Notes.md`.

## How to use this file

- Each problem has a stable number (`#12`) that matches the **S.No.** column in the Excel sheet.
- Priority: **Must Do** (the Top 75), **Important** (strengthens patterns), **Advanced** (harder interviews and competitive programming).
- Difficulty is the difficulty shown on the source platform. Problems are listed once, under their main topic; cross-tagged problems are mentioned under the other topics.
- **Link status:** none of the links were opened during creation (the sandbox could not reach these sites). Links are built from the exact title or ID and should be treated as **unverified** until you open them. CSES/Codeforces entries marked 'rating not verified' in the sheet notes have unchecked ratings.

## Interview-essential vs optional topics

| Tier | Topics |
|---|---|
| Interview-essential | 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 20, 21, 22, 25, 31 |
| Good to know | 19, 23, 26, 27, 32, 33, 34 |
| Optional / competitive | 24, 28, 29, 30, 35 |

Topic numbers refer to the sections below. Topic 35 contains extra topics that were missing from the original list (centroid decomposition, HLD, DSU on tree, tree hashing).

## Table of contents

1. [Tree Basics and Terminology](#topic-1) — Interview-essential (6 problems)
2. [Binary Tree Fundamentals](#topic-2) — Interview-essential (7 problems)
3. [Recursive Tree Traversals](#topic-3) — Interview-essential (7 problems)
4. [Iterative Tree Traversals](#topic-4) — Interview-essential (4 problems)
5. [Level Order Traversal (BFS)](#topic-5) — Interview-essential (15 problems)
6. [Height, Depth, Diameter and Balanced Trees](#topic-6) — Interview-essential (10 problems)
7. [Binary Tree Views (Left, Right, Top, Bottom)](#topic-7) — Interview-essential (4 problems)
8. [Vertical, Boundary and Zigzag Traversals](#topic-8) — Interview-essential (5 problems)
9. [Root-to-Leaf and Path Sum Problems](#topic-9) — Interview-essential (12 problems)
10. [Lowest Common Ancestor (LCA)](#topic-10) — Interview-essential (4 problems)
11. [Binary Search Trees (BST)](#topic-11) — Interview-essential (9 problems)
12. [BST Search, Insert, Delete and Validation](#topic-12) — Interview-essential (6 problems)
13. [Kth Smallest/Largest and BST Iterators](#topic-13) — Interview-essential (4 problems)
14. [Constructing Trees from Traversals](#topic-14) — Interview-essential (9 problems)
15. [Symmetric, Identical and Subtree Problems](#topic-15) — Interview-essential (5 problems)
16. [Tree Serialization and Deserialization](#topic-16) — Interview-essential (4 problems)
17. [Tree Flattening and Tree Transformations](#topic-17) — Interview-essential (4 problems)
18. [Maximum Path Sum and Tree DP](#topic-18) — Interview-essential (8 problems)
19. [Advanced Tree Recursion and Rerooting DP](#topic-19) — Good to know (7 problems)
20. [Complete Binary Trees and Counting Nodes](#topic-20) — Interview-essential (6 problems)
21. [N-ary Trees](#topic-21) — Interview-essential (8 problems)
22. [Trie (Prefix Trees)](#topic-22) — Interview-essential (15 problems)
23. [Segment Trees](#topic-23) — Good to know (11 problems)
24. [Fenwick Trees (Binary Indexed Trees)](#topic-24) — Optional / competitive (10 problems)
25. [Heap and Priority Queue Tree Concepts](#topic-25) — Interview-essential (13 problems)
26. [AVL Trees and Red-Black Trees](#topic-26) — Good to know (7 problems)
27. [Morris Traversal](#topic-27) — Good to know (2 problems)
28. [Binary Lifting](#topic-28) — Optional / competitive (4 problems)
29. [Euler Tour Technique](#topic-29) — Optional / competitive (4 problems)
30. [Advanced LCA and Tree Queries](#topic-30) — Optional / competitive (6 problems)
31. [Tree Graph Problems](#topic-31) — Interview-essential (7 problems)
32. [Tree Diameter, Centers and Distances](#topic-32) — Good to know (5 problems)
33. [Tree DP and Subtree DP](#topic-33) — Good to know (11 problems)
34. [Hard Interview Problems on Trees](#topic-34) — Good to know (4 problems)
35. [Additional Advanced Topics (Centroid, HLD, DSU on Tree, Tree Hashing)](#topic-35) — Optional / competitive (7 problems)

Also: [Top 75 Must-Do](#top-75-must-do-tree-problems) · [30-day plan](#30-day-preparation-plan) · [60-day extended plan](#60-day-extended-plan-advanced-topics)

<a id="topic-1"></a>
## Topic 1: Tree Basics and Terminology

*Tier: Interview-essential · 6 problems*

**Concepts to learn**

- Node, root, leaf, parent, child, sibling, ancestor, descendant
- Depth (distance from root) vs height (distance to deepest leaf)
- Level, degree, subtree, forest
- Binary, full, complete, perfect, balanced, skewed trees
- A tree has n nodes and n-1 edges and no cycle

**Important patterns:** DFS recursion with state passed down

**Easy problems**

- [ ] #1 · LeetCode 2236 — [Root Equals Sum of Children](https://leetcode.com/problems/root-equals-sum-of-children/) — Easy · Important
- [ ] #2 · LeetCode 404 — [Sum of Left Leaves](https://leetcode.com/problems/sum-of-left-leaves/) — Easy · Important
- [ ] #3 · LeetCode 993 — [Cousins in Binary Tree](https://leetcode.com/problems/cousins-in-binary-tree/) — Easy · Important
- [ ] #4 · LeetCode 1379 — [Find a Corresponding Node of a Binary Tree in a Clone of That Tree](https://leetcode.com/problems/find-a-corresponding-node-of-a-binary-tree-in-a-clone-of-that-tree/) — Easy · Important

**Medium problems**

- [ ] #5 · LeetCode 1448 — [Count Good Nodes in Binary Tree](https://leetcode.com/problems/count-good-nodes-in-binary-tree/) — Medium · Must Do
- [ ] #6 · LeetCode 1315 — [Sum of Nodes with Even-Valued Grandparent](https://leetcode.com/problems/sum-of-nodes-with-even-valued-grandparent/) — Medium · Important

**Hard problems**

- _None selected for this topic._

**Must-do interview questions**

- #5 Count Good Nodes in Binary Tree (Medium)

**Common mistakes**

- Mixing up depth and height
- Counting nodes when the question asks for edges
- Calling a node with one child a leaf

**Recommended solving order:** #1 → #2 → #3 → #4 → #5 → #6. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-2"></a>
## Topic 2: Binary Tree Fundamentals

*Tier: Interview-essential · 7 problems*

**Concepts to learn**

- TreeNode class and building small trees by hand
- Recursion shape: base case, left call, right call, combine
- Return value vs global variable
- Post-order vs pre-order decisions

**Important patterns:** DFS recursion, post-order cleanup

**Easy problems**

- [ ] #7 · LeetCode 226 — [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) — Easy · Must Do
- [ ] #8 · LeetCode 617 — [Merge Two Binary Trees](https://leetcode.com/problems/merge-two-binary-trees/) — Easy · Must Do
- [ ] #11 · LeetCode 2331 — [Evaluate Boolean Binary Tree](https://leetcode.com/problems/evaluate-boolean-binary-tree/) — Easy · Important

**Medium problems**

- [ ] #9 · LeetCode 814 — [Binary Tree Pruning](https://leetcode.com/problems/binary-tree-pruning/) — Medium · Important
- [ ] #10 · LeetCode 1110 — [Delete Nodes And Return Forest](https://leetcode.com/problems/delete-nodes-and-return-forest/) — Medium · Must Do
- [ ] #12 · LeetCode 1325 — [Delete Leaves With a Given Value](https://leetcode.com/problems/delete-leaves-with-a-given-value/) — Medium · Important
- [ ] #13 · LeetCode 2265 — [Count Nodes Equal to Average of Subtree](https://leetcode.com/problems/count-nodes-equal-to-average-of-subtree/) — Medium · Important

**Hard problems**

- _None selected for this topic._

**Must-do interview questions**

- #7 Invert Binary Tree (Easy)
- #8 Merge Two Binary Trees (Easy)
- #10 Delete Nodes And Return Forest (Medium)

**Common mistakes**

- Forgetting the null base case
- Modifying the tree while still using the old child pointer
- Returning the wrong node after pruning

**Recommended solving order:** #7 → #8 → #11 → #10 → #9 → #12 → #13. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-3"></a>
## Topic 3: Recursive Tree Traversals

*Tier: Interview-essential · 7 problems*

**Concepts to learn**

- Preorder (root, left, right), inorder (left, root, right), postorder (left, right, root)
- How the call stack behaves
- Inorder of a BST is sorted
- Recursion depth can reach n on a skewed tree

**Important patterns:** DFS recursion

**Easy problems**

- [ ] #14 · LeetCode 144 — [Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) — Easy · Must Do
- [ ] #15 · LeetCode 94 — [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) — Easy · Must Do
- [ ] #16 · LeetCode 145 — [Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/) — Easy · Must Do
- [ ] #17 · LeetCode 872 — [Leaf-Similar Trees](https://leetcode.com/problems/leaf-similar-trees/) — Easy · Important

**Medium problems**

- [ ] #18 · LeetCode 1305 — [All Elements in Two Binary Search Trees](https://leetcode.com/problems/all-elements-in-two-binary-search-trees/) — Medium · Important
- [ ] #19 · LeetCode 971 — [Flip Binary Tree To Match Preorder Traversal](https://leetcode.com/problems/flip-binary-tree-to-match-preorder-traversal/) — Medium · Important
- [ ] #20 · LeetCode 988 — [Smallest String Starting From Leaf](https://leetcode.com/problems/smallest-string-starting-from-leaf/) — Medium · Important

**Hard problems**

- _None selected for this topic._

**Must-do interview questions**

- #14 Binary Tree Preorder Traversal (Easy)
- #15 Binary Tree Inorder Traversal (Easy)
- #16 Binary Tree Postorder Traversal (Easy)

**Common mistakes**

- Mixing the order of the three lines
- Using a global list without resetting it
- Not handling an empty tree

**Recommended solving order:** #14 → #15 → #16 → #17 → #18 → #19 → #20. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-4"></a>
## Topic 4: Iterative Tree Traversals

*Tier: Interview-essential · 4 problems*

**Concepts to learn**

- Explicit stack for each order
- Inorder: push left spine, pop, go right
- Postorder with two stacks or a last-visited pointer
- When to prefer iterative (deep trees, controlled iteration)

**Important patterns:** DFS iterative

**Easy problems**

- [ ] #23 · LeetCode 783 — [Minimum Distance Between BST Nodes](https://leetcode.com/problems/minimum-distance-between-bst-nodes/) — Easy · Important

**Medium problems**

- [ ] #21 · LeetCode 173 — [Binary Search Tree Iterator](https://leetcode.com/problems/binary-search-tree-iterator/) — Medium · Must Do
- [ ] #22 · LeetCode 331 — [Verify Preorder Serialization of a Binary Tree](https://leetcode.com/problems/verify-preorder-serialization-of-a-binary-tree/) — Medium · Important
- [ ] #24 · LeetCode 1038 — [Binary Search Tree to Greater Sum Tree](https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/) — Medium · Important

**Hard problems**

- _None selected for this topic._

**Must-do interview questions**

- #21 Binary Search Tree Iterator (Medium)

**Common mistakes**

- Pushing children in the wrong order
- Infinite loops from not clearing the current pointer
- Breaking the postorder last-visited logic

**Recommended solving order:** #23 → #21 → #22 → #24. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #14 Binary Tree Preorder Traversal; #15 Binary Tree Inorder Traversal; #16 Binary Tree Postorder Traversal; #76 Minimum Absolute Difference in BST; #90 Kth Smallest Element in a BST

<a id="topic-5"></a>
## Topic 5: Level Order Traversal (BFS)

*Tier: Interview-essential · 15 problems*

**Concepts to learn**

- Queue-based BFS
- Process one level at a time using the queue size
- Tracking level, index, or direction
- Next-pointer tricks for O(1) space

**Important patterns:** BFS / Queue

**Easy problems**

- [ ] #28 · LeetCode 637 — [Average of Levels in Binary Tree](https://leetcode.com/problems/average-of-levels-in-binary-tree/) — Easy · Must Do

**Medium problems**

- [ ] #25 · LeetCode 102 — [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) — Medium · Must Do
- [ ] #26 · LeetCode 107 — [Binary Tree Level Order Traversal II](https://leetcode.com/problems/binary-tree-level-order-traversal-ii/) — Medium · Important
- [ ] #27 · LeetCode 515 — [Find Largest Value in Each Tree Row](https://leetcode.com/problems/find-largest-value-in-each-tree-row/) — Medium · Important
- [ ] #29 · LeetCode 1302 — [Deepest Leaves Sum](https://leetcode.com/problems/deepest-leaves-sum/) — Medium · Important
- [ ] #30 · LeetCode 513 — [Find Bottom Left Tree Value](https://leetcode.com/problems/find-bottom-left-tree-value/) — Medium · Must Do
- [ ] #31 · LeetCode 116 — [Populating Next Right Pointers in Each Node](https://leetcode.com/problems/populating-next-right-pointers-in-each-node/) — Medium · Must Do
- [ ] #32 · LeetCode 117 — [Populating Next Right Pointers in Each Node II](https://leetcode.com/problems/populating-next-right-pointers-in-each-node-ii/) — Medium · Important
- [ ] #33 · LeetCode 662 — [Maximum Width of Binary Tree](https://leetcode.com/problems/maximum-width-of-binary-tree/) — Medium · Must Do
- [ ] #34 · LeetCode 1161 — [Maximum Level Sum of a Binary Tree](https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/) — Medium · Important
- [ ] #35 · LeetCode 2415 — [Reverse Odd Levels of Binary Tree](https://leetcode.com/problems/reverse-odd-levels-of-binary-tree/) — Medium · Important
- [ ] #36 · LeetCode 1609 — [Even Odd Tree](https://leetcode.com/problems/even-odd-tree/) — Medium · Important
- [ ] #37 · LeetCode 2471 — [Minimum Number of Operations to Sort a Binary Tree by Level](https://leetcode.com/problems/minimum-number-of-operations-to-sort-a-binary-tree-by-level/) — Medium · Important
- [ ] #38 · LeetCode 2641 — [Cousins in Binary Tree II](https://leetcode.com/problems/cousins-in-binary-tree-ii/) — Medium · Important
- [ ] #39 · LeetCode 2583 — [Kth Largest Sum in a Binary Tree](https://leetcode.com/problems/kth-largest-sum-in-a-binary-tree/) — Medium · Important

**Hard problems**

- _None selected for this topic._

**Must-do interview questions**

- #25 Binary Tree Level Order Traversal (Medium)
- #28 Average of Levels in Binary Tree (Easy)
- #30 Find Bottom Left Tree Value (Medium)
- #31 Populating Next Right Pointers in Each Node (Medium)
- #33 Maximum Width of Binary Tree (Medium)

**Common mistakes**

- Reading queue.size() inside the loop condition after pushing
- Forgetting to check null children
- Using a list for popping from the front (slow)

**Recommended solving order:** #28 → #25 → #30 → #31 → #33 → #26 → #27 → #29 → #32 → #34 → #35 → #36 → #37 → #38 → #39. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-6"></a>
## Topic 6: Height, Depth, Diameter and Balanced Trees

*Tier: Interview-essential · 10 problems*

**Concepts to learn**

- Height with 1 + max(left, right)
- Balanced check in O(n) by returning a sentinel
- Diameter = best left height + right height at a node
- Min depth needs leaf check
- Heights and subtree values via post-order

**Important patterns:** Bottom-up recursion (post-order)

**Easy problems**

- [ ] #40 · LeetCode 104 — [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) — Easy · Must Do
- [ ] #41 · LeetCode 111 — [Minimum Depth of Binary Tree](https://leetcode.com/problems/minimum-depth-of-binary-tree/) — Easy · Must Do
- [ ] #42 · LeetCode 110 — [Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) — Easy · Must Do
- [ ] #43 · LeetCode 543 — [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) — Easy · Must Do
- [ ] #48 · LeetCode 563 — [Binary Tree Tilt](https://leetcode.com/problems/binary-tree-tilt/) — Easy · Important

**Medium problems**

- [ ] #44 · LeetCode 1026 — [Maximum Difference Between Node and Ancestor](https://leetcode.com/problems/maximum-difference-between-node-and-ancestor/) — Medium · Must Do
- [ ] #45 · LeetCode 1339 — [Maximum Product of Splitted Binary Tree](https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/) — Medium · Important
- [ ] #46 · LeetCode 865 — [Smallest Subtree with all the Deepest Nodes](https://leetcode.com/problems/smallest-subtree-with-all-the-deepest-nodes/) — Medium · Important
- [ ] #47 · LeetCode 508 — [Most Frequent Subtree Sum](https://leetcode.com/problems/most-frequent-subtree-sum/) — Medium · Important

**Hard problems**

- [ ] #49 · LeetCode 2458 — [Height of Binary Tree After Subtree Removal Queries](https://leetcode.com/problems/height-of-binary-tree-after-subtree-removal-queries/) — Hard · Important

**Must-do interview questions**

- #40 Maximum Depth of Binary Tree (Easy)
- #41 Minimum Depth of Binary Tree (Easy)
- #42 Balanced Binary Tree (Easy)
- #43 Diameter of Binary Tree (Easy)
- #44 Maximum Difference Between Node and Ancestor (Medium)

**Common mistakes**

- Calling height again at every node (O(n^2))
- Treating a null child as a leaf for min depth
- Measuring diameter in nodes instead of edges

**Recommended solving order:** #40 → #41 → #42 → #43 → #48 → #44 → #45 → #46 → #47 → #49. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #74 Lowest Common Ancestor of Deepest Leaves

<a id="topic-7"></a>
## Topic 7: Binary Tree Views (Left, Right, Top, Bottom)

*Tier: Interview-essential · 4 problems*

**Concepts to learn**

- Left/right view from level order
- Top/bottom view with horizontal distance (hd)
- DFS version: visit right first and track depth
- Tie rules when nodes share the same (row, column)

**Important patterns:** BFS with coordinates, or DFS with depth

**Easy problems**

- [ ] #51 · GFG — [Left View of Binary Tree](https://www.geeksforgeeks.org/problems/left-view-of-binary-tree/1) — Easy · Important

**Medium problems**

- [ ] #50 · LeetCode 199 — [Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) — Medium · Must Do
- [ ] #52 · GFG — [Top View of Binary Tree](https://www.geeksforgeeks.org/problems/top-view-of-binary-tree/1) — Medium · Important
- [ ] #53 · GFG — [Bottom View of Binary Tree](https://www.geeksforgeeks.org/problems/bottom-view-of-binary-tree/1) — Medium · Important

**Hard problems**

- _None selected for this topic._

**Must-do interview questions**

- #50 Binary Tree Right Side View (Medium)

**Common mistakes**

- Using DFS order for top/bottom view (BFS is required)
- Not tracking hd for each node
- Dropping nodes at equal depth and hd

**Recommended solving order:** #51 → #50 → #52 → #53. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-8"></a>
## Topic 8: Vertical, Boundary and Zigzag Traversals

*Tier: Interview-essential · 5 problems*

**Concepts to learn**

- Vertical order with (column, row, value) sorting
- Boundary = left boundary + leaves + right boundary (reversed)
- Zigzag by flipping direction per level
- Diagonal traversal

**Important patterns:** BFS + hashmap, DFS + sorting

**Easy problems**

- _None selected for this topic._

**Medium problems**

- [ ] #54 · LeetCode 103 — [Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) — Medium · Must Do
- [ ] #56 · GFG — [Boundary Traversal of binary tree](https://www.geeksforgeeks.org/problems/boundary-traversal-of-binary-tree/1) — Medium · Important
- [ ] #57 · GFG — [Vertical Traversal of Binary Tree](https://www.geeksforgeeks.org/problems/vertical-traversal-of-binary-tree/1) — Medium · Important
- [ ] #58 · GFG — [Diagonal Traversal of Binary Tree](https://www.geeksforgeeks.org/problems/diagonal-traversal-of-binary-tree/1) — Medium · Important

**Hard problems**

- [ ] #55 · LeetCode 987 — [Vertical Order Traversal of a Binary Tree](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/) — Hard · Must Do

**Must-do interview questions**

- #54 Binary Tree Zigzag Level Order Traversal (Medium)
- #55 Vertical Order Traversal of a Binary Tree (Hard)

**Common mistakes**

- Duplicating corner nodes in boundary traversal
- Forgetting tie-breaks by value
- Reversing the wrong half

**Recommended solving order:** #54 → #56 → #57 → #58 → #55. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-9"></a>
## Topic 9: Root-to-Leaf and Path Sum Problems

*Tier: Interview-essential · 12 problems*

**Concepts to learn**

- Subtract-as-you-go path sums
- Backtracking: push on entry, pop on exit
- Prefix sum + hashmap along the current path (any downward path)
- Leaf check: both children null

**Important patterns:** DFS + backtracking, prefix sum on paths

**Easy problems**

- [ ] #59 · LeetCode 112 — [Path Sum](https://leetcode.com/problems/path-sum/) — Easy · Must Do
- [ ] #62 · LeetCode 257 — [Binary Tree Paths](https://leetcode.com/problems/binary-tree-paths/) — Easy · Must Do
- [ ] #64 · LeetCode 1022 — [Sum of Root To Leaf Binary Numbers](https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/) — Easy · Important

**Medium problems**

- [ ] #60 · LeetCode 113 — [Path Sum II](https://leetcode.com/problems/path-sum-ii/) — Medium · Must Do
- [ ] #61 · LeetCode 437 — [Path Sum III](https://leetcode.com/problems/path-sum-iii/) — Medium · Must Do
- [ ] #63 · LeetCode 129 — [Sum Root to Leaf Numbers](https://leetcode.com/problems/sum-root-to-leaf-numbers/) — Medium · Must Do
- [ ] #65 · LeetCode 1457 — [Pseudo-Palindromic Paths in a Binary Tree](https://leetcode.com/problems/pseudo-palindromic-paths-in-a-binary-tree/) — Medium · Important
- [ ] #66 · LeetCode 1430 — [Check If a String Is a Valid Sequence from Root to Leaves Path in a Binary Tree](https://leetcode.com/problems/check-if-a-string-is-a-valid-sequence-from-root-to-leaves-path-in-a-binary-tree/) — Medium · Important
- [ ] #67 · LeetCode 1372 — [Longest ZigZag Path in a Binary Tree](https://leetcode.com/problems/longest-zigzag-path-in-a-binary-tree/) — Medium · Important
- [ ] #68 · LeetCode 1080 — [Insufficient Nodes in Root to Leaf Paths](https://leetcode.com/problems/insufficient-nodes-in-root-to-leaf-paths/) — Medium · Important
- [ ] #69 · LeetCode 1367 — [Linked List in Binary Tree](https://leetcode.com/problems/linked-list-in-binary-tree/) — Medium · Important

**Hard problems**

- [ ] #70 · LeetCode 1766 — [Tree of Coprimes](https://leetcode.com/problems/tree-of-coprimes/) — Hard · Important

**Must-do interview questions**

- #59 Path Sum (Easy)
- #60 Path Sum II (Medium)
- #61 Path Sum III (Medium)
- #62 Binary Tree Paths (Easy)
- #63 Sum Root to Leaf Numbers (Medium)

**Common mistakes**

- Not undoing changes in the hashmap or path list
- Checking the sum at non-leaf nodes
- Copying lists unnecessarily and blowing the time

**Recommended solving order:** #59 → #62 → #64 → #60 → #61 → #63 → #65 → #66 → #67 → #68 → #69 → #70. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-10"></a>
## Topic 10: Lowest Common Ancestor (LCA)

*Tier: Interview-essential · 4 problems*

**Concepts to learn**

- LCA in a binary tree with one DFS
- LCA in a BST using order
- Path-to-root method and parent pointers
- Why returning the node when found works

**Important patterns:** DFS recursion, BST property

**Easy problems**

- _None selected for this topic._

**Medium problems**

- [ ] #71 · LeetCode 236 — [Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) — Medium · Must Do
- [ ] #72 · LeetCode 235 — [Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) — Medium · Must Do
- [ ] #73 · LeetCode 2096 — [Step-By-Step Directions From a Binary Tree Node to Another](https://leetcode.com/problems/step-by-step-directions-from-a-binary-tree-node-to-another/) — Medium · Important
- [ ] #74 · LeetCode 1123 — [Lowest Common Ancestor of Deepest Leaves](https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/) — Medium · Must Do

**Hard problems**

- _None selected for this topic._

**Must-do interview questions**

- #71 Lowest Common Ancestor of a Binary Tree (Medium)
- #72 Lowest Common Ancestor of a Binary Search Tree (Medium)
- #74 Lowest Common Ancestor of Deepest Leaves (Medium)

**Common mistakes**

- Assuming both nodes exist (read the statement)
- Using BST logic on a normal binary tree
- Returning too early when p is an ancestor of q

**Recommended solving order:** #71 → #72 → #74 → #73. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #205 Company Queries II; #211 Distance Queries; #238 Minimize the Total Price of the Trips

<a id="topic-11"></a>
## Topic 11: Binary Search Trees (BST)

*Tier: Interview-essential · 9 problems*

**Concepts to learn**

- BST invariant: left < node < right (all of the subtree)
- Inorder = sorted order
- Balanced BST from sorted data
- Counting BST shapes with Catalan numbers

**Important patterns:** BST properties

**Easy problems**

- [ ] #75 · LeetCode 938 — [Range Sum of BST](https://leetcode.com/problems/range-sum-of-bst/) — Easy · Important
- [ ] #76 · LeetCode 530 — [Minimum Absolute Difference in BST](https://leetcode.com/problems/minimum-absolute-difference-in-bst/) — Easy · Important
- [ ] #77 · LeetCode 108 — [Convert Sorted Array to Binary Search Tree](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) — Easy · Must Do

**Medium problems**

- [ ] #78 · LeetCode 109 — [Convert Sorted List to Binary Search Tree](https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/) — Medium · Important
- [ ] #79 · LeetCode 1382 — [Balance a Binary Search Tree](https://leetcode.com/problems/balance-a-binary-search-tree/) — Medium · Important
- [ ] #80 · LeetCode 96 — [Unique Binary Search Trees](https://leetcode.com/problems/unique-binary-search-trees/) — Medium · Important
- [ ] #81 · LeetCode 95 — [Unique Binary Search Trees II](https://leetcode.com/problems/unique-binary-search-trees-ii/) — Medium · Important
- [ ] #82 · LeetCode 2476 — [Closest Nodes Queries in a Binary Search Tree](https://leetcode.com/problems/closest-nodes-queries-in-a-binary-search-tree/) — Medium · Important

**Hard problems**

- [ ] #83 · LeetCode 1932 — [Merge BSTs to Create Single BST](https://leetcode.com/problems/merge-bsts-to-create-single-bst/) — Hard · Important

**Must-do interview questions**

- #77 Convert Sorted Array to Binary Search Tree (Easy)

**Common mistakes**

- Checking only parent vs child
- Handling duplicates when the statement allows them
- Building an unbalanced tree from sorted input

**Recommended solving order:** #77 → #75 → #76 → #78 → #79 → #80 → #81 → #82 → #83. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #202 Find Mode in Binary Search Tree

<a id="topic-12"></a>
## Topic 12: BST Search, Insert, Delete and Validation

*Tier: Interview-essential · 6 problems*

**Concepts to learn**

- Search, insert, delete in O(h)
- Delete: leaf, one child, two children
- Validate with (low, high) bounds
- Trimming with range logic

**Important patterns:** BST properties, top-down bounds

**Easy problems**

- [ ] #84 · LeetCode 700 — [Search in a Binary Search Tree](https://leetcode.com/problems/search-in-a-binary-search-tree/) — Easy · Must Do

**Medium problems**

- [ ] #85 · LeetCode 701 — [Insert into a Binary Search Tree](https://leetcode.com/problems/insert-into-a-binary-search-tree/) — Medium · Must Do
- [ ] #86 · LeetCode 450 — [Delete Node in a BST](https://leetcode.com/problems/delete-node-in-a-bst/) — Medium · Must Do
- [ ] #87 · LeetCode 98 — [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) — Medium · Must Do
- [ ] #88 · LeetCode 669 — [Trim a Binary Search Tree](https://leetcode.com/problems/trim-a-binary-search-tree/) — Medium · Must Do

**Hard problems**

- [ ] #89 · LeetCode 1569 — [Number of Ways to Reorder Array to Get Same BST](https://leetcode.com/problems/number-of-ways-to-reorder-array-to-get-same-bst/) — Hard · Important

**Must-do interview questions**

- #84 Search in a Binary Search Tree (Easy)
- #85 Insert into a Binary Search Tree (Medium)
- #86 Delete Node in a BST (Medium)
- #87 Validate Binary Search Tree (Medium)
- #88 Trim a Binary Search Tree (Medium)

**Common mistakes**

- Using int min/max as bounds (use None or long)
- Forgetting to return the new root in recursion
- Deleting without reconnecting subtrees

**Recommended solving order:** #84 → #85 → #86 → #87 → #88 → #89. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #201 Recover Binary Search Tree

<a id="topic-13"></a>
## Topic 13: Kth Smallest/Largest and BST Iterators

*Tier: Interview-essential · 4 problems*

**Concepts to learn**

- Kth smallest via inorder
- BST iterator with a stack of left spine
- Reverse inorder for largest values
- Augmented BST with subtree sizes for repeated queries

**Important patterns:** BST + iterative inorder

**Easy problems**

- [ ] #91 · LeetCode 653 — [Two Sum IV - Input is a BST](https://leetcode.com/problems/two-sum-iv-input-is-a-bst/) — Easy · Must Do
- [ ] #93 · GFG — [Kth largest element in BST](https://www.geeksforgeeks.org/problems/kth-largest-element-in-bst/1) — Easy · Important

**Medium problems**

- [ ] #90 · LeetCode 230 — [Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) — Medium · Must Do
- [ ] #92 · LeetCode 538 — [Convert BST to Greater Tree](https://leetcode.com/problems/convert-bst-to-greater-tree/) — Medium · Must Do

**Hard problems**

- _None selected for this topic._

**Must-do interview questions**

- #90 Kth Smallest Element in a BST (Medium)
- #91 Two Sum IV - Input is a BST (Easy)
- #92 Convert BST to Greater Tree (Medium)

**Common mistakes**

- Off-by-one in k
- Not stopping early
- Rebuilding the whole inorder list for each query

**Recommended solving order:** #91 → #93 → #90 → #92. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #21 Binary Search Tree Iterator; #24 Binary Search Tree to Greater Sum Tree

<a id="topic-14"></a>
## Topic 14: Constructing Trees from Traversals

*Tier: Interview-essential · 9 problems*

**Concepts to learn**

- Root from preorder/postorder, split from inorder
- Hashmap for inorder index (O(n))
- Why preorder + postorder is not unique
- Bounds-based BST construction

**Important patterns:** Tree construction

**Easy problems**

- _None selected for this topic._

**Medium problems**

- [ ] #94 · LeetCode 105 — [Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) — Medium · Must Do
- [ ] #95 · LeetCode 106 — [Construct Binary Tree from Inorder and Postorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) — Medium · Must Do
- [ ] #96 · LeetCode 889 — [Construct Binary Tree from Preorder and Postorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-postorder-traversal/) — Medium · Important
- [ ] #97 · LeetCode 1008 — [Construct Binary Search Tree from Preorder Traversal](https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/) — Medium · Must Do
- [ ] #98 · LeetCode 654 — [Maximum Binary Tree](https://leetcode.com/problems/maximum-binary-tree/) — Medium · Must Do
- [ ] #100 · LeetCode 2196 — [Create Binary Tree From Descriptions](https://leetcode.com/problems/create-binary-tree-from-descriptions/) — Medium · Important
- [ ] #101 · LeetCode 998 — [Maximum Binary Tree II](https://leetcode.com/problems/maximum-binary-tree-ii/) — Medium · Important
- [ ] #102 · LeetCode 894 — [All Possible Full Binary Trees](https://leetcode.com/problems/all-possible-full-binary-trees/) — Medium · Important

**Hard problems**

- [ ] #99 · LeetCode 1028 — [Recover a Tree From Preorder Traversal](https://leetcode.com/problems/recover-a-tree-from-preorder-traversal/) — Hard · Important

**Must-do interview questions**

- #94 Construct Binary Tree from Preorder and Inorder Traversal (Medium)
- #95 Construct Binary Tree from Inorder and Postorder Traversal (Medium)
- #97 Construct Binary Search Tree from Preorder Traversal (Medium)
- #98 Maximum Binary Tree (Medium)

**Common mistakes**

- Building left before right with postorder
- Using list slicing (O(n^2))
- Wrong index math for subtree sizes

**Recommended solving order:** #94 → #95 → #97 → #98 → #96 → #100 → #101 → #102 → #99. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-15"></a>
## Topic 15: Symmetric, Identical and Subtree Problems

*Tier: Interview-essential · 5 problems*

**Concepts to learn**

- Two-tree recursion
- Mirror comparisons for symmetry
- Subtree check via isSame or serialization
- Hashing subtrees to find duplicates

**Important patterns:** DFS on two trees, serialization / hashing

**Easy problems**

- [ ] #103 · LeetCode 100 — [Same Tree](https://leetcode.com/problems/same-tree/) — Easy · Must Do
- [ ] #104 · LeetCode 101 — [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) — Easy · Must Do
- [ ] #105 · LeetCode 572 — [Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) — Easy · Must Do

**Medium problems**

- [ ] #106 · LeetCode 652 — [Find Duplicate Subtrees](https://leetcode.com/problems/find-duplicate-subtrees/) — Medium · Must Do
- [ ] #107 · LeetCode 951 — [Flip Equivalent Binary Trees](https://leetcode.com/problems/flip-equivalent-binary-trees/) — Medium · Important

**Hard problems**

- _None selected for this topic._

**Must-do interview questions**

- #103 Same Tree (Easy)
- #104 Symmetric Tree (Easy)
- #105 Subtree of Another Tree (Easy)
- #106 Find Duplicate Subtrees (Medium)

**Common mistakes**

- Comparing only values and not structure
- Serialization without null markers or separators
- Quadratic subtree checks when hashing would do

**Recommended solving order:** #103 → #104 → #105 → #106 → #107. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #244 Delete Duplicate Folders in System

<a id="topic-16"></a>
## Topic 16: Tree Serialization and Deserialization

*Tier: Interview-essential · 4 problems*

**Concepts to learn**

- Preorder with null markers
- Level order serialization
- BST serialization with preorder only
- Parsing with an iterator or index

**Important patterns:** DFS / BFS encoding and decoding

**Easy problems**

- [ ] #110 · LeetCode 606 — [Construct String from Binary Tree](https://leetcode.com/problems/construct-string-from-binary-tree/) — Easy · Important

**Medium problems**

- [ ] #109 · LeetCode 449 — [Serialize and Deserialize BST](https://leetcode.com/problems/serialize-and-deserialize-bst/) — Medium · Must Do
- [ ] #111 · LeetCode 1261 — [Find Elements in a Contaminated Binary Tree](https://leetcode.com/problems/find-elements-in-a-contaminated-binary-tree/) — Medium · Important

**Hard problems**

- [ ] #108 · LeetCode 297 — [Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) — Hard · Must Do

**Must-do interview questions**

- #108 Serialize and Deserialize Binary Tree (Hard)
- #109 Serialize and Deserialize BST (Medium)

**Common mistakes**

- Missing a delimiter between numbers
- Negative numbers breaking the parser
- Index not shared across recursive calls

**Recommended solving order:** #110 → #109 → #111 → #108. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #22 Verify Preorder Serialization of a Binary Tree

<a id="topic-17"></a>
## Topic 17: Tree Flattening and Tree Transformations

*Tier: Interview-essential · 4 problems*

**Concepts to learn**

- Flatten using reverse postorder or Morris idea
- Tree to linked list / DLL
- Rewire pointers carefully
- Adding or changing levels

**Important patterns:** Tree flattening

**Easy problems**

- [ ] #113 · LeetCode 897 — [Increasing Order Search Tree](https://leetcode.com/problems/increasing-order-search-tree/) — Easy · Important

**Medium problems**

- [ ] #112 · LeetCode 114 — [Flatten Binary Tree to Linked List](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) — Medium · Must Do
- [ ] #114 · LeetCode 623 — [Add One Row to Tree](https://leetcode.com/problems/add-one-row-to-tree/) — Medium · Important

**Hard problems**

- [ ] #115 · GFG — [Binary Tree to DLL](https://www.geeksforgeeks.org/problems/binary-tree-to-dll/1) — Hard · Important

**Must-do interview questions**

- #112 Flatten Binary Tree to Linked List (Medium)

**Common mistakes**

- Losing the right child before saving it
- Not setting left = null
- Forgetting the head/tail in a DLL

**Recommended solving order:** #113 → #112 → #114 → #115. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-18"></a>
## Topic 18: Maximum Path Sum and Tree DP

*Tier: Interview-essential · 8 problems*

**Concepts to learn**

- Return the best downward path, update the answer with the bent path
- Pick/skip states (House Robber III)
- Return tuples from each subtree
- Negative values: clamp to 0 when needed

**Important patterns:** Bottom-up tree DP

**Easy problems**

- _None selected for this topic._

**Medium problems**

- [ ] #117 · LeetCode 687 — [Longest Univalue Path](https://leetcode.com/problems/longest-univalue-path/) — Medium · Must Do
- [ ] #118 · LeetCode 337 — [House Robber III](https://leetcode.com/problems/house-robber-iii/) — Medium · Must Do
- [ ] #120 · LeetCode 979 — [Distribute Coins in Binary Tree](https://leetcode.com/problems/distribute-coins-in-binary-tree/) — Medium · Must Do
- [ ] #123 · GFG — [Largest BST](https://www.geeksforgeeks.org/problems/largest-bst/1) — Medium · Important

**Hard problems**

- [ ] #116 · LeetCode 124 — [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) — Hard · Must Do
- [ ] #119 · LeetCode 968 — [Binary Tree Cameras](https://leetcode.com/problems/binary-tree-cameras/) — Hard · Must Do
- [ ] #121 · LeetCode 1373 — [Maximum Sum BST in Binary Tree](https://leetcode.com/problems/maximum-sum-bst-in-binary-tree/) — Hard · Must Do
- [ ] #122 · LeetCode 2246 — [Longest Path With Different Adjacent Characters](https://leetcode.com/problems/longest-path-with-different-adjacent-characters/) — Hard · Important

**Must-do interview questions**

- #116 Binary Tree Maximum Path Sum (Hard)
- #117 Longest Univalue Path (Medium)
- #118 House Robber III (Medium)
- #119 Binary Tree Cameras (Hard)
- #120 Distribute Coins in Binary Tree (Medium)
- #121 Maximum Sum BST in Binary Tree (Hard)

**Common mistakes**

- Returning the bent path to the parent
- Initializing the answer to 0 when all values are negative
- Mixing global and returned values

**Recommended solving order:** #117 → #118 → #120 → #123 → #116 → #119 → #121 → #122. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #43 Diameter of Binary Tree

<a id="topic-19"></a>
## Topic 19: Advanced Tree Recursion and Rerooting DP

*Tier: Good to know · 7 problems*

**Concepts to learn**

- Two-pass DFS: subtree values, then parent contribution
- Rerooting formula: answer(child) from answer(parent)
- Subtree sizes and sums
- Handling edge cases for leaves and the root

**Important patterns:** Rerooting DP, two DFS passes

**Easy problems**

- _None selected for this topic._

**Medium problems**

- [ ] #128 · CSES 1132 — [Tree Distances](https://cses.fi/problemset/task/1132) — Medium · Important

**Hard problems**

- [ ] #124 · LeetCode 834 — [Sum of Distances in Tree](https://leetcode.com/problems/sum-of-distances-in-tree/) — Hard · Advanced
- [ ] #125 · LeetCode 2538 — [Difference Between Maximum and Minimum Price Sum](https://leetcode.com/problems/difference-between-maximum-and-minimum-price-sum/) — Hard · Advanced
- [ ] #126 · LeetCode 2581 — [Count Number of Possible Root Nodes](https://leetcode.com/problems/count-number-of-possible-root-nodes/) — Hard · Advanced
- [ ] #127 · LeetCode 2858 — [Minimum Edge Reversals So Every Node Is Reachable](https://leetcode.com/problems/minimum-edge-reversals-so-every-node-is-reachable/) — Hard · Advanced
- [ ] #129 · Codeforces 1092F — [Tree with Maximum Cost](https://codeforces.com/problemset/problem/1092/F) — Hard · Advanced
- [ ] #130 · Codeforces 1187E — [Tree Painting](https://codeforces.com/problemset/problem/1187/E) — Hard · Advanced

**Must-do interview questions**

- _No Top-75 problem lives here. Do the Easy/Medium problems above, then use this topic as a bonus._

**Common mistakes**

- Recursion limit on n = 2e5 (use iterative or raise the limit)
- Wrong remove/add of the child's contribution
- Not handling n = 1

**Recommended solving order:** #128 → #124 → #125 → #126 → #127 → #129 → #130. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-20"></a>
## Topic 20: Complete Binary Trees and Counting Nodes

*Tier: Interview-essential · 6 problems*

**Concepts to learn**

- Complete tree = all levels full except possibly the last, filled left to right
- Perfect subtree count: 2^h - 1
- Heap indexing: parent i/2, children 2i, 2i+1
- Counting in O(log^2 n)

**Important patterns:** Binary search on tree, BFS

**Easy problems**

- [ ] #131 · LeetCode 222 — [Count Complete Tree Nodes](https://leetcode.com/problems/count-complete-tree-nodes/) — Easy · Must Do

**Medium problems**

- [ ] #132 · LeetCode 958 — [Check Completeness of a Binary Tree](https://leetcode.com/problems/check-completeness-of-a-binary-tree/) — Medium · Must Do
- [ ] #133 · LeetCode 919 — [Complete Binary Tree Inserter](https://leetcode.com/problems/complete-binary-tree-inserter/) — Medium · Important
- [ ] #134 · LeetCode 1104 — [Path In Zigzag Labelled Binary Tree](https://leetcode.com/problems/path-in-zigzag-labelled-binary-tree/) — Medium · Important
- [ ] #135 · LeetCode 1361 — [Validate Binary Tree Nodes](https://leetcode.com/problems/validate-binary-tree-nodes/) — Medium · Important

**Hard problems**

- [ ] #136 · LeetCode 2509 — [Cycle Length Queries in a Tree](https://leetcode.com/problems/cycle-length-queries-in-a-tree/) — Hard · Important

**Must-do interview questions**

- #131 Count Complete Tree Nodes (Easy)
- #132 Check Completeness of a Binary Tree (Medium)

**Common mistakes**

- Counting every node (O(n)) when O(log^2 n) is expected
- Computing heights wrongly with null
- Missing the null-after-non-null rule in completeness

**Recommended solving order:** #131 → #132 → #133 → #134 → #135 → #136. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-21"></a>
## Topic 21: N-ary Trees

*Tier: Interview-essential · 8 problems*

**Concepts to learn**

- Children as a list
- Preorder/postorder/level order for N-ary trees
- Building from parent arrays
- Quad-trees as a 4-ary tree

**Important patterns:** DFS/BFS over children lists

**Easy problems**

- [ ] #137 · LeetCode 589 — [N-ary Tree Preorder Traversal](https://leetcode.com/problems/n-ary-tree-preorder-traversal/) — Easy · Important
- [ ] #138 · LeetCode 590 — [N-ary Tree Postorder Traversal](https://leetcode.com/problems/n-ary-tree-postorder-traversal/) — Easy · Important
- [ ] #139 · LeetCode 559 — [Maximum Depth of N-ary Tree](https://leetcode.com/problems/maximum-depth-of-n-ary-tree/) — Easy · Must Do

**Medium problems**

- [ ] #140 · LeetCode 429 — [N-ary Tree Level Order Traversal](https://leetcode.com/problems/n-ary-tree-level-order-traversal/) — Medium · Must Do
- [ ] #141 · LeetCode 1376 — [Time Needed to Inform All Employees](https://leetcode.com/problems/time-needed-to-inform-all-employees/) — Medium · Important
- [ ] #142 · LeetCode 690 — [Employee Importance](https://leetcode.com/problems/employee-importance/) — Medium · Important
- [ ] #143 · LeetCode 427 — [Construct Quad Tree](https://leetcode.com/problems/construct-quad-tree/) — Medium · Important
- [ ] #144 · LeetCode 1600 — [Throne Inheritance](https://leetcode.com/problems/throne-inheritance/) — Medium · Important

**Hard problems**

- _None selected for this topic._

**Must-do interview questions**

- #139 Maximum Depth of N-ary Tree (Easy)
- #140 N-ary Tree Level Order Traversal (Medium)

**Common mistakes**

- Treating it like a binary tree
- Not building the child lists correctly from the manager array
- Recursion depth on skewed trees

**Recommended solving order:** #139 → #137 → #138 → #140 → #141 → #142 → #143 → #144. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-22"></a>
## Topic 22: Trie (Prefix Trees)

*Tier: Interview-essential · 15 problems*

**Concepts to learn**

- Node = children map + end flag
- Insert / search / startsWith in O(L)
- Wildcard DFS
- Bitwise trie for XOR problems
- Trie + backtracking on grids

**Important patterns:** Trie operations

**Easy problems**

- [ ] #148 · LeetCode 14 — [Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) — Easy · Important

**Medium problems**

- [ ] #145 · LeetCode 208 — [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) — Medium · Must Do
- [ ] #146 · LeetCode 211 — [Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) — Medium · Must Do
- [ ] #149 · LeetCode 648 — [Replace Words](https://leetcode.com/problems/replace-words/) — Medium · Must Do
- [ ] #150 · LeetCode 677 — [Map Sum Pairs](https://leetcode.com/problems/map-sum-pairs/) — Medium · Important
- [ ] #151 · LeetCode 1268 — [Search Suggestions System](https://leetcode.com/problems/search-suggestions-system/) — Medium · Important
- [ ] #152 · LeetCode 720 — [Longest Word in Dictionary](https://leetcode.com/problems/longest-word-in-dictionary/) — Medium · Important
- [ ] #153 · LeetCode 421 — [Maximum XOR of Two Numbers in an Array](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/) — Medium · Must Do
- [ ] #159 · LeetCode 386 — [Lexicographical Numbers](https://leetcode.com/problems/lexicographical-numbers/) — Medium · Important

**Hard problems**

- [ ] #147 · LeetCode 212 — [Word Search II](https://leetcode.com/problems/word-search-ii/) — Hard · Must Do
- [ ] #154 · LeetCode 1707 — [Maximum XOR With an Element From Array](https://leetcode.com/problems/maximum-xor-with-an-element-from-array/) — Hard · Important
- [ ] #155 · LeetCode 745 — [Prefix and Suffix Search](https://leetcode.com/problems/prefix-and-suffix-search/) — Hard · Important
- [ ] #156 · LeetCode 336 — [Palindrome Pairs](https://leetcode.com/problems/palindrome-pairs/) — Hard · Important
- [ ] #157 · LeetCode 1032 — [Stream of Characters](https://leetcode.com/problems/stream-of-characters/) — Hard · Important
- [ ] #158 · LeetCode 2416 — [Sum of Prefix Scores of Strings](https://leetcode.com/problems/sum-of-prefix-scores-of-strings/) — Hard · Important

**Must-do interview questions**

- #145 Implement Trie (Prefix Tree) (Medium)
- #146 Design Add and Search Words Data Structure (Medium)
- #147 Word Search II (Hard)
- #149 Replace Words (Medium)
- #153 Maximum XOR of Two Numbers in an Array (Medium)

**Common mistakes**

- Marking end of word incorrectly
- Memory blowup (use dict or arrays carefully)
- Not pruning in Word Search II

**Recommended solving order:** #148 → #145 → #146 → #149 → #153 → #150 → #151 → #152 → #159 → #147 → #154 → #155 → #156 → #157 → #158. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #244 Delete Duplicate Folders in System

<a id="topic-23"></a>
## Topic 23: Segment Trees

*Tier: Good to know · 11 problems*

**Concepts to learn**

- Build, point update, range query in O(log n)
- Lazy propagation for range updates
- Node merge function (sum, min, max, custom)
- Coordinate compression
- Iterative bottom-up version

**Important patterns:** Segment tree queries

**Easy problems**

- [ ] #160 · LeetCode 303 — [Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/) — Easy · Advanced

**Medium problems**

- [ ] #161 · LeetCode 307 — [Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) — Medium · Must Do
- [ ] #162 · LeetCode 729 — [My Calendar I](https://leetcode.com/problems/my-calendar-i/) — Medium · Advanced
- [ ] #168 · CSES 1649 — [Dynamic Range Minimum Queries](https://cses.fi/problemset/task/1649) — Medium · Advanced
- [ ] #169 · CSES 1651 — [Range Update Queries](https://cses.fi/problemset/task/1651) — Medium · Advanced

**Hard problems**

- [ ] #163 · LeetCode 699 — [Falling Squares](https://leetcode.com/problems/falling-squares/) — Hard · Advanced
- [ ] #164 · LeetCode 218 — [The Skyline Problem](https://leetcode.com/problems/the-skyline-problem/) — Hard · Advanced
- [ ] #165 · LeetCode 732 — [My Calendar III](https://leetcode.com/problems/my-calendar-iii/) — Hard · Advanced
- [ ] #166 · LeetCode 715 — [Range Module](https://leetcode.com/problems/range-module/) — Hard · Advanced
- [ ] #167 · LeetCode 2407 — [Longest Increasing Subsequence II](https://leetcode.com/problems/longest-increasing-subsequence-ii/) — Hard · Advanced
- [ ] #170 · CSES 1190 — [Subarray Sum Queries](https://cses.fi/problemset/task/1190) — Hard · Advanced

**Must-do interview questions**

- #161 Range Sum Query - Mutable (Medium)

**Common mistakes**

- Wrong size (use 4n for recursive)
- Forgetting to push the lazy value
- Merge function that is not associative

**Recommended solving order:** #160 → #161 → #162 → #168 → #169 → #163 → #164 → #165 → #166 → #167 → #170. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #171 Count of Smaller Numbers After Self; #173 Count of Range Sum

<a id="topic-24"></a>
## Topic 24: Fenwick Trees (Binary Indexed Trees)

*Tier: Optional / competitive · 10 problems*

**Concepts to learn**

- Prefix sums with lowbit
- Point update, prefix query in O(log n)
- Range update with point query via difference array
- Counting inversions and pair counts with coordinate compression

**Important patterns:** Fenwick tree

**Easy problems**

- _None selected for this topic._

**Medium problems**

- [ ] #177 · LeetCode 1409 — [Queries on a Permutation With Key](https://leetcode.com/problems/queries-on-a-permutation-with-key/) — Medium · Advanced
- [ ] #178 · LeetCode 406 — [Queue Reconstruction by Height](https://leetcode.com/problems/queue-reconstruction-by-height/) — Medium · Advanced
- [ ] #179 · CSES 1648 — [Dynamic Range Sum Queries](https://cses.fi/problemset/task/1648) — Medium · Advanced

**Hard problems**

- [ ] #171 · LeetCode 315 — [Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) — Hard · Must Do
- [ ] #172 · LeetCode 493 — [Reverse Pairs](https://leetcode.com/problems/reverse-pairs/) — Hard · Advanced
- [ ] #173 · LeetCode 327 — [Count of Range Sum](https://leetcode.com/problems/count-of-range-sum/) — Hard · Advanced
- [ ] #174 · LeetCode 1649 — [Create Sorted Array through Instructions](https://leetcode.com/problems/create-sorted-array-through-instructions/) — Hard · Advanced
- [ ] #175 · LeetCode 2426 — [Number of Pairs Satisfying Inequality](https://leetcode.com/problems/number-of-pairs-satisfying-inequality/) — Hard · Advanced
- [ ] #176 · LeetCode 2179 — [Count Good Triplets in an Array](https://leetcode.com/problems/count-good-triplets-in-an-array/) — Hard · Advanced
- [ ] #180 · CSES 1144 — [Salary Queries](https://cses.fi/problemset/task/1144) — Hard · Advanced

**Must-do interview questions**

- #171 Count of Smaller Numbers After Self (Hard)

**Common mistakes**

- Using 0-based indexes in the BIT
- Not compressing values
- Querying with an index that is too large

**Recommended solving order:** #177 → #178 → #179 → #171 → #172 → #173 → #174 → #175 → #176 → #180. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #161 Range Sum Query - Mutable

<a id="topic-25"></a>
## Topic 25: Heap and Priority Queue Tree Concepts

*Tier: Interview-essential · 13 problems*

**Concepts to learn**

- Binary heap is a complete binary tree stored in an array
- Push/pop in O(log n), heapify in O(n)
- Two-heap median
- Top-K with a size-k heap
- K-way merge

**Important patterns:** Heap / priority queue

**Easy problems**

- [ ] #182 · LeetCode 703 — [Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) — Easy · Important
- [ ] #188 · LeetCode 1046 — [Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) — Easy · Important

**Medium problems**

- [ ] #181 · LeetCode 215 — [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) — Medium · Must Do
- [ ] #184 · LeetCode 347 — [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) — Medium · Must Do
- [ ] #186 · LeetCode 378 — [Kth Smallest Element in a Sorted Matrix](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/) — Medium · Important
- [ ] #187 · LeetCode 973 — [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) — Medium · Must Do
- [ ] #189 · LeetCode 767 — [Reorganize String](https://leetcode.com/problems/reorganize-string/) — Medium · Important
- [ ] #190 · LeetCode 621 — [Task Scheduler](https://leetcode.com/problems/task-scheduler/) — Medium · Important
- [ ] #193 · GFG — [Is Binary Tree Heap](https://www.geeksforgeeks.org/problems/is-binary-tree-heap/1) — Medium · Important

**Hard problems**

- [ ] #183 · LeetCode 295 — [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) — Hard · Must Do
- [ ] #185 · LeetCode 23 — [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) — Hard · Must Do
- [ ] #191 · LeetCode 502 — [IPO](https://leetcode.com/problems/ipo/) — Hard · Important
- [ ] #192 · LeetCode 1383 — [Maximum Performance of a Team](https://leetcode.com/problems/maximum-performance-of-a-team/) — Hard · Important

**Must-do interview questions**

- #181 Kth Largest Element in an Array (Medium)
- #183 Find Median from Data Stream (Hard)
- #184 Top K Frequent Elements (Medium)
- #185 Merge k Sorted Lists (Hard)
- #187 K Closest Points to Origin (Medium)

**Common mistakes**

- Using max-heap semantics in a min-heap language (negate values)
- Heap of size n when size k works
- Forgetting tie-break fields in tuples

**Recommended solving order:** #182 → #188 → #181 → #184 → #187 → #186 → #189 → #190 → #193 → #183 → #185 → #191 → #192. Easy first, then Medium, then Hard; inside each level, Must Do first.

<a id="topic-26"></a>
## Topic 26: AVL Trees and Red-Black Trees

*Tier: Good to know · 7 problems*

**Concepts to learn**

- BST balance and height guarantees
- AVL rotations: LL, RR, LR, RL
- Red-black tree rules (concept only for interviews)
- Ordered sets/maps in C++/Java and sortedcontainers in Python

**Important patterns:** Balanced BST / ordered set

**Easy problems**

- _None selected for this topic._

**Medium problems**

- [ ] #198 · LeetCode 2034 — [Stock Price Fluctuation](https://leetcode.com/problems/stock-price-fluctuation/) — Medium · Advanced
- [ ] #199 · LeetCode 855 — [Exam Room](https://leetcode.com/problems/exam-room/) — Medium · Advanced

**Hard problems**

- [ ] #194 · GFG — [AVL Tree Insertion](https://www.geeksforgeeks.org/problems/avl-tree-insertion/1) — Hard · Advanced
- [ ] #195 · GFG — [AVL Tree Deletion](https://www.geeksforgeeks.org/problems/avl-tree-deletion/1) — Hard · Advanced
- [ ] #196 · LeetCode 220 — [Contains Duplicate III](https://leetcode.com/problems/contains-duplicate-iii/) — Hard · Advanced
- [ ] #197 · LeetCode 352 — [Data Stream as Disjoint Intervals](https://leetcode.com/problems/data-stream-as-disjoint-intervals/) — Hard · Advanced
- [ ] #200 · LeetCode 363 — [Max Sum of Rectangle No Larger Than K](https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k/) — Hard · Advanced

**Must-do interview questions**

- _No Top-75 problem lives here. Do the Easy/Medium problems above, then use this topic as a bonus._

**Common mistakes**

- Not updating heights after rotation
- Wrong rotation case selection
- Using unordered containers when order is needed

**Recommended solving order:** #198 → #199 → #194 → #195 → #196 → #197 → #200. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #162 My Calendar I

<a id="topic-27"></a>
## Topic 27: Morris Traversal

*Tier: Good to know · 2 problems*

**Concepts to learn**

- Inorder traversal in O(1) extra space using temporary threads
- Morris preorder
- Restoring the tree after traversal
- When Morris is worth it (follow-up questions)

**Important patterns:** Morris traversal

**Easy problems**

- [ ] #202 · LeetCode 501 — [Find Mode in Binary Search Tree](https://leetcode.com/problems/find-mode-in-binary-search-tree/) — Easy · Important

**Medium problems**

- [ ] #201 · LeetCode 99 — [Recover Binary Search Tree](https://leetcode.com/problems/recover-binary-search-tree/) — Medium · Must Do

**Hard problems**

- _None selected for this topic._

**Must-do interview questions**

- #201 Recover Binary Search Tree (Medium)

**Common mistakes**

- Not removing the thread
- Using Morris when the tree must not be mutated concurrently
- Mixing up predecessor search

**Recommended solving order:** #202 → #201. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #14 Binary Tree Preorder Traversal; #15 Binary Tree Inorder Traversal; #16 Binary Tree Postorder Traversal; #23 Minimum Distance Between BST Nodes; #90 Kth Smallest Element in a BST; #112 Flatten Binary Tree to Linked List

<a id="topic-28"></a>
## Topic 28: Binary Lifting

*Tier: Optional / competitive · 4 problems*

**Concepts to learn**

- up[j][v] = 2^j-th ancestor
- Jump by the set bits of k
- LCA by lifting to the same depth, then together
- Preprocessing O(n log n), queries O(log n)

**Important patterns:** Binary lifting

**Easy problems**

- _None selected for this topic._

**Medium problems**

- [ ] #204 · CSES 1687 — [Company Queries I](https://cses.fi/problemset/task/1687) — Medium · Advanced
- [ ] #205 · CSES 1688 — [Company Queries II](https://cses.fi/problemset/task/1688) — Medium · Advanced

**Hard problems**

- [ ] #203 · LeetCode 1483 — [Kth Ancestor of a Tree Node](https://leetcode.com/problems/kth-ancestor-of-a-tree-node/) — Hard · Advanced
- [ ] #206 · Codeforces 1328E — [Tree Queries](https://codeforces.com/problemset/problem/1328/E) — Hard · Advanced

**Must-do interview questions**

- _No Top-75 problem lives here. Do the Easy/Medium problems above, then use this topic as a bonus._

**Common mistakes**

- Using too few levels (need ceil(log2 n) + 1)
- Not handling the root's parent
- Lifting in the wrong bit order

**Recommended solving order:** #204 → #205 → #203 → #206. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #136 Cycle Length Queries in a Tree

<a id="topic-29"></a>
## Topic 29: Euler Tour Technique

*Tier: Optional / competitive · 4 problems*

**Concepts to learn**

- tin/tout times from DFS
- Subtree = contiguous range in Euler order
- Ancestor test: tin[u] <= tin[v] < tout[u]
- Use with BIT or segment tree

**Important patterns:** Euler tour

**Easy problems**

- _None selected for this topic._

**Medium problems**

- [ ] #207 · CSES 1137 — [Subtree Queries](https://cses.fi/problemset/task/1137) — Medium · Advanced
- [ ] #208 · CSES 1138 — [Path Queries](https://cses.fi/problemset/task/1138) — Medium · Advanced

**Hard problems**

- [ ] #209 · Codeforces 383C — [Propagating Tree](https://codeforces.com/problemset/problem/383/C) — Hard · Advanced
- [ ] #210 · Codeforces 620E — [New Year Tree](https://codeforces.com/problemset/problem/620/E) — Hard · Advanced

**Must-do interview questions**

- _No Top-75 problem lives here. Do the Easy/Medium problems above, then use this topic as a bonus._

**Common mistakes**

- Using tout inconsistently (inclusive vs exclusive)
- Recursion limits
- Updating a node instead of its range

**Recommended solving order:** #207 → #208 → #209 → #210. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #49 Height of Binary Tree After Subtree Removal Queries

<a id="topic-30"></a>
## Topic 30: Advanced LCA and Tree Queries

*Tier: Optional / competitive · 6 problems*

**Concepts to learn**

- Distance = d[u] + d[v] - 2 * d[lca]
- Difference on tree for path updates
- Offline queries with DFS
- Weights and counts along root paths

**Important patterns:** Binary lifting + prefix sums on trees

**Easy problems**

- _None selected for this topic._

**Medium problems**

- [ ] #211 · CSES 1135 — [Distance Queries](https://cses.fi/problemset/task/1135) — Medium · Advanced

**Hard problems**

- [ ] #212 · CSES 1136 — [Counting Paths](https://cses.fi/problemset/task/1136) — Hard · Advanced
- [ ] #213 · LeetCode 1938 — [Maximum Genetic Difference Query](https://leetcode.com/problems/maximum-genetic-difference-query/) — Hard · Advanced
- [ ] #214 · LeetCode 2846 — [Minimum Edge Weight Equilibrium Queries in a Tree](https://leetcode.com/problems/minimum-edge-weight-equilibrium-queries-in-a-tree/) — Hard · Advanced
- [ ] #215 · Codeforces 1304E — [1-Trees and Queries](https://codeforces.com/problemset/problem/1304/E) — Hard · Advanced
- [ ] #216 · Codeforces 519E — [A and B and Lecture Rooms](https://codeforces.com/problemset/problem/519/E) — Hard · Advanced

**Must-do interview questions**

- _No Top-75 problem lives here. Do the Easy/Medium problems above, then use this topic as a bonus._

**Common mistakes**

- Applying difference at the wrong nodes
- Mixing edge weights and node weights
- Not rooting the tree consistently

**Recommended solving order:** #211 → #212 → #213 → #214 → #215 → #216. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #203 Kth Ancestor of a Tree Node

<a id="topic-31"></a>
## Topic 31: Tree Graph Problems

*Tier: Interview-essential · 7 problems*

**Concepts to learn**

- Tree as an undirected graph
- Parent map to move upwards
- BFS for distance K or time to spread
- Union-Find for the extra edge
- Edge direction counting

**Important patterns:** Graph DFS/BFS on trees

**Easy problems**

- [ ] #222 · LeetCode 2368 — [Reachable Nodes With Restrictions](https://leetcode.com/problems/reachable-nodes-with-restrictions/) — Easy · Important

**Medium problems**

- [ ] #217 · LeetCode 863 — [All Nodes Distance K in Binary Tree](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) — Medium · Must Do
- [ ] #218 · LeetCode 2385 — [Amount of Time for Binary Tree to Be Infected](https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected/) — Medium · Must Do
- [ ] #219 · LeetCode 684 — [Redundant Connection](https://leetcode.com/problems/redundant-connection/) — Medium · Important
- [ ] #221 · LeetCode 2477 — [Minimum Fuel Cost to Report to the Capital](https://leetcode.com/problems/minimum-fuel-cost-to-report-to-the-capital/) — Medium · Important
- [ ] #223 · LeetCode 1466 — [Reorder Routes to Make All Paths Lead to the City Zero](https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/) — Medium · Important

**Hard problems**

- [ ] #220 · LeetCode 685 — [Redundant Connection II](https://leetcode.com/problems/redundant-connection-ii/) — Hard · Important

**Must-do interview questions**

- #217 All Nodes Distance K in Binary Tree (Medium)
- #218 Amount of Time for Binary Tree to Be Infected (Medium)

**Common mistakes**

- Visiting the parent again (no visited set)
- Using recursion on 1e5 nodes
- Forgetting disconnected input

**Recommended solving order:** #222 → #217 → #218 → #219 → #221 → #223 → #220. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #73 Step-By-Step Directions From a Binary Tree Node to Another; #141 Time Needed to Inform All Employees; #225 Minimum Height Trees; #234 Minimum Time to Collect All Apples in a Tree; #235 Most Profitable Path in a Tree

<a id="topic-32"></a>
## Topic 32: Tree Diameter, Centers and Distances

*Tier: Good to know · 5 problems*

**Concepts to learn**

- Diameter by two BFS/DFS or by DP
- Centers via leaf peeling
- Distance from each node via diameter ends
- Centroid definition (no child larger than n/2)

**Important patterns:** Two DFS passes, BFS layers

**Easy problems**

- [ ] #224 · CSES 1131 — [Tree Diameter](https://cses.fi/problemset/task/1131) — Easy · Important

**Medium problems**

- [ ] #225 · LeetCode 310 — [Minimum Height Trees](https://leetcode.com/problems/minimum-height-trees/) — Medium · Must Do
- [ ] #228 · CSES 2079 — [Finding a Centroid](https://cses.fi/problemset/task/2079) — Medium · Important

**Hard problems**

- [ ] #226 · LeetCode 3203 — [Find Minimum Diameter After Merging Two Trees](https://leetcode.com/problems/find-minimum-diameter-after-merging-two-trees/) — Hard · Important
- [ ] #227 · Codeforces 1294F — [Three Paths on a Tree](https://codeforces.com/problemset/problem/1294/F) — Hard · Advanced

**Must-do interview questions**

- #225 Minimum Height Trees (Medium)

**Common mistakes**

- Using the two-pass trick on weighted trees with negative weights
- Counting nodes and edges inconsistently
- Wrong center count (1 or 2)

**Recommended solving order:** #224 → #225 → #228 → #226 → #227. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #43 Diameter of Binary Tree

<a id="topic-33"></a>
## Topic 33: Tree DP and Subtree DP

*Tier: Good to know · 11 problems*

**Concepts to learn**

- Post-order DP with state per node
- Subtree sizes and scores
- Splitting a tree by removing edges
- Bitmask enumerations for small n

**Important patterns:** Bottom-up tree DP

**Easy problems**

- [ ] #229 · CSES 1674 — [Subordinates](https://cses.fi/problemset/task/1674) — Easy · Important

**Medium problems**

- [ ] #230 · CSES 1130 — [Tree Matching](https://cses.fi/problemset/task/1130) — Medium · Important
- [ ] #231 · LeetCode 2049 — [Count Nodes With the Highest Score](https://leetcode.com/problems/count-nodes-with-the-highest-score/) — Medium · Important
- [ ] #232 · LeetCode 1519 — [Number of Nodes in the Sub-Tree With the Same Label](https://leetcode.com/problems/number-of-nodes-in-the-sub-tree-with-the-same-label/) — Medium · Important
- [ ] #234 · LeetCode 1443 — [Minimum Time to Collect All Apples in a Tree](https://leetcode.com/problems/minimum-time-to-collect-all-apples-in-a-tree/) — Medium · Important
- [ ] #235 · LeetCode 2467 — [Most Profitable Path in a Tree](https://leetcode.com/problems/most-profitable-path-in-a-tree/) — Medium · Important

**Hard problems**

- [ ] #233 · LeetCode 2440 — [Create Components With Same Value](https://leetcode.com/problems/create-components-with-same-value/) — Hard · Advanced
- [ ] #236 · LeetCode 2003 — [Smallest Missing Genetic Value in Each Subtree](https://leetcode.com/problems/smallest-missing-genetic-value-in-each-subtree/) — Hard · Advanced
- [ ] #237 · LeetCode 2322 — [Minimum Score After Removals on a Tree](https://leetcode.com/problems/minimum-score-after-removals-on-a-tree/) — Hard · Advanced
- [ ] #238 · LeetCode 2646 — [Minimize the Total Price of the Trips](https://leetcode.com/problems/minimize-the-total-price-of-the-trips/) — Hard · Advanced
- [ ] #239 · LeetCode 1617 — [Count Subtrees With Max Distance Between Cities](https://leetcode.com/problems/count-subtrees-with-max-distance-between-cities/) — Hard · Advanced

**Must-do interview questions**

- _No Top-75 problem lives here. Do the Easy/Medium problems above, then use this topic as a bonus._

**Common mistakes**

- Not rooting the tree
- State too large
- Counting an edge twice

**Recommended solving order:** #229 → #230 → #231 → #232 → #234 → #235 → #233 → #236 → #237 → #238 → #239. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #125 Difference Between Maximum and Minimum Price Sum; #126 Count Number of Possible Root Nodes

<a id="topic-34"></a>
## Topic 34: Hard Interview Problems on Trees

*Tier: Good to know · 4 problems*

**Concepts to learn**

- Combining several patterns in one problem
- Thinking in return values vs global answer
- Starting from a brute force and optimizing
- Communicating clearly under time pressure

**Important patterns:** Mixed hard patterns

**Easy problems**

- _None selected for this topic._

**Medium problems**

- [ ] #240 · LeetCode 1130 — [Minimum Cost Tree From Leaf Values](https://leetcode.com/problems/minimum-cost-tree-from-leaf-values/) — Medium · Important
- [ ] #242 · LeetCode 2673 — [Make Costs of Paths Equal in a Binary Tree](https://leetcode.com/problems/make-costs-of-paths-equal-in-a-binary-tree/) — Medium · Important

**Hard problems**

- [ ] #241 · LeetCode 2313 — [Minimum Flips in Binary Tree to Get Result](https://leetcode.com/problems/minimum-flips-in-binary-tree-to-get-result/) — Hard · Advanced
- [ ] #243 · LeetCode 2791 — [Count Paths That Can Form a Palindrome in a Tree](https://leetcode.com/problems/count-paths-that-can-form-a-palindrome-in-a-tree/) — Hard · Advanced

**Must-do interview questions**

- _No Top-75 problem lives here. Do the Easy/Medium problems above, then use this topic as a bonus._

**Common mistakes**

- Jumping to code without a state definition
- Missing a null or single-node case
- Not stating complexity

**Recommended solving order:** #240 → #242 → #241 → #243. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #49 Height of Binary Tree After Subtree Removal Queries; #55 Vertical Order Traversal of a Binary Tree; #83 Merge BSTs to Create Single BST; #108 Serialize and Deserialize Binary Tree; #116 Binary Tree Maximum Path Sum; #119 Binary Tree Cameras; #121 Maximum Sum BST in Binary Tree; #124 Sum of Distances in Tree; #147 Word Search II; #183 Find Median from Data Stream; #185 Merge k Sorted Lists

<a id="topic-35"></a>
## Topic 35: Additional Advanced Topics (Centroid, HLD, DSU on Tree, Tree Hashing)

*Tier: Optional / competitive · 7 problems*

**Concepts to learn**

- Centroid decomposition
- Heavy-light decomposition
- Small-to-large merging (DSU on tree)
- Tree hashing
- Treat as competitive programming extras

**Important patterns:** Advanced tree techniques

**Easy problems**

- _None selected for this topic._

**Medium problems**

- _None selected for this topic._

**Hard problems**

- [ ] #244 · LeetCode 1948 — [Delete Duplicate Folders in System](https://leetcode.com/problems/delete-duplicate-folders-in-system/) — Hard · Advanced
- [ ] #245 · CSES 2134 — [Path Queries II](https://cses.fi/problemset/task/2134) — Hard · Advanced
- [ ] #246 · CSES 2080 — [Fixed-Length Paths I](https://cses.fi/problemset/task/2080) — Hard · Advanced
- [ ] #247 · Codeforces 342E — [Xenia and Tree](https://codeforces.com/problemset/problem/342/E) — Hard · Advanced
- [ ] #248 · Codeforces 321C — [Ciel the Commander](https://codeforces.com/problemset/problem/321/C) — Hard · Advanced
- [ ] #249 · CSES 1139 — [Distinct Colors](https://cses.fi/problemset/task/1139) — Hard · Advanced
- [ ] #250 · Codeforces 600E — [Lomsat gelral](https://codeforces.com/problemset/problem/600/E) — Hard · Advanced

**Must-do interview questions**

- _No Top-75 problem lives here. Do the Easy/Medium problems above, then use this topic as a bonus._

**Common mistakes**

- Learning these before basic tree DP
- Recursion depth in the decomposition
- Complexity miscounts

**Recommended solving order:** #244 → #245 → #246 → #247 → #248 → #249 → #250. Easy first, then Medium, then Hard; inside each level, Must Do first.

**Also relevant (listed under another topic):** #98 Maximum Binary Tree; #106 Find Duplicate Subtrees

## Top 75 Must-Do Tree Problems

A checklist selected from the master list. Every item is also marked **Must Do** in the Excel sheet.

- [ ] 1. #40 · LeetCode 104 — [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) — Easy · Topic 6
- [ ] 2. #7 · LeetCode 226 — [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) — Easy · Topic 2
- [ ] 3. #103 · LeetCode 100 — [Same Tree](https://leetcode.com/problems/same-tree/) — Easy · Topic 15
- [ ] 4. #104 · LeetCode 101 — [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) — Easy · Topic 15
- [ ] 5. #105 · LeetCode 572 — [Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) — Easy · Topic 15
- [ ] 6. #42 · LeetCode 110 — [Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) — Easy · Topic 6
- [ ] 7. #43 · LeetCode 543 — [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) — Easy · Topic 6
- [ ] 8. #41 · LeetCode 111 — [Minimum Depth of Binary Tree](https://leetcode.com/problems/minimum-depth-of-binary-tree/) — Easy · Topic 6
- [ ] 9. #15 · LeetCode 94 — [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) — Easy · Topic 3
- [ ] 10. #14 · LeetCode 144 — [Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) — Easy · Topic 3
- [ ] 11. #16 · LeetCode 145 — [Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/) — Easy · Topic 3
- [ ] 12. #25 · LeetCode 102 — [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) — Medium · Topic 5
- [ ] 13. #54 · LeetCode 103 — [Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) — Medium · Topic 8
- [ ] 14. #50 · LeetCode 199 — [Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) — Medium · Topic 7
- [ ] 15. #55 · LeetCode 987 — [Vertical Order Traversal of a Binary Tree](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/) — Hard · Topic 8
- [ ] 16. #28 · LeetCode 637 — [Average of Levels in Binary Tree](https://leetcode.com/problems/average-of-levels-in-binary-tree/) — Easy · Topic 5
- [ ] 17. #33 · LeetCode 662 — [Maximum Width of Binary Tree](https://leetcode.com/problems/maximum-width-of-binary-tree/) — Medium · Topic 5
- [ ] 18. #31 · LeetCode 116 — [Populating Next Right Pointers in Each Node](https://leetcode.com/problems/populating-next-right-pointers-in-each-node/) — Medium · Topic 5
- [ ] 19. #59 · LeetCode 112 — [Path Sum](https://leetcode.com/problems/path-sum/) — Easy · Topic 9
- [ ] 20. #60 · LeetCode 113 — [Path Sum II](https://leetcode.com/problems/path-sum-ii/) — Medium · Topic 9
- [ ] 21. #61 · LeetCode 437 — [Path Sum III](https://leetcode.com/problems/path-sum-iii/) — Medium · Topic 9
- [ ] 22. #62 · LeetCode 257 — [Binary Tree Paths](https://leetcode.com/problems/binary-tree-paths/) — Easy · Topic 9
- [ ] 23. #63 · LeetCode 129 — [Sum Root to Leaf Numbers](https://leetcode.com/problems/sum-root-to-leaf-numbers/) — Medium · Topic 9
- [ ] 24. #71 · LeetCode 236 — [Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) — Medium · Topic 10
- [ ] 25. #72 · LeetCode 235 — [Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) — Medium · Topic 10
- [ ] 26. #87 · LeetCode 98 — [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) — Medium · Topic 12
- [ ] 27. #90 · LeetCode 230 — [Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) — Medium · Topic 13
- [ ] 28. #84 · LeetCode 700 — [Search in a Binary Search Tree](https://leetcode.com/problems/search-in-a-binary-search-tree/) — Easy · Topic 12
- [ ] 29. #85 · LeetCode 701 — [Insert into a Binary Search Tree](https://leetcode.com/problems/insert-into-a-binary-search-tree/) — Medium · Topic 12
- [ ] 30. #86 · LeetCode 450 — [Delete Node in a BST](https://leetcode.com/problems/delete-node-in-a-bst/) — Medium · Topic 12
- [ ] 31. #21 · LeetCode 173 — [Binary Search Tree Iterator](https://leetcode.com/problems/binary-search-tree-iterator/) — Medium · Topic 4
- [ ] 32. #77 · LeetCode 108 — [Convert Sorted Array to Binary Search Tree](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) — Easy · Topic 11
- [ ] 33. #88 · LeetCode 669 — [Trim a Binary Search Tree](https://leetcode.com/problems/trim-a-binary-search-tree/) — Medium · Topic 12
- [ ] 34. #92 · LeetCode 538 — [Convert BST to Greater Tree](https://leetcode.com/problems/convert-bst-to-greater-tree/) — Medium · Topic 13
- [ ] 35. #91 · LeetCode 653 — [Two Sum IV - Input is a BST](https://leetcode.com/problems/two-sum-iv-input-is-a-bst/) — Easy · Topic 13
- [ ] 36. #94 · LeetCode 105 — [Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) — Medium · Topic 14
- [ ] 37. #95 · LeetCode 106 — [Construct Binary Tree from Inorder and Postorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) — Medium · Topic 14
- [ ] 38. #97 · LeetCode 1008 — [Construct Binary Search Tree from Preorder Traversal](https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/) — Medium · Topic 14
- [ ] 39. #108 · LeetCode 297 — [Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) — Hard · Topic 16
- [ ] 40. #109 · LeetCode 449 — [Serialize and Deserialize BST](https://leetcode.com/problems/serialize-and-deserialize-bst/) — Medium · Topic 16
- [ ] 41. #112 · LeetCode 114 — [Flatten Binary Tree to Linked List](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) — Medium · Topic 17
- [ ] 42. #116 · LeetCode 124 — [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) — Hard · Topic 18
- [ ] 43. #118 · LeetCode 337 — [House Robber III](https://leetcode.com/problems/house-robber-iii/) — Medium · Topic 18
- [ ] 44. #119 · LeetCode 968 — [Binary Tree Cameras](https://leetcode.com/problems/binary-tree-cameras/) — Hard · Topic 18
- [ ] 45. #120 · LeetCode 979 — [Distribute Coins in Binary Tree](https://leetcode.com/problems/distribute-coins-in-binary-tree/) — Medium · Topic 18
- [ ] 46. #117 · LeetCode 687 — [Longest Univalue Path](https://leetcode.com/problems/longest-univalue-path/) — Medium · Topic 18
- [ ] 47. #5 · LeetCode 1448 — [Count Good Nodes in Binary Tree](https://leetcode.com/problems/count-good-nodes-in-binary-tree/) — Medium · Topic 1
- [ ] 48. #44 · LeetCode 1026 — [Maximum Difference Between Node and Ancestor](https://leetcode.com/problems/maximum-difference-between-node-and-ancestor/) — Medium · Topic 6
- [ ] 49. #217 · LeetCode 863 — [All Nodes Distance K in Binary Tree](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) — Medium · Topic 31
- [ ] 50. #218 · LeetCode 2385 — [Amount of Time for Binary Tree to Be Infected](https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected/) — Medium · Topic 31
- [ ] 51. #106 · LeetCode 652 — [Find Duplicate Subtrees](https://leetcode.com/problems/find-duplicate-subtrees/) — Medium · Topic 15
- [ ] 52. #201 · LeetCode 99 — [Recover Binary Search Tree](https://leetcode.com/problems/recover-binary-search-tree/) — Medium · Topic 27
- [ ] 53. #131 · LeetCode 222 — [Count Complete Tree Nodes](https://leetcode.com/problems/count-complete-tree-nodes/) — Easy · Topic 20
- [ ] 54. #132 · LeetCode 958 — [Check Completeness of a Binary Tree](https://leetcode.com/problems/check-completeness-of-a-binary-tree/) — Medium · Topic 20
- [ ] 55. #139 · LeetCode 559 — [Maximum Depth of N-ary Tree](https://leetcode.com/problems/maximum-depth-of-n-ary-tree/) — Easy · Topic 21
- [ ] 56. #140 · LeetCode 429 — [N-ary Tree Level Order Traversal](https://leetcode.com/problems/n-ary-tree-level-order-traversal/) — Medium · Topic 21
- [ ] 57. #145 · LeetCode 208 — [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) — Medium · Topic 22
- [ ] 58. #146 · LeetCode 211 — [Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) — Medium · Topic 22
- [ ] 59. #147 · LeetCode 212 — [Word Search II](https://leetcode.com/problems/word-search-ii/) — Hard · Topic 22
- [ ] 60. #149 · LeetCode 648 — [Replace Words](https://leetcode.com/problems/replace-words/) — Medium · Topic 22
- [ ] 61. #153 · LeetCode 421 — [Maximum XOR of Two Numbers in an Array](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/) — Medium · Topic 22
- [ ] 62. #161 · LeetCode 307 — [Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) — Medium · Topic 23
- [ ] 63. #171 · LeetCode 315 — [Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) — Hard · Topic 24
- [ ] 64. #181 · LeetCode 215 — [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) — Medium · Topic 25
- [ ] 65. #183 · LeetCode 295 — [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) — Hard · Topic 25
- [ ] 66. #184 · LeetCode 347 — [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) — Medium · Topic 25
- [ ] 67. #185 · LeetCode 23 — [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) — Hard · Topic 25
- [ ] 68. #187 · LeetCode 973 — [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) — Medium · Topic 25
- [ ] 69. #225 · LeetCode 310 — [Minimum Height Trees](https://leetcode.com/problems/minimum-height-trees/) — Medium · Topic 32
- [ ] 70. #121 · LeetCode 1373 — [Maximum Sum BST in Binary Tree](https://leetcode.com/problems/maximum-sum-bst-in-binary-tree/) — Hard · Topic 18
- [ ] 71. #98 · LeetCode 654 — [Maximum Binary Tree](https://leetcode.com/problems/maximum-binary-tree/) — Medium · Topic 14
- [ ] 72. #30 · LeetCode 513 — [Find Bottom Left Tree Value](https://leetcode.com/problems/find-bottom-left-tree-value/) — Medium · Topic 5
- [ ] 73. #10 · LeetCode 1110 — [Delete Nodes And Return Forest](https://leetcode.com/problems/delete-nodes-and-return-forest/) — Medium · Topic 2
- [ ] 74. #74 · LeetCode 1123 — [Lowest Common Ancestor of Deepest Leaves](https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/) — Medium · Topic 10
- [ ] 75. #8 · LeetCode 617 — [Merge Two Binary Trees](https://leetcode.com/problems/merge-two-binary-trees/) — Easy · Topic 2

## 30-Day Preparation Plan

Daily load is about 2 to 4 problems plus a short revision. Study the concepts first (30 to 45 minutes), then solve. Days 7, 14, 21 and 28 also carry a weekly revision block. The plan covers the Top 75 and a few extra Important problems.

| Day | Concepts to study | Problems to solve | Difficulty progression | Revision tasks |
|---|---|---|---|---|
| 1 | Tree Basics and Terminology; Binary Tree Fundamentals. Focus: Basic node checks, Leaf vs internal nodes, Mirror / invert, Merging trees, Expression trees | #1 Root Equals Sum of Children (E)<br>#2 Sum of Left Leaves (E)<br>#7 Invert Binary Tree (E)<br>#8 Merge Two Binary Trees (E)<br>#11 Evaluate Boolean Binary Tree (E)<br>#5 Count Good Nodes in Binary Tree (M)<br>#10 Delete Nodes And Return Forest (M)<br>#9 Binary Tree Pruning (M) | Easy x5 → Medium x3 | Write the key idea of each problem in one line in the Notes column |
| 2 | Recursive Tree Traversals. Focus: Preorder, Inorder, Postorder, Leaf order, Merging inorder lists | #14 Binary Tree Preorder Traversal (E)<br>#15 Binary Tree Inorder Traversal (E)<br>#16 Binary Tree Postorder Traversal (E)<br>#17 Leaf-Similar Trees (E)<br>#18 All Elements in Two Binary Search Trees (M) | Easy x4 → Medium x1 | Day 1: re-read your solutions (10 min) |
| 3 | Iterative Tree Traversals. Focus: Inorder with previous pointer, Controlled inorder, Preorder validation | #23 Minimum Distance Between BST Nodes (E)<br>#21 Binary Search Tree Iterator (M)<br>#22 Verify Preorder Serialization of a Binary Tree (M) | Easy x1 → Medium x2 | Day 2: re-read your solutions (10 min) |
| 4 | Level Order Traversal (BFS). Focus: Level aggregates, Basic level order, Leftmost value | #28 Average of Levels in Binary Tree (E)<br>#25 Binary Tree Level Order Traversal (M)<br>#30 Find Bottom Left Tree Value (M) | Easy x1 → Medium x2 | Day 3: re-read your solutions (10 min)<br>Day 1: re-solve the hardest one from memory |
| 5 | Level Order Traversal (BFS). Focus: Bottom-up level order, Level aggregates | #26 Binary Tree Level Order Traversal II (M)<br>#27 Find Largest Value in Each Tree Row (M) | Medium x2 | Day 4: re-read your solutions (10 min)<br>Day 2: re-solve the hardest one from memory |
| 6 | Height, Depth, Diameter and Balanced Trees. Focus: Height, Minimum depth, Balanced check | #40 Maximum Depth of Binary Tree (E)<br>#41 Minimum Depth of Binary Tree (E)<br>#42 Balanced Binary Tree (E) | Easy x3 | Day 5: re-read your solutions (10 min)<br>Day 3: re-solve the hardest one from memory |
| 7 | Height, Depth, Diameter and Balanced Trees. Focus: Subtree tilt, Split tree | #48 Binary Tree Tilt (E)<br>#45 Maximum Product of Splitted Binary Tree (M) | Easy x1 → Medium x1 | Day 6: re-read your solutions (10 min)<br>Day 4: re-solve the hardest one from memory<br>Weekly: redo 3 problems you struggled with from days 1 to 7, and mark Revision 1 or 2 in the sheet |
| 8 | Binary Tree Views (Left, Right, Top, Bottom); Vertical, Boundary and Zigzag Traversals. Focus: Right view | #50 Binary Tree Right Side View (M) | Medium x1 | Day 7: re-read your solutions (10 min)<br>Day 5: re-solve the hardest one from memory |
| 9 | Binary Tree Views (Left, Right, Top, Bottom); Vertical, Boundary and Zigzag Traversals. Focus: Zigzag, Vertical order | #54 Binary Tree Zigzag Level Order Traversal (M)<br>#55 Vertical Order Traversal of a Binary Tree (H) | Medium x1 → Hard x1 | Day 8: re-read your solutions (10 min)<br>Day 6: re-solve the hardest one from memory |
| 10 | Root-to-Leaf and Path Sum Problems. Focus: Path sum, Path strings, All paths | #59 Path Sum (E)<br>#62 Binary Tree Paths (E)<br>#60 Path Sum II (M) | Easy x2 → Medium x1 | Day 9: re-read your solutions (10 min)<br>Day 7: re-solve the hardest one from memory |
| 11 | Root-to-Leaf and Path Sum Problems. Focus: Binary numbers, Path with bitmask | #64 Sum of Root To Leaf Binary Numbers (E)<br>#65 Pseudo-Palindromic Paths in a Binary Tree (M) | Easy x1 → Medium x1 | Day 10: re-read your solutions (10 min)<br>Day 8: re-solve the hardest one from memory |
| 12 | Lowest Common Ancestor (LCA). Focus: LCA binary tree, LCA BST, LCA of deepest leaves, Directions via LCA | #71 Lowest Common Ancestor of a Binary Tree (M)<br>#72 Lowest Common Ancestor of a Binary Search Tree (M)<br>#74 Lowest Common Ancestor of Deepest Leaves (M)<br>#73 Step-By-Step Directions From a Binary Tree Node to Another (M) | Medium x4 | Day 11: re-read your solutions (10 min)<br>Day 9: re-solve the hardest one from memory |
| 13 | Binary Search Trees (BST); BST Search, Insert, Delete and Validation. Focus: Build balanced BST, Range queries, Inorder differences, Search | #77 Convert Sorted Array to Binary Search Tree (E)<br>#75 Range Sum of BST (E)<br>#76 Minimum Absolute Difference in BST (E)<br>#84 Search in a Binary Search Tree (E) | Easy x4 | Day 12: re-read your solutions (10 min)<br>Day 10: re-solve the hardest one from memory |
| 14 | Binary Search Trees (BST); BST Search, Insert, Delete and Validation. Focus: Delete, Validate, Trim | #86 Delete Node in a BST (M)<br>#87 Validate Binary Search Tree (M)<br>#88 Trim a Binary Search Tree (M) | Medium x3 | Day 13: re-read your solutions (10 min)<br>Day 11: re-solve the hardest one from memory<br>Weekly: redo 3 problems you struggled with from days 8 to 14, and mark Revision 1 or 2 in the sheet |
| 15 | Kth Smallest/Largest and BST Iterators; Constructing Trees from Traversals. Focus: Two sum on BST, Kth smallest, Greater tree, Preorder + inorder | #91 Two Sum IV - Input is a BST (E)<br>#90 Kth Smallest Element in a BST (M)<br>#92 Convert BST to Greater Tree (M)<br>#94 Construct Binary Tree from Preorder and Inorder Traversal (M) | Easy x1 → Medium x3 | Day 14: re-read your solutions (10 min)<br>Day 12: re-solve the hardest one from memory |
| 16 | Kth Smallest/Largest and BST Iterators; Constructing Trees from Traversals. Focus: Cartesian tree, Preorder + postorder, Edges to tree | #98 Maximum Binary Tree (M)<br>#96 Construct Binary Tree from Preorder and Postorder Traversal (M)<br>#100 Create Binary Tree From Descriptions (M) | Medium x3 | Day 15: re-read your solutions (10 min)<br>Day 13: re-solve the hardest one from memory |
| 17 | Symmetric, Identical and Subtree Problems; Tree Serialization and Deserialization. Focus: Identical, Symmetric, Subtree, Duplicate subtrees | #103 Same Tree (E)<br>#104 Symmetric Tree (E)<br>#105 Subtree of Another Tree (E)<br>#106 Find Duplicate Subtrees (M) | Easy x3 → Medium x1 | Day 16: re-read your solutions (10 min)<br>Day 14: re-solve the hardest one from memory |
| 18 | Symmetric, Identical and Subtree Problems; Tree Serialization and Deserialization. Focus: Tree to string, Rebuild from recovered values, Serialize binary tree | #110 Construct String from Binary Tree (E)<br>#111 Find Elements in a Contaminated Binary Tree (M)<br>#108 Serialize and Deserialize Binary Tree (H) | Easy x1 → Medium x1 → Hard x1 | Day 17: re-read your solutions (10 min)<br>Day 15: re-solve the hardest one from memory |
| 19 | Tree Flattening and Tree Transformations; Maximum Path Sum and Tree DP. Focus: Right-skewed BST, Flatten to list, Add a row, Longest same-value path | #113 Increasing Order Search Tree (E)<br>#112 Flatten Binary Tree to Linked List (M)<br>#114 Add One Row to Tree (M)<br>#117 Longest Univalue Path (M) | Easy x1 → Medium x3 | Day 18: re-read your solutions (10 min)<br>Day 16: re-solve the hardest one from memory |
| 20 | Tree Flattening and Tree Transformations; Maximum Path Sum and Tree DP. Focus: Max path sum, Greedy / DP states, Validate + aggregate | #116 Binary Tree Maximum Path Sum (H)<br>#119 Binary Tree Cameras (H)<br>#121 Maximum Sum BST in Binary Tree (H) | Hard x3 | Day 19: re-read your solutions (10 min)<br>Day 17: re-solve the hardest one from memory |
| 21 | Complete Binary Trees and Counting Nodes; N-ary Trees. Focus: Count nodes, N-ary depth, N-ary preorder, N-ary postorder, Completeness check | #131 Count Complete Tree Nodes (E)<br>#139 Maximum Depth of N-ary Tree (E)<br>#137 N-ary Tree Preorder Traversal (E)<br>#138 N-ary Tree Postorder Traversal (E)<br>#132 Check Completeness of a Binary Tree (M)<br>#133 Complete Binary Tree Inserter (M)<br>#134 Path In Zigzag Labelled Binary Tree (M)<br>#140 N-ary Tree Level Order Traversal (M) | Easy x4 → Medium x4 | Day 20: re-read your solutions (10 min)<br>Day 18: re-solve the hardest one from memory<br>Weekly: redo 3 problems you struggled with from days 15 to 21, and mark Revision 1 or 2 in the sheet |
| 22 | Trie (Prefix Trees). Focus: Basic Trie, Wildcard search, Prefix replace | #145 Implement Trie (Prefix Tree) (M)<br>#146 Design Add and Search Words Data Structure (M)<br>#149 Replace Words (M) | Medium x3 | Day 21: re-read your solutions (10 min)<br>Day 19: re-solve the hardest one from memory |
| 23 | Trie (Prefix Trees). Focus: Common prefix, Prefix sums | #148 Longest Common Prefix (E)<br>#150 Map Sum Pairs (M) | Easy x1 → Medium x1 | Day 22: re-read your solutions (10 min)<br>Day 20: re-solve the hardest one from memory |
| 24 | Heap and Priority Queue Tree Concepts. Focus: Streaming kth, Heap simulation, Kth element, Top K, Top K geometry | #182 Kth Largest Element in a Stream (E)<br>#188 Last Stone Weight (E)<br>#181 Kth Largest Element in an Array (M)<br>#184 Top K Frequent Elements (M)<br>#187 K Closest Points to Origin (M)<br>#183 Find Median from Data Stream (H)<br>#185 Merge k Sorted Lists (H) | Easy x2 → Medium x3 → Hard x2 | Day 23: re-read your solutions (10 min)<br>Day 21: re-solve the hardest one from memory |
| 25 | Tree Graph Problems; Tree Diameter, Centers and Distances. Focus: Reachability, Distance K, Spread time, Tree + one extra edge, Tree centers | #222 Reachable Nodes With Restrictions (E)<br>#217 All Nodes Distance K in Binary Tree (M)<br>#218 Amount of Time for Binary Tree to Be Infected (M)<br>#219 Redundant Connection (M)<br>#225 Minimum Height Trees (M) | Easy x1 → Medium x4 | Day 24: re-read your solutions (10 min)<br>Day 22: re-solve the hardest one from memory |
| 26 | Tree DP and Subtree DP; Advanced Tree Recursion and Rerooting DP. Focus: Subtree scores, Subtree labels, Rerooting: all distances | #231 Count Nodes With the Highest Score (M)<br>#232 Number of Nodes in the Sub-Tree With the Same Label (M)<br>#128 Tree Distances (M) | Medium x3 | Day 25: re-read your solutions (10 min)<br>Day 23: re-solve the hardest one from memory |
| 27 | Segment Trees; Fenwick Trees (Binary Indexed Trees). Focus: Prefix sums (prerequisite), Point update + range sum, Ordered intervals, Position queries, Order statistics | #160 Range Sum Query - Immutable (E)<br>#161 Range Sum Query - Mutable (M)<br>#162 My Calendar I (M)<br>#177 Queries on a Permutation With Key (M)<br>#178 Queue Reconstruction by Height (M)<br>#171 Count of Smaller Numbers After Self (H) | Easy x1 → Medium x4 → Hard x1 | Day 26: re-read your solutions (10 min)<br>Day 24: re-solve the hardest one from memory |
| 28 | Morris Traversal; AVL Trees and Red-Black Trees. Focus: Morris + counting, Morris + BST fix, Ordered map (design), Ordered set (design) | #202 Find Mode in Binary Search Tree (E)<br>#201 Recover Binary Search Tree (M)<br>#198 Stock Price Fluctuation (M)<br>#199 Exam Room (M) | Easy x1 → Medium x3 | Day 27: re-read your solutions (10 min)<br>Day 25: re-solve the hardest one from memory<br>Weekly: redo 3 problems you struggled with from days 22 to 28, and mark Revision 1 or 2 in the sheet |
| 29 | Hard-problem patterns (tree DP, serialization, views). Timed mock round | Re-solve under a 45-minute timer: #55 Vertical Order Traversal of a Binary Tree (H)<br>#108 Serialize and Deserialize Binary Tree (H)<br>#116 Binary Tree Maximum Path Sum (H)<br>#119 Binary Tree Cameras (H)<br>#147 Word Search II (H)<br>#171 Count of Smaller Numbers After Self (H)<br>#183 Find Median from Data Stream (H)<br>#185 Merge k Sorted Lists (H)<br>#121 Maximum Sum BST in Binary Tree (H)<br>New: #240 Minimum Cost Tree From Leaf Values (M)<br>#242 Make Costs of Paths Equal in a Binary Tree (M) | Hard x9 (redo) + new Medium | Day 28: re-read your solutions (10 min)<br>Day 26: re-solve the hardest one from memory |
| 30 | Pattern review using `Trees_DSA_Patterns_and_Notes.md` | Full mock: pick any 3 unsolved problems from the Top 75 and one Hard, 90 minutes. Redo from memory: #43 Diameter of Binary Tree (E)<br>#71 Lowest Common Ancestor of a Binary Tree (M)<br>#87 Validate Binary Search Tree (M)<br>#94 Construct Binary Tree from Preorder and Inorder Traversal (M)<br>#108 Serialize and Deserialize Binary Tree (H)<br>#116 Binary Tree Maximum Path Sum (H)<br>#217 All Nodes Distance K in Binary Tree (M)<br>#145 Implement Trie (Prefix Tree) (M)<br>#161 Range Sum Query - Mutable (M)<br>#183 Find Median from Data Stream (H) | Mixed Easy → Medium → Hard | Day 29: re-read your solutions (10 min)<br>Day 27: re-solve the hardest one from memory |

## 60-Day Extended Plan (Advanced Topics)

Use this after the 30-day plan. It schedules the remaining **144** problems (everything not placed in the 30-day plan), starting with leftover core problems and moving to rerooting DP, segment trees, Fenwick trees, binary lifting, Euler tour, advanced LCA, centroid decomposition and DSU on tree. Every 7th day is revision only, and day 60 is a final mock.

| Day | Concepts to study | Problems to solve | Difficulty progression | Revision tasks |
|---|---|---|---|---|
| 1 | Tree Basics and Terminology. Focus: Depth and parent, Comparing two trees in lockstep | #3 Cousins in Binary Tree (E)<br>#4 Find a Corresponding Node of a Binary Tree in a Clone of That Tree (E) | Easy x2 | - |
| 2 | Tree Basics and Terminology; Binary Tree Fundamentals. Focus: Ancestors (grandparent), Delete leaves repeatedly, Subtree aggregates | #6 Sum of Nodes with Even-Valued Grandparent (M)<br>#12 Delete Leaves With a Given Value (M)<br>#13 Count Nodes Equal to Average of Subtree (M) | Medium x3 | Day 1: skim notes and re-state each idea |
| 3 | Recursive Tree Traversals; Iterative Tree Traversals. Focus: Preorder matching, Root-to-leaf strings, Reverse inorder | #19 Flip Binary Tree To Match Preorder Traversal (M)<br>#20 Smallest String Starting From Leaf (M)<br>#24 Binary Search Tree to Greater Sum Tree (M) | Medium x3 | Day 2: skim notes and re-state each idea |
| 4 | Level Order Traversal (BFS). Focus: Deepest level, Next pointers | #29 Deepest Leaves Sum (M)<br>#31 Populating Next Right Pointers in Each Node (M)<br>#32 Populating Next Right Pointers in Each Node II (M) | Medium x3 | Day 3: skim notes and re-state each idea<br>Re-solve #3 Cousins in Binary Tree from memory |
| 5 | Level Order Traversal (BFS). Focus: Width with indexing, Level aggregates, Level manipulation | #33 Maximum Width of Binary Tree (M)<br>#34 Maximum Level Sum of a Binary Tree (M)<br>#35 Reverse Odd Levels of Binary Tree (M) | Medium x3 | Day 4: skim notes and re-state each idea<br>Re-solve #6 Sum of Nodes with Even-Valued Grandparent from memory |
| 6 | Level Order Traversal (BFS). Focus: Level constraints, Level sort | #36 Even Odd Tree (M)<br>#37 Minimum Number of Operations to Sort a Binary Tree by Level (M) | Medium x2 | Day 5: skim notes and re-state each idea<br>Re-solve #19 Flip Binary Tree To Match Preorder Traversal from memory |
| 7 | Revision day | No new problems. Redo from memory: #3 Cousins in Binary Tree (E)<br>#4 Find a Corresponding Node of a Binary Tree in a Clone of That Tree (E)<br>#6 Sum of Nodes with Even-Valued Grandparent (M)<br>#12 Delete Leaves With a Given Value (M) | Revision | Update Status/Revision columns; write down patterns you keep missing |
| 8 | Level Order Traversal (BFS); Height, Depth, Diameter and Balanced Trees. Focus: Cousins sum, Level sums, Diameter | #38 Cousins in Binary Tree II (M)<br>#39 Kth Largest Sum in a Binary Tree (M)<br>#43 Diameter of Binary Tree (E) | Easy x1 → Medium x2 | Re-solve #33 Maximum Width of Binary Tree from memory |
| 9 | Height, Depth, Diameter and Balanced Trees. Focus: Ancestor difference, Deepest subtree, Subtree sums | #44 Maximum Difference Between Node and Ancestor (M)<br>#46 Smallest Subtree with all the Deepest Nodes (M)<br>#47 Most Frequent Subtree Sum (M) | Medium x3 | Day 8: skim notes and re-state each idea<br>Re-solve #36 Even Odd Tree from memory |
| 10 | Height, Depth, Diameter and Balanced Trees; Binary Tree Views (Left, Right, Top, Bottom). Focus: Heights after removal, Left view, Top view | #49 Height of Binary Tree After Subtree Removal Queries (H)<br>#51 Left View of Binary Tree (E)<br>#52 Top View of Binary Tree (M) | Easy x1 → Medium x1 → Hard x1 | Day 9: skim notes and re-state each idea |
| 11 | Binary Tree Views (Left, Right, Top, Bottom); Vertical, Boundary and Zigzag Traversals. Focus: Bottom view, Boundary, Vertical | #53 Bottom View of Binary Tree (M)<br>#56 Boundary Traversal of binary tree (M)<br>#57 Vertical Traversal of Binary Tree (M) | Medium x3 | Day 10: skim notes and re-state each idea<br>Re-solve #38 Cousins in Binary Tree II from memory |
| 12 | Vertical, Boundary and Zigzag Traversals; Root-to-Leaf and Path Sum Problems. Focus: Diagonal, Any downward path, Numbers from paths | #58 Diagonal Traversal of Binary Tree (M)<br>#61 Path Sum III (M)<br>#63 Sum Root to Leaf Numbers (M) | Medium x3 | Day 11: skim notes and re-state each idea<br>Re-solve #44 Maximum Difference Between Node and Ancestor from memory |
| 13 | Root-to-Leaf and Path Sum Problems. Focus: Match sequence, Directional path | #66 Check If a String Is a Valid Sequence from Root to Leaves Path in a Binary Tree (M)<br>#67 Longest ZigZag Path in a Binary Tree (M) | Medium x2 | Day 12: skim notes and re-state each idea<br>Re-solve #49 Height of Binary Tree After Subtree Removal Queries from memory |
| 14 | Revision day | No new problems. Redo from memory: #49 Height of Binary Tree After Subtree Removal Queries (H) | Revision | Update Status/Revision columns; write down patterns you keep missing |
| 15 | Root-to-Leaf and Path Sum Problems. Focus: Prune by path sum, Match list in tree, Path state on tree | #68 Insufficient Nodes in Root to Leaf Paths (M)<br>#69 Linked List in Binary Tree (M)<br>#70 Tree of Coprimes (H) | Medium x2 → Hard x1 | Re-solve #58 Diagonal Traversal of Binary Tree from memory |
| 16 | Binary Search Trees (BST). Focus: Build balanced BST, Rebalance, Counting BSTs | #78 Convert Sorted List to Binary Search Tree (M)<br>#79 Balance a Binary Search Tree (M)<br>#80 Unique Binary Search Trees (M) | Medium x3 | Day 15: skim notes and re-state each idea<br>Re-solve #66 Check If a String Is a Valid Sequence from Root to Leaves Path in a Binary Tree from memory |
| 17 | Binary Search Trees (BST). Focus: Generating BSTs, Floor / ceil, Merging BSTs | #81 Unique Binary Search Trees II (M)<br>#82 Closest Nodes Queries in a Binary Search Tree (M)<br>#83 Merge BSTs to Create Single BST (H) | Medium x2 → Hard x1 | Day 16: skim notes and re-state each idea |
| 18 | BST Search, Insert, Delete and Validation; Kth Smallest/Largest and BST Iterators. Focus: Insert, Counting orderings, Kth largest | #85 Insert into a Binary Search Tree (M)<br>#89 Number of Ways to Reorder Array to Get Same BST (H)<br>#93 Kth largest element in BST (E) | Easy x1 → Medium x1 → Hard x1 | Day 17: skim notes and re-state each idea<br>Re-solve #70 Tree of Coprimes from memory |
| 19 | Constructing Trees from Traversals. Focus: Inorder + postorder, BST from preorder, Insert into Cartesian tree | #95 Construct Binary Tree from Inorder and Postorder Traversal (M)<br>#97 Construct Binary Search Tree from Preorder Traversal (M)<br>#101 Maximum Binary Tree II (M) | Medium x3 | Day 18: skim notes and re-state each idea<br>Re-solve #78 Convert Sorted List to Binary Search Tree from memory |
| 20 | Constructing Trees from Traversals. Focus: Generate trees, Depth-encoded preorder | #102 All Possible Full Binary Trees (M)<br>#99 Recover a Tree From Preorder Traversal (H) | Medium x1 → Hard x1 | Day 19: skim notes and re-state each idea<br>Re-solve #83 Merge BSTs to Create Single BST from memory |
| 21 | Revision day | No new problems. Redo from memory: #70 Tree of Coprimes (H)<br>#83 Merge BSTs to Create Single BST (H)<br>#89 Number of Ways to Reorder Array to Get Same BST (H)<br>#99 Recover a Tree From Preorder Traversal (H) | Revision | Update Status/Revision columns; write down patterns you keep missing |
| 22 | Symmetric, Identical and Subtree Problems; Tree Serialization and Deserialization; Tree Flattening and Tree Transformations. Focus: Flip equivalence, Serialize BST, Tree to DLL | #107 Flip Equivalent Binary Trees (M)<br>#109 Serialize and Deserialize BST (M)<br>#115 Binary Tree to DLL (H) | Medium x2 → Hard x1 | Re-solve #95 Construct Binary Tree from Inorder and Postorder Traversal from memory |
| 23 | Maximum Path Sum and Tree DP. Focus: Pick / skip, Balance flow, Largest BST subtree | #118 House Robber III (M)<br>#120 Distribute Coins in Binary Tree (M)<br>#123 Largest BST (M) | Medium x3 | Day 22: skim notes and re-state each idea<br>Re-solve #99 Recover a Tree From Preorder Traversal from memory |
| 24 | Maximum Path Sum and Tree DP; Complete Binary Trees and Counting Nodes. Focus: Path with a constraint, Valid structure, Perfect tree queries | #122 Longest Path With Different Adjacent Characters (H)<br>#135 Validate Binary Tree Nodes (M)<br>#136 Cycle Length Queries in a Tree (H) | Medium x1 → Hard x2 | Day 23: skim notes and re-state each idea |
| 25 | N-ary Trees. Focus: Employee trees, Quad-tree | #141 Time Needed to Inform All Employees (M)<br>#142 Employee Importance (M)<br>#143 Construct Quad Tree (M) | Medium x3 | Day 24: skim notes and re-state each idea<br>Re-solve #115 Binary Tree to DLL from memory |
| 26 | N-ary Trees; Trie (Prefix Trees). Focus: Inheritance tree, Prefix suggestions | #144 Throne Inheritance (M)<br>#151 Search Suggestions System (M) | Medium x2 | Day 25: skim notes and re-state each idea<br>Re-solve #118 House Robber III from memory |
| 27 | Trie (Prefix Trees). Focus: Longest buildable word, Bitwise trie, Lexicographic trie | #152 Longest Word in Dictionary (M)<br>#153 Maximum XOR of Two Numbers in an Array (M)<br>#159 Lexicographical Numbers (M) | Medium x3 | Day 26: skim notes and re-state each idea<br>Re-solve #122 Longest Path With Different Adjacent Characters from memory |
| 28 | Revision day | No new problems. Redo from memory: #115 Binary Tree to DLL (H)<br>#122 Longest Path With Different Adjacent Characters (H)<br>#136 Cycle Length Queries in a Tree (H) | Revision | Update Status/Revision columns; write down patterns you keep missing |
| 29 | Trie (Prefix Trees). Focus: Trie + backtracking, Offline bitwise trie, Prefix + suffix | #147 Word Search II (H)<br>#154 Maximum XOR With an Element From Array (H)<br>#155 Prefix and Suffix Search (H) | Hard x3 | Re-solve #144 Throne Inheritance from memory |
| 30 | Trie (Prefix Trees). Focus: Trie + palindromes, Stream queries, Prefix scores | #156 Palindrome Pairs (H)<br>#157 Stream of Characters (H)<br>#158 Sum of Prefix Scores of Strings (H) | Hard x3 | Day 29: skim notes and re-state each idea<br>Re-solve #152 Longest Word in Dictionary from memory |
| 31 | Heap and Priority Queue Tree Concepts. Focus: Heap on matrix, Greedy with heap, Scheduling | #186 Kth Smallest Element in a Sorted Matrix (M)<br>#189 Reorganize String (M)<br>#190 Task Scheduler (M) | Medium x3 | Day 30: skim notes and re-state each idea |
| 32 | Heap and Priority Queue Tree Concepts. Focus: Is it a heap?, Greedy + two heaps, Heap + sort | #193 Is Binary Tree Heap (M)<br>#191 IPO (H)<br>#192 Maximum Performance of a Team (H) | Medium x1 → Hard x2 | Day 31: skim notes and re-state each idea<br>Re-solve #147 Word Search II from memory |
| 33 | Tree Graph Problems. Focus: Fuel on a tree, Edge directions | #221 Minimum Fuel Cost to Report to the Capital (M)<br>#223 Reorder Routes to Make All Paths Lead to the City Zero (M) | Medium x2 | Day 32: skim notes and re-state each idea<br>Re-solve #156 Palindrome Pairs from memory |
| 34 | Tree Graph Problems; Advanced Tree Recursion and Rerooting DP. Focus: Directed variant, Rerooting: sum of distances, Rerooting: price sums | #220 Redundant Connection II (H)<br>#124 Sum of Distances in Tree (H)<br>#125 Difference Between Maximum and Minimum Price Sum (H) | Hard x3 | Day 33: skim notes and re-state each idea<br>Re-solve #186 Kth Smallest Element in a Sorted Matrix from memory |
| 35 | Revision day | No new problems. Redo from memory: #147 Word Search II (H)<br>#154 Maximum XOR With an Element From Array (H)<br>#155 Prefix and Suffix Search (H)<br>#156 Palindrome Pairs (H) | Revision | Update Status/Revision columns; write down patterns you keep missing |
| 36 | Advanced Tree Recursion and Rerooting DP. Focus: Rerooting: count roots, Rerooting: edge reversals, Rerooting: weighted cost | #126 Count Number of Possible Root Nodes (H)<br>#127 Minimum Edge Reversals So Every Node Is Reachable (H)<br>#129 Tree with Maximum Cost (H) | Hard x3 | Re-solve #221 Minimum Fuel Cost to Report to the Capital from memory |
| 37 | Advanced Tree Recursion and Rerooting DP; Tree Diameter, Centers and Distances. Focus: Rerooting: painting, Diameter (general tree), Centroid | #130 Tree Painting (H)<br>#224 Tree Diameter (E)<br>#228 Finding a Centroid (M) | Easy x1 → Medium x1 → Hard x1 | Day 36: skim notes and re-state each idea<br>Re-solve #220 Redundant Connection II from memory |
| 38 | Tree Diameter, Centers and Distances; Tree DP and Subtree DP. Focus: Merging trees, Three paths, Subtree counting | #226 Find Minimum Diameter After Merging Two Trees (H)<br>#227 Three Paths on a Tree (H)<br>#229 Subordinates (E) | Easy x1 → Hard x2 | Day 37: skim notes and re-state each idea |
| 39 | Tree DP and Subtree DP. Focus: Matching on tree, Collect on tree, Game on tree | #230 Tree Matching (M)<br>#234 Minimum Time to Collect All Apples in a Tree (M)<br>#235 Most Profitable Path in a Tree (M) | Medium x3 | Day 38: skim notes and re-state each idea<br>Re-solve #126 Count Number of Possible Root Nodes from memory |
| 40 | Tree DP and Subtree DP. Focus: Split into components, Subtree sets | #233 Create Components With Same Value (H)<br>#236 Smallest Missing Genetic Value in Each Subtree (H) | Hard x2 | Day 39: skim notes and re-state each idea<br>Re-solve #130 Tree Painting from memory |
| 41 | Tree DP and Subtree DP. Focus: Remove two edges, Paths + DP, Bitmask + tree | #237 Minimum Score After Removals on a Tree (H)<br>#238 Minimize the Total Price of the Trips (H)<br>#239 Count Subtrees With Max Distance Between Cities (H) | Hard x3 | Day 40: skim notes and re-state each idea<br>Re-solve #226 Find Minimum Diameter After Merging Two Trees from memory |
| 42 | Revision day | No new problems. Redo from memory: #126 Count Number of Possible Root Nodes (H)<br>#127 Minimum Edge Reversals So Every Node Is Reachable (H)<br>#129 Tree with Maximum Cost (H)<br>#130 Tree Painting (H) | Revision | Update Status/Revision columns; write down patterns you keep missing |
| 43 | Segment Trees. Focus: Dynamic min query, Range update, Range assign / max | #168 Dynamic Range Minimum Queries (M)<br>#169 Range Update Queries (M)<br>#163 Falling Squares (H) | Medium x2 → Hard x1 | Re-solve #233 Create Components With Same Value from memory |
| 44 | Segment Trees. Focus: Sweep + segment tree, Range add / max, Interval set | #164 The Skyline Problem (H)<br>#165 My Calendar III (H)<br>#166 Range Module (H) | Hard x3 | Day 43: skim notes and re-state each idea<br>Re-solve #237 Minimum Score After Removals on a Tree from memory |
| 45 | Segment Trees; Fenwick Trees (Binary Indexed Trees). Focus: DP + segment tree, Merge-style nodes, Dynamic sum | #167 Longest Increasing Subsequence II (H)<br>#170 Subarray Sum Queries (H)<br>#179 Dynamic Range Sum Queries (M) | Medium x1 → Hard x2 | Day 44: skim notes and re-state each idea |
| 46 | Fenwick Trees (Binary Indexed Trees). Focus: Reverse pairs, Range count | #172 Reverse Pairs (H)<br>#173 Count of Range Sum (H) | Hard x2 | Day 45: skim notes and re-state each idea<br>Re-solve #163 Falling Squares from memory |
| 47 | Fenwick Trees (Binary Indexed Trees). Focus: Cost counting, Pair counting, Triplet counting | #174 Create Sorted Array through Instructions (H)<br>#175 Number of Pairs Satisfying Inequality (H)<br>#176 Count Good Triplets in an Array (H) | Hard x3 | Day 46: skim notes and re-state each idea<br>Re-solve #164 The Skyline Problem from memory |
| 48 | Fenwick Trees (Binary Indexed Trees); AVL Trees and Red-Black Trees. Focus: Compression + BIT, AVL insert, AVL delete | #180 Salary Queries (H)<br>#194 AVL Tree Insertion (H)<br>#195 AVL Tree Deletion (H) | Hard x3 | Day 47: skim notes and re-state each idea<br>Re-solve #167 Longest Increasing Subsequence II from memory |
| 49 | Revision day | No new problems. Redo from memory: #163 Falling Squares (H)<br>#164 The Skyline Problem (H)<br>#165 My Calendar III (H)<br>#166 Range Module (H) | Revision | Update Status/Revision columns; write down patterns you keep missing |
| 50 | AVL Trees and Red-Black Trees. Focus: Ordered set (window), Ordered map (intervals), Ordered set + prefix | #196 Contains Duplicate III (H)<br>#197 Data Stream as Disjoint Intervals (H)<br>#200 Max Sum of Rectangle No Larger Than K (H) | Hard x3 | Re-solve #174 Create Sorted Array through Instructions from memory |
| 51 | Binary Lifting. Focus: Ancestor queries, LCA with lifting, Kth ancestor | #204 Company Queries I (M)<br>#205 Company Queries II (M)<br>#203 Kth Ancestor of a Tree Node (H) | Medium x2 → Hard x1 | Day 50: skim notes and re-state each idea<br>Re-solve #180 Salary Queries from memory |
| 52 | Binary Lifting; Euler Tour Technique. Focus: Root-path check, Subtree to range, Path to root | #206 Tree Queries (H)<br>#207 Subtree Queries (M)<br>#208 Path Queries (M) | Medium x2 → Hard x1 | Day 51: skim notes and re-state each idea |
| 53 | Euler Tour Technique. Focus: Alternating updates, Subtree colors | #209 Propagating Tree (H)<br>#210 New Year Tree (H) | Hard x2 | Day 52: skim notes and re-state each idea<br>Re-solve #196 Contains Duplicate III from memory |
| 54 | Advanced LCA and Tree Queries. Focus: Distance via LCA, Path counting, Offline xor queries | #211 Distance Queries (M)<br>#212 Counting Paths (H)<br>#213 Maximum Genetic Difference Query (H) | Medium x1 → Hard x2 | Day 53: skim notes and re-state each idea<br>Re-solve #203 Kth Ancestor of a Tree Node from memory |
| 55 | Advanced LCA and Tree Queries. Focus: Edge weights on paths, Path edge tricks, Path / lecture rooms | #214 Minimum Edge Weight Equilibrium Queries in a Tree (H)<br>#215 1-Trees and Queries (H)<br>#216 A and B and Lecture Rooms (H) | Hard x3 | Day 54: skim notes and re-state each idea<br>Re-solve #206 Tree Queries from memory |
| 56 | Revision day | No new problems. Redo from memory: #196 Contains Duplicate III (H)<br>#197 Data Stream as Disjoint Intervals (H)<br>#200 Max Sum of Rectangle No Larger Than K (H)<br>#203 Kth Ancestor of a Tree Node (H) | Revision | Update Status/Revision columns; write down patterns you keep missing |
| 57 | Hard Interview Problems on Trees; Additional Advanced Topics (Centroid, HLD, DSU on Tree, Tree Hashing). Focus: Boolean tree DP, Palindrome paths, Hashing + trie | #241 Minimum Flips in Binary Tree to Get Result (H)<br>#243 Count Paths That Can Form a Palindrome in a Tree (H)<br>#244 Delete Duplicate Folders in System (H) | Hard x3 | Re-solve #212 Counting Paths from memory |
| 58 | Additional Advanced Topics (Centroid, HLD, DSU on Tree, Tree Hashing). Focus: Heavy-light decomposition, Centroid decomposition | #245 Path Queries II (H)<br>#246 Fixed-Length Paths I (H)<br>#247 Xenia and Tree (H) | Hard x3 | Day 57: skim notes and re-state each idea<br>Re-solve #214 Minimum Edge Weight Equilibrium Queries in a Tree from memory |
| 59 | Additional Advanced Topics (Centroid, HLD, DSU on Tree, Tree Hashing). Focus: Centroid decomposition, DSU on tree | #248 Ciel the Commander (H)<br>#249 Distinct Colors (H)<br>#250 Lomsat gelral (H) | Hard x3 | Day 58: skim notes and re-state each idea |
| 60 | Final review | Mock: one Segment/Fenwick problem, one tree DP, one LCA/binary lifting, one Hard of your choice (3 hours total) | Mixed Medium → Hard | Re-read `Trees_DSA_Patterns_and_Notes.md` |

## Notes and limits

- Links are unverified (see top of file). If a link is dead, search the exact title on the platform.
- No company-specific frequency claims are made; the priority labels reflect pattern value, not how often a company asks a question.
- Codeforces and CSES problems are for advanced practice. Ratings were not verified, so difficulty on those is a rough Medium/Hard estimate.
