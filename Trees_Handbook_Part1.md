# Trees Handbook for Amazon SDE Interviews (Java)

A pattern-based handbook, from the first tree diagram to unseen interview problems. Everything is in Java and LeetCode-compatible.

**Delivery plan.** The full handbook is too large for one response, so it is split into chapters. This file contains the table of contents, the 30-day roadmap, the master problem sheet and **Chapter 1** in full. Ask for the next chapter when you are ready ("Chapter 2"). Chapters are never shortened to fit.

---

# Table of Contents

**Front matter (this file)**
- Table of Contents
- 30-Day Preparation Roadmap
- Master Problem Sheet (100 problems, 5 levels)
- Progress Tracking Checklist

**Part A: Foundations**
- **Chapter 1: Tree Fundamentals** (included below)
  tree basics, terminology, all tree types, Java representation, recursion and the call stack, return values, complexity
- **Chapter 2: Tree Traversals**
  preorder, inorder, postorder, level-order, reverse level-order, zigzag, vertical, boundary, Morris; recursive and iterative code, dry runs, stack/queue pictures
- **Chapter 3: Recursion Masterclass**
  passing down vs returning up, global answer, returning node/boolean/int/multiple values, backtracking, combining left and right; deep dives on 104, 543, 236, 105, 124, 437
- **Chapter 4: Java Toolkit for Trees**
  TreeNode, ArrayList, ArrayDeque, Queue, Deque, HashMap, HashSet, TreeMap, PriorityQueue, Pair and result classes, instance vs static variables, resetting shared state

**Part B: The 14 Patterns** (each follows the same 17-step teaching format)
- **Chapter 5:** Pattern 1 (Basic DFS and tree properties), Pattern 2 (BFS and level order)
- **Chapter 6:** Pattern 3 (Top-down recursion), Pattern 4 (Bottom-up recursion)
- **Chapter 7:** Pattern 5 (Comparison and transformation), Pattern 6 (Paths and backtracking)
- **Chapter 8:** Pattern 7 (LCA), Pattern 8 (Tree construction)
- **Chapter 9:** Pattern 9 (BST properties)
- **Chapter 10:** Pattern 10 (Views and coordinates), Pattern 11 (Serialization and structural changes)
- **Chapter 11:** Pattern 12 (Tree DP), Pattern 13 (Tree to graph)
- **Chapter 12:** Pattern 14 (Advanced: Morris, binary lifting, Euler tour, rerooting, Trie, N-ary). Split into **Essential** (Trie, N-ary, Morris awareness) and **Optional** (binary lifting, Euler tour, rerooting, advanced LCA)

**Part C: Interview Skills**
- **Chapter 13:** Decision tree: which approach for which problem
- **Chapter 14:** Amazon SDE interview strategy and 10 mock problems (solutions withheld)
- **Chapter 15:** Interactive learning mode (hint system and code review protocol)

**Part D: Cheat Sheets**
- **Chapter 16:** Pattern recognition, recursion, complexity, and common-mistakes cheat sheets

---

# 30-Day Preparation Roadmap

**Assumptions.** About 1.5 to 3 hours per day. Problem numbers refer to LeetCode IDs from the master sheet. "Rev" means revision of earlier problems, scheduled at roughly day +1, +3, +7 and +14 after first solving (spaced repetition). If a day takes too long, push the rest forward. Do not skip the revision.

## Week 1: Foundations and Basic DFS/BFS

| Day | Concepts and pattern | New problems | Revision | Outcome | Time |
|-----|---------------------|--------------|----------|---------|------|
| 1 | Chapter 1: terminology, types, TreeNode, call stack | 104, 111 | none | Can trace recursion on paper | 2 h |
| 2 | Pre/in/post recursive; Pattern 1 | 94, 144, 145, 100 | 104 | Three traversals recursive | 2 h |
| 3 | Iterative traversals with a stack | 94, 144 (iterative), 145 (iterative) | 100, 111 | Iterative inorder from memory | 2.5 h |
| 4 | BFS, level-size loop; Pattern 2 | 102, 107, 637 | 94 | Level-by-level template | 2 h |
| 5 | Pattern 2 continued | 103, 199, 515, 1302 | 102 | Zigzag and views via BFS | 2.5 h |
| 6 | Bottom-up intro | 110, 543, 226 | 104, 111 | Global answer vs returned value | 2.5 h |
| 7 | **Weekly revision + timed test** | Re-solve 104, 110, 543, 102, 199 without notes (20 min each) | all week | Spot weak spots | 3 h |

## Week 2: Recursion Patterns and BST

| Day | Concepts and pattern | New problems | Revision | Outcome | Time |
|-----|---------------------|--------------|----------|---------|------|
| 8 | Pattern 3: top-down | 112, 129, 1448 | 543 | Pass info downward | 2 h |
| 9 | Pattern 5: comparison | 101, 572, 617, 951 | 100 | Two-tree recursion | 2 h |
| 10 | Pattern 6: backtracking | 257, 113, 988 | 112 | Add, recurse, undo | 2.5 h |
| 11 | Pattern 6: prefix sum | 437 | 113, 257 | Prefix-sum HashMap on trees | 2.5 h |
| 12 | Pattern 9: BST basics | 700, 701, 98, 530 | 94 | Bounds-based validation | 2.5 h |
| 13 | Pattern 9 continued | 230, 173, 653, 538 | 98 | Inorder = sorted | 2.5 h |
| 14 | **Weekly revision + mixed test** | Re-solve 98, 437, 113, 199, 110 (timed) | weeks 1 to 2 | Mixed-pattern fluency | 3 h |

## Week 3: LCA, Construction, Views, Serialization

| Day | Concepts and pattern | New problems | Revision | Outcome | Time |
|-----|---------------------|--------------|----------|---------|------|
| 15 | Pattern 7: LCA | 235, 236 | 543 | Explain LCA return logic aloud | 2.5 h |
| 16 | Pattern 7 continued | 1123, 2096 | 236 | LCA variations | 2.5 h |
| 17 | Pattern 8: construction | 108, 105 | 98 | Index management | 2.5 h |
| 18 | Pattern 8 continued | 106, 1008, 450 | 105 | Boundaries and base cases | 3 h |
| 19 | Pattern 10: coordinates | 662, 987 | 102 | HD, row, col, TreeMap | 3 h |
| 20 | Pattern 11: serialization | 297, 114 | 105 | Preorder with null markers | 2.5 h |
| 21 | **Weekly revision + timed mock** | 236, 105, 297 (timed, 30 min each) | weeks 1 to 3 | Hard-ish problems under time | 3 h |

## Week 4: Tree DP, Tree-to-Graph, Advanced, Mock Interviews

| Day | Concepts and pattern | New problems | Revision | Outcome | Time |
|-----|---------------------|--------------|----------|---------|------|
| 22 | Pattern 12: tree DP | 337, 979 | 543 | State design (rob/skip) | 2.5 h |
| 23 | Pattern 12 continued | 124, 687 | 543, 337 | Return one branch, update global with two | 3 h |
| 24 | Pattern 12 continued | 968, 333 | 124 | Multi-state returns | 3 h |
| 25 | Pattern 13: tree to graph | 863, 2385 | 236 | Parent map plus BFS | 2.5 h |
| 26 | Pattern 14 essentials | 208, 589, Morris on 94 | 863 | Trie and N-ary comfortable | 2.5 h |
| 27 | Mixed set (no pattern label given) | 99, 652, 1530 | all red items | Recognise patterns cold | 3 h |
| 28 | **Mock interview 1 and 2** (Chapter 14) | two mocks, 45 min each | weak list | Practise talking while coding | 3 h |
| 29 | **Mock interview 3 and 4** | two mocks | weak list | Handle follow-ups | 3 h |
| 30 | **Final revision** | Re-solve every "Must Do, Rev = Y" problem you still hesitate on | everything | Confidence and a clean checklist | 3 h |

**Rules of thumb**
- Read the problem, then close the solution tab. Struggle for at least 15 minutes before asking for hints (see the hint system in Chapter 15).
- Any problem you needed a hint for goes into the revision queue.
- After solving, write one sentence: "This is a ___ pattern because ___."

---

# Progress Tracking Checklist

Copy this and tick as you go.

**Concepts**
- [ ] Terminology and tree types (Ch. 1)
- [ ] Call-stack trace of a recursive tree function (Ch. 1)
- [ ] All three DFS traversals, recursive and iterative (Ch. 2)
- [ ] BFS with level-size loop (Ch. 2)
- [ ] Zigzag, vertical, boundary, Morris (Ch. 2)

**Patterns (tick when you can solve two problems without hints)**
- [ ] 1 Basic DFS  - [ ] 2 BFS  - [ ] 3 Top-down  - [ ] 4 Bottom-up
- [ ] 5 Comparison  - [ ] 6 Paths/backtracking  - [ ] 7 LCA  - [ ] 8 Construction
- [ ] 9 BST  - [ ] 10 Views/coordinates  - [ ] 11 Serialization/structure
- [ ] 12 Tree DP  - [ ] 13 Tree to graph  - [ ] 14 Advanced

**Milestones**
- [ ] Level 1 sheet complete  - [ ] Level 2 complete  - [ ] Level 3 complete
- [ ] Level 4 "Must Do" complete  - [ ] Level 5 "Must Do" complete
- [ ] 4 mock interviews done  - [ ] Every "Rev = Y" problem re-solved at least twice

---

# Master Problem Sheet (100 unique problems)

> **Verification note:** problem numbers, names and difficulty labels are written from memory and follow LeetCode's standard URL pattern (`leetcode.com/problems/<slug>/`). I did not open each link live, so click through and confirm before relying on any of them. Difficulty is LeetCode's own label, so a few problems sit in a level that looks off (for example 102 is Medium but belongs with the basics). Priorities are my teaching judgement. I make no claim about how often Amazon asks any of these.

Legend: **Prio** = Must Do / Recommended / Optional. **Time** = realistic first-attempt minutes. **Rev** = revisit via spaced repetition (Y/N). **Pre** = LeetCode numbers to solve first.


## Level 1 — Fundamentals

| # | LC | Problem | Diff | Primary | Secondary | Pre | What it teaches | Prio | Time | Rev |
|---|----|---------|------|---------|-----------|-----|-----------------|------|------|-----|
| 1 | 94 | [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) | Easy | Traversal | BST ordering | — | Left-Root-Right; recursion and explicit stack | Must Do | 15 min | Y |
| 2 | 144 | [Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) | Easy | Traversal | DFS | — | Root-Left-Right; iterative stack | Must Do | 15 min | N |
| 3 | 145 | [Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/) | Easy | Traversal | Bottom-up | — | Children before parent | Must Do | 20 min | Y |
| 4 | 102 | [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | Medium | BFS | — | — | Queue plus level-size loop | Must Do | 20 min | Y |
| 5 | 104 | [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Basic DFS | Bottom-up | — | Your first recursion: return height | Must Do | 10 min | Y |
| 6 | 111 | [Minimum Depth of Binary Tree](https://leetcode.com/problems/minimum-depth-of-binary-tree/) | Easy | Basic DFS | BFS | 104 | The "leaf" definition trap | Must Do | 15 min | Y |
| 7 | 100 | [Same Tree](https://leetcode.com/problems/same-tree/) | Easy | Comparison | — | 104 | Recursing on two trees at once | Must Do | 10 min | N |
| 8 | 101 | [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) | Easy | Comparison | BFS | 100 | Mirror comparison | Must Do | 15 min | N |
| 9 | 226 | [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Transformation | — | 104 | Swapping children; return the node | Must Do | 10 min | N |
| 10 | 110 | [Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Bottom-up | Basic DFS | 104 | Height with a -1 sentinel | Must Do | 20 min | Y |
| 11 | 543 | [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | Easy | Bottom-up | Global answer | 104 | Global answer vs returned value | Must Do | 20 min | Y |
| 12 | 112 | [Path Sum](https://leetcode.com/problems/path-sum/) | Easy | Top-down | Path | — | Pass remaining sum; check leaf | Must Do | 15 min | N |
| 13 | 404 | [Sum of Left Leaves](https://leetcode.com/problems/sum-of-left-leaves/) | Easy | Basic DFS | Top-down | — | Passing an isLeft flag | Recommended | 15 min | N |
| 14 | 257 | [Binary Tree Paths](https://leetcode.com/problems/binary-tree-paths/) | Easy | Backtracking | Top-down | 112 | Building and undoing a path | Must Do | 20 min | Y |
| 15 | 700 | [Search in a Binary Search Tree](https://leetcode.com/problems/search-in-a-binary-search-tree/) | Easy | BST | — | — | Prune using ordering | Must Do | 10 min | N |
| 16 | 108 | [Convert Sorted Array to BST](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) | Easy | Construction | BST | — | Middle as root, index bounds | Must Do | 20 min | Y |
| 17 | 559 | [Maximum Depth of N-ary Tree](https://leetcode.com/problems/maximum-depth-of-n-ary-tree/) | Easy | N-ary | Basic DFS | 104 | Looping over a children list | Recommended | 10 min | N |
| 18 | 589 | [N-ary Tree Preorder Traversal](https://leetcode.com/problems/n-ary-tree-preorder-traversal/) | Easy | N-ary | Traversal | 144 | Iterative: push children reversed | Recommended | 15 min | N |
| 19 | 872 | [Leaf-Similar Trees](https://leetcode.com/problems/leaf-similar-trees/) | Easy | Traversal | — | 144 | Collecting leaves in order | Recommended | 15 min | N |
| 20 | 637 | [Average of Levels in Binary Tree](https://leetcode.com/problems/average-of-levels-in-binary-tree/) | Easy | BFS | — | 102 | Per-level aggregates | Must Do | 15 min | N |

## Level 2 — Pattern Building

| # | LC | Problem | Diff | Primary | Secondary | Pre | What it teaches | Prio | Time | Rev |
|---|----|---------|------|---------|-----------|-----|-----------------|------|------|-----|
| 21 | 107 | [Binary Tree Level Order Traversal II](https://leetcode.com/problems/binary-tree-level-order-traversal-ii/) | Medium | BFS | — | 102 | Reverse level order | Recommended | 10 min | N |
| 22 | 103 | [Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) | Medium | BFS | — | 102 | Direction flag per level | Must Do | 20 min | Y |
| 23 | 199 | [Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) | Medium | BFS | Right-first DFS | 102 | Last node per level | Must Do | 20 min | Y |
| 24 | 515 | [Find Largest Value in Each Tree Row](https://leetcode.com/problems/find-largest-value-in-each-tree-row/) | Medium | BFS | DFS with depth | 102 | Per-level max | Recommended | 15 min | N |
| 25 | 1302 | [Deepest Leaves Sum](https://leetcode.com/problems/deepest-leaves-sum/) | Medium | BFS | DFS with depth | 102,104 | Last level or max-depth tracking | Recommended | 15 min | N |
| 26 | 617 | [Merge Two Binary Trees](https://leetcode.com/problems/merge-two-binary-trees/) | Easy | Comparison | Transformation | 100 | Two-pointer recursion | Recommended | 15 min | N |
| 27 | 572 | [Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) | Easy | Comparison | — | 100 | isSame inside a DFS; O(m·n) | Must Do | 20 min | N |
| 28 | 530 | [Minimum Absolute Difference in BST](https://leetcode.com/problems/minimum-absolute-difference-in-bst/) | Easy | BST | Inorder | 94 | Sorted neighbours are closest | Must Do | 20 min | N |
| 29 | 98 | [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | BST | Top-down | 530 | Pass (min,max) bounds | Must Do | 25 min | Y |
| 30 | 701 | [Insert into a Binary Search Tree](https://leetcode.com/problems/insert-into-a-binary-search-tree/) | Medium | BST | — | 700 | The "return the node" pattern | Must Do | 15 min | N |
| 31 | 235 | [LCA of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Medium | LCA | BST | 700 | Use ordering to pick a side | Must Do | 15 min | N |
| 32 | 236 | [LCA of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) | Medium | LCA | Bottom-up | 104 | How left/right results decide the answer | Must Do | 30 min | Y |
| 33 | 1448 | [Count Good Nodes in Binary Tree](https://leetcode.com/problems/count-good-nodes-in-binary-tree/) | Medium | Top-down | — | 104 | Pass max-so-far downward | Must Do | 20 min | Y |
| 34 | 129 | [Sum Root to Leaf Numbers](https://leetcode.com/problems/sum-root-to-leaf-numbers/) | Medium | Top-down | — | 112 | Pass running number | Must Do | 20 min | N |
| 35 | 113 | [Path Sum II](https://leetcode.com/problems/path-sum-ii/) | Medium | Backtracking | Top-down | 112,257 | Add/remove; copy at leaf | Must Do | 25 min | Y |
| 36 | 653 | [Two Sum IV - Input is a BST](https://leetcode.com/problems/two-sum-iv-input-is-a-bst/) | Easy | BST | HashSet | 94 | Inorder + two pointers or set | Recommended | 20 min | N |
| 37 | 230 | [Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | BST | Inorder | 94 | Inorder with early stop | Must Do | 20 min | Y |
| 38 | 669 | [Trim a Binary Search Tree](https://leetcode.com/problems/trim-a-binary-search-tree/) | Medium | BST | Transformation | 701 | Return-node pruning | Recommended | 25 min | N |
| 39 | 897 | [Increasing Order Search Tree](https://leetcode.com/problems/increasing-order-search-tree/) | Easy | BST | Inorder | 94 | Re-linking during inorder | Optional | 20 min | N |
| 40 | 993 | [Cousins in Binary Tree](https://leetcode.com/problems/cousins-in-binary-tree/) | Easy | BFS | Top-down | 102 | Track depth and parent | Recommended | 20 min | N |

## Level 3 — Interview Preparation

| # | LC | Problem | Diff | Primary | Secondary | Pre | What it teaches | Prio | Time | Rev |
|---|----|---------|------|---------|-----------|-----|-----------------|------|------|-----|
| 41 | 105 | [Construct Binary Tree from Preorder and Inorder](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | Medium | Construction | — | 108 | HashMap index; shared preorder index | Must Do | 35 min | Y |
| 42 | 106 | [Construct Binary Tree from Inorder and Postorder](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) | Medium | Construction | — | 105 | Postorder read from the end; build right first | Must Do | 30 min | Y |
| 43 | 114 | [Flatten Binary Tree to Linked List](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) | Medium | Structural | DFS | 144 | Reverse preorder / predecessor trick | Must Do | 30 min | Y |
| 44 | 116 | [Populating Next Right Pointers in Each Node](https://leetcode.com/problems/populating-next-right-pointers-in-each-node/) | Medium | Structural | BFS | 102 | Using next pointers as a queue | Recommended | 25 min | N |
| 45 | 117 | [Populating Next Right Pointers II](https://leetcode.com/problems/populating-next-right-pointers-in-each-node-ii/) | Medium | Structural | BFS | 116 | Non-perfect trees | Recommended | 30 min | N |
| 46 | 173 | [Binary Search Tree Iterator](https://leetcode.com/problems/binary-search-tree-iterator/) | Medium | BST | Design | 94 | Controlled inorder with a stack | Must Do | 30 min | Y |
| 47 | 450 | [Delete Node in a BST](https://leetcode.com/problems/delete-node-in-a-bst/) | Medium | BST | — | 700,701 | Three deletion cases | Must Do | 35 min | Y |
| 48 | 437 | [Path Sum III](https://leetcode.com/problems/path-sum-iii/) | Medium | Path | Prefix sum | 112,113 | Prefix-sum HashMap with backtracking | Must Do | 40 min | Y |
| 49 | 297 | [Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) | Hard | Serialization | BFS or DFS | 144,105 | Preorder with null markers | Must Do | 40 min | Y |
| 50 | 987 | [Vertical Order Traversal of a Binary Tree](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/) | Hard | Coordinates | BFS | 102 | (row, col) sorting | Must Do | 40 min | Y |
| 51 | 662 | [Maximum Width of Binary Tree](https://leetcode.com/problems/maximum-width-of-binary-tree/) | Medium | BFS | Coordinates | 102 | Index numbering 2i, 2i+1 | Must Do | 30 min | Y |
| 52 | 863 | [All Nodes Distance K in Binary Tree](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) | Medium | Tree-to-graph | BFS | 102,236 | Parent map + BFS | Must Do | 35 min | Y |
| 53 | 2385 | [Amount of Time for Binary Tree to Be Infected](https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected/) | Medium | Tree-to-graph | BFS | 863 | "Burning tree" | Must Do | 30 min | Y |
| 54 | 1110 | [Delete Nodes And Return Forest](https://leetcode.com/problems/delete-nodes-and-return-forest/) | Medium | Structural | Bottom-up | 226 | Postorder deletion | Recommended | 30 min | N |
| 55 | 814 | [Binary Tree Pruning](https://leetcode.com/problems/binary-tree-pruning/) | Medium | Structural | Bottom-up | 104 | Postorder pruning | Recommended | 20 min | N |
| 56 | 951 | [Flip Equivalent Binary Trees](https://leetcode.com/problems/flip-equivalent-binary-trees/) | Medium | Comparison | — | 100 | Two valid pairings | Recommended | 25 min | N |
| 57 | 1008 | [Construct BST from Preorder Traversal](https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/) | Medium | Construction | BST | 98,105 | Upper-bound trick, O(n) | Recommended | 30 min | N |
| 58 | 1382 | [Balance a Binary Search Tree](https://leetcode.com/problems/balance-a-binary-search-tree/) | Medium | BST | Construction | 94,108 | Inorder then rebuild | Recommended | 25 min | N |
| 59 | 538 | [Convert BST to Greater Tree](https://leetcode.com/problems/convert-bst-to-greater-tree/) | Medium | BST | Reverse inorder | 94 | Reverse inorder running sum | Recommended | 20 min | N |
| 60 | 1026 | [Maximum Difference Between Node and Ancestor](https://leetcode.com/problems/maximum-difference-between-node-and-ancestor/) | Medium | Top-down | — | 1448 | Pass both min and max | Recommended | 20 min | N |

## Level 4 — Advanced Amazon SDE Preparation

| # | LC | Problem | Diff | Primary | Secondary | Pre | What it teaches | Prio | Time | Rev |
|---|----|---------|------|---------|-----------|-----|-----------------|------|------|-----|
| 61 | 124 | [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | Hard | Tree DP | Bottom-up | 543 | Return one branch, update global with two | Must Do | 45 min | Y |
| 62 | 968 | [Binary Tree Cameras](https://leetcode.com/problems/binary-tree-cameras/) | Hard | Tree DP | Greedy | 337 | Three-state return | Recommended | 45 min | Y |
| 63 | 337 | [House Robber III](https://leetcode.com/problems/house-robber-iii/) | Medium | Tree DP | — | 543 | (rob, skip) pair | Must Do | 30 min | Y |
| 64 | 333 | [Largest BST Subtree](https://leetcode.com/problems/largest-bst-subtree/) | Medium | Tree DP | BST | 98 | Return (isBST,size,min,max) | Recommended | 40 min | Y |
| 65 | 1373 | [Maximum Sum BST in Binary Tree](https://leetcode.com/problems/maximum-sum-bst-in-binary-tree/) | Hard | Tree DP | BST | 333 | Same info plus sum | Recommended | 40 min | N |
| 66 | 979 | [Distribute Coins in Binary Tree](https://leetcode.com/problems/distribute-coins-in-binary-tree/) | Medium | Tree DP | Bottom-up | 543 | Excess flowing across edges | Must Do | 30 min | Y |
| 67 | 687 | [Longest Univalue Path](https://leetcode.com/problems/longest-univalue-path/) | Medium | Bottom-up | Global answer | 543 | Diameter variant | Recommended | 30 min | N |
| 68 | 1372 | [Longest ZigZag Path in a Binary Tree](https://leetcode.com/problems/longest-zigzag-path-in-a-binary-tree/) | Medium | Path | DP | 104 | Pass direction downward | Recommended | 30 min | N |
| 69 | 99 | [Recover Binary Search Tree](https://leetcode.com/problems/recover-binary-search-tree/) | Medium | BST | Inorder | 98,94 | Find two swapped nodes | Must Do | 40 min | Y |
| 70 | 889 | [Construct from Preorder and Postorder](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-postorder-traversal/) | Medium | Construction | — | 105,106 | Ambiguity; left subtree size | Optional | 40 min | N |
| 71 | 1530 | [Number of Good Leaf Nodes Pairs](https://leetcode.com/problems/number-of-good-leaf-nodes-pairs/) | Medium | Bottom-up | Distance | 543 | Return leaf-distance counts | Recommended | 40 min | N |
| 72 | 988 | [Smallest String Starting From Leaf](https://leetcode.com/problems/smallest-string-starting-from-leaf/) | Medium | Backtracking | Top-down | 257 | Reverse path comparison | Recommended | 30 min | N |
| 73 | 652 | [Find Duplicate Subtrees](https://leetcode.com/problems/find-duplicate-subtrees/) | Medium | Serialization | HashMap | 297 | Subtree signatures | Recommended | 35 min | N |
| 74 | 449 | [Serialize and Deserialize BST](https://leetcode.com/problems/serialize-and-deserialize-bst/) | Medium | Serialization | BST | 297,1008 | Preorder only, using bounds | Recommended | 35 min | N |
| 75 | 1325 | [Delete Leaves With a Given Value](https://leetcode.com/problems/delete-leaves-with-a-given-value/) | Medium | Structural | Bottom-up | 814 | Postorder cascade | Optional | 15 min | N |
| 76 | 508 | [Most Frequent Subtree Sum](https://leetcode.com/problems/most-frequent-subtree-sum/) | Medium | Bottom-up | HashMap | 543 | Return sum, record in map | Recommended | 25 min | N |
| 77 | 894 | [All Possible Full Binary Trees](https://leetcode.com/problems/all-possible-full-binary-trees/) | Medium | Construction | Memoization | 95 | Generating trees recursively | Optional | 40 min | N |
| 78 | 95 | [Unique Binary Search Trees II](https://leetcode.com/problems/unique-binary-search-trees-ii/) | Medium | Construction | Recursion | 108 | Generate all trees for a range | Recommended | 45 min | N |
| 79 | 96 | [Unique Binary Search Trees](https://leetcode.com/problems/unique-binary-search-trees/) | Medium | DP | BST | 95 | Catalan-number DP | Recommended | 25 min | N |
| 80 | 1339 | [Maximum Product of Splitted Binary Tree](https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/) | Medium | Bottom-up | — | 508 | Total sum then subtree sums | Recommended | 30 min | N |

## Level 5 — Interview Mastery

| # | LC | Problem | Diff | Primary | Secondary | Pre | What it teaches | Prio | Time | Rev |
|---|----|---------|------|---------|-----------|-----|-----------------|------|------|-----|
| 81 | 1123 | [LCA of Deepest Leaves](https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/) | Medium | LCA | Bottom-up | 236,104 | Return (node, depth) | Must Do | 35 min | Y |
| 82 | 865 | [Smallest Subtree with all the Deepest Nodes](https://leetcode.com/problems/smallest-subtree-with-all-the-deepest-nodes/) | Medium | LCA | Bottom-up | 1123 | Same idea, different wording | Recommended | 20 min | N |
| 83 | 834 | [Sum of Distances in Tree](https://leetcode.com/problems/sum-of-distances-in-tree/) | Hard | Rerooting DP | Graph | 543,337 | Two-pass rerooting | Optional | 60 min | Y |
| 84 | 1519 | [Number of Nodes in Sub-Tree With Same Label](https://leetcode.com/problems/number-of-nodes-in-the-sub-tree-with-the-same-label/) | Medium | Tree DP | Graph | 508 | Returning count arrays | Optional | 40 min | N |
| 85 | 2096 | [Step-By-Step Directions From a Binary Tree Node to Another](https://leetcode.com/problems/step-by-step-directions-from-a-binary-tree-node-to-another/) | Medium | LCA | Path | 236 | Root paths, strip common prefix | Recommended | 40 min | N |
| 86 | 1483 | [Kth Ancestor of a Tree Node](https://leetcode.com/problems/kth-ancestor-of-a-tree-node/) | Hard | Binary lifting | — | — | up[j][v] table | Optional | 50 min | N |
| 87 | 208 | [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | Trie | — | — | 26-child node | Must Do | 30 min | Y |
| 88 | 212 | [Word Search II](https://leetcode.com/problems/word-search-ii/) | Hard | Trie | Backtracking | 208 | Trie-guided DFS | Recommended | 50 min | N |
| 89 | 331 | [Verify Preorder Serialization of a Binary Tree](https://leetcode.com/problems/verify-preorder-serialization-of-a-binary-tree/) | Medium | Serialization | Stack | 297 | Slot counting | Optional | 30 min | N |
| 90 | 2458 | [Height of Binary Tree After Subtree Removal Queries](https://leetcode.com/problems/height-of-binary-tree-after-subtree-removal-queries/) | Hard | Tree DP | Euler tour | 104 | Precompute top-2 heights | Optional | 60 min | N |
| 91 | 971 | [Flip Binary Tree To Match Preorder Traversal](https://leetcode.com/problems/flip-binary-tree-to-match-preorder-traversal/) | Medium | Top-down | Backtracking | 144 | Greedy flips | Optional | 30 min | N |
| 92 | 623 | [Add One Row to Tree](https://leetcode.com/problems/add-one-row-to-tree/) | Medium | Structural | BFS | 102 | Inserting at a depth | Optional | 20 min | N |
| 93 | 1145 | [Binary Tree Coloring Game](https://leetcode.com/problems/binary-tree-coloring-game/) | Medium | Bottom-up | Counting | 104 | Three region sizes | Optional | 35 min | N |
| 94 | 2049 | [Count Nodes With the Highest Score](https://leetcode.com/problems/count-nodes-with-the-highest-score/) | Medium | Bottom-up | Counting | 104 | Subtree sizes | Optional | 30 min | N |
| 95 | 1766 | [Tree of Coprimes](https://leetcode.com/problems/tree-of-coprimes/) | Hard | Backtracking | Graph | — | DFS with per-value stacks | Optional | 60 min | N |
| 96 | 2003 | [Smallest Missing Genetic Value in Each Subtree](https://leetcode.com/problems/smallest-missing-genetic-value-in-each-subtree/) | Hard | Tree DP | Small-to-large | — | Only ancestors of value 1 matter | Optional | 60 min | N |
| 97 | 1932 | [Merge BSTs to Create Single BST](https://leetcode.com/problems/merge-bsts-to-create-single-bst/) | Hard | BST | Construction | 98 | Root map and validation | Optional | 60 min | N |
| 98 | 2641 | [Cousins in Binary Tree II](https://leetcode.com/problems/cousins-in-binary-tree-ii/) | Medium | BFS | — | 102,993 | Level sum minus siblings | Recommended | 30 min | N |
| 99 | 1457 | [Pseudo-Palindromic Paths in a Binary Tree](https://leetcode.com/problems/pseudo-palindromic-paths-in-a-binary-tree/) | Medium | Top-down | Bitmask | 257 | Parity mask passed down | Recommended | 25 min | N |
| 100 | 1104 | [Path In Zigzag Labelled Binary Tree](https://leetcode.com/problems/path-in-zigzag-labelled-binary-tree/) | Medium | Math | Ancestors | — | Level arithmetic, finding parents | Optional | 30 min | N |

**Total: 100 problems.**


## Supplementary topics that are not free LeetCode problems

Some topics you asked for have no free LeetCode problem. Practise them on GeeksforGeeks or from the LeetCode premium list.

| Topic | Where to practise | Note |
|-------|-------------------|------|
| Boundary Traversal | LeetCode 545 (premium), GeeksforGeeks "Boundary Traversal of binary tree" | Left boundary, leaves, reversed right boundary |
| Top View / Bottom View | GeeksforGeeks "Top View of Binary Tree", "Bottom View of Binary Tree" | Horizontal distance with a queue and TreeMap |
| Left View | GeeksforGeeks "Left View of Binary Tree" | Same idea as 199, mirrored |
| Vertical Order (unsorted) | LeetCode 314 (premium) | Simpler than 987 |
| Inorder Successor in BST | LeetCode 285 (premium), 510 (premium) | BST search that remembers the last left turn |
| Floor / Ceil in BST | GeeksforGeeks "Floor in BST", "Ceil in BST" | Walk down and remember candidates |
| Kth Largest in BST | GeeksforGeeks "Kth largest element in BST" | Reverse inorder (see 538) |
| Burning Tree | GeeksforGeeks "Burning Tree" | Same as 2385 |
| Morris Traversal | Redo 94 and 144 using Morris | Constant extra space |
| Euler Tour | Practise on 2458 or write your own | Entry/exit times |

---

# Chapter 1: Tree Fundamentals

## 1.1 What is a tree?

A **tree** is a way to store data in a hierarchy, like a family tree or a folder structure on your computer.

- There is one starting item called the **root**.
- Every other item hangs below exactly one item above it.
- There are **no loops**. You can never walk down and come back to where you started.

```
Folder structure (a real tree)

        C:\
       /   \
   Docs     Games
   /  \        \
 cv   notes    chess
```

A tree with N nodes always has exactly **N - 1 edges**. Remember this; it appears in complexity arguments.

Why do interviews love trees? Because a tree is *recursive by nature*: every node is the root of a smaller tree. If you can solve a problem for the root by trusting that it is already solved for the children, you have solved it for the whole tree. Most of this handbook is about using that one idea.

---

## 1.2 Terminology

Use this tree for every definition below.

```
            1          <- level 0 (root)
          /   \
         2     3       <- level 1
        / \     \
       4   5     6     <- level 2
      /
     7                 <- level 3
```

| Term | Meaning | Example in the tree above |
|------|---------|---------------------------|
| **Node** | One item that holds a value | 1, 2, 3, ... 7 |
| **Edge** | A connection between a parent and a child | 1-2, 2-4 |
| **Root** | The top node, with no parent | 1 |
| **Parent** | The node directly above | parent of 5 is 2 |
| **Child** | A node directly below | children of 2 are 4 and 5 |
| **Sibling** | Nodes with the same parent | 4 and 5 |
| **Leaf** | A node with no children | 7, 5, 6 |
| **Internal node** | A node with at least one child | 1, 2, 3, 4 |
| **Ancestor** | Any node on the path from the root to this node, excluding itself | ancestors of 7: 4, 2, 1 |
| **Descendant** | Any node below this node | descendants of 2: 4, 5, 7 |
| **Subtree** | A node plus all its descendants | subtree of 2 = {2, 4, 5, 7} |
| **Level** | Distance from the root, with the root at level 0 | 7 is at level 3 |
| **Depth of a node** | Number of edges from the root down to it | depth of 7 is 3 |
| **Height of a node** | Number of edges on the longest path down to a leaf | height of 2 is 2; height of 7 is 0 |
| **Height of the tree** | Height of the root | 3 |

**Warning about definitions.** Textbooks count height in *edges* (a single node has height 0). LeetCode's "Maximum Depth" (problem 104) counts in *nodes* (a single node has depth 1). The tree above has height 3 in edges and max depth 4 in nodes. In an interview, **ask which one the interviewer means**. In code, the difference is only whether the null case returns 0 (nodes) or -1 (edges).

**Depth vs height, one line each**
- Depth looks *up* (distance from the root).
- Height looks *down* (distance to the deepest leaf).

---

## 1.3 Types of binary trees

A **binary tree** is a tree where every node has **at most 2 children**, called left and right. The left/right distinction matters: a node whose only child is on the left is a different tree from one whose only child is on the right.

### Binary Search Tree (BST)
A binary tree where for **every** node: all values in the left subtree are smaller, and all values in the right subtree are larger (we assume no duplicates unless the problem says otherwise).

```
        8
       / \
      3   10
     / \    \
    1   6    14
       / \   /
      4   7 13
```

Key fact: an **inorder traversal of a BST gives sorted order**. We use this constantly.

Common trap: it is not enough that each node is bigger than its left child and smaller than its right child. The rule applies to the *whole* subtree. (Problem 98 tests exactly this.)

### Full binary tree
Every node has **0 or 2** children. Nobody has exactly one.

```
      1
     / \
    2   3
       / \
      4   5
```

### Complete binary tree
Every level is completely filled **except possibly the last**, and the last level is filled **from left to right** with no gaps. Heaps use this shape.

```
        1
       / \
      2   3
     / \  /
    4  5 6
```

Because there are no gaps, a complete tree fits neatly in an array: node at index `i` has children at `2i+1` and `2i+2` (0-indexed).

### Perfect binary tree
All internal nodes have 2 children and all leaves are at the same level. A perfect tree of height h (edges) has **2^(h+1) - 1** nodes.

```
        1
       / \
      2   3
     / \ / \
    4  5 6  7
```

### Balanced binary tree
There are several definitions. The one used in interviews (LeetCode 110) is: **for every node, the heights of its left and right subtrees differ by at most 1.** A balanced tree with N nodes has height about log2(N), which is why searching in a balanced BST is fast.

### Skewed binary tree
Every node has only one child, always on the same side. It behaves like a linked list. Height is N, which is the worst case for most tree algorithms.

```
  1            1
   \          /
    2        2
     \      /
      3    3
 right-skewed   left-skewed
```

### How the types relate (a common source of confusion)
- Every perfect tree is full and complete.
- A tree can be complete but not full (the example above: node 3 has only one child).
- A tree can be full but not complete (the full example above).
- A BST can have any shape, including skewed, so a BST is **not** automatically balanced.

### N-ary tree
Each node can have any number of children. Used for file systems, org charts, DOM trees.

```
        1
      / | \
     2  3  4
    /|     |
   5 6     7
```

---

## 1.4 Tree representation in Java

### Binary tree: the LeetCode TreeNode

```java
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
```

A tree is represented by **a reference to its root node**. `null` means "no tree here" (an empty tree). That is why `root == null` is the standard base case.

Building the small tree below by hand:

```
      1
     / \
    2   3
```

```java
TreeNode root = new TreeNode(1);
root.left  = new TreeNode(2);
root.right = new TreeNode(3);
```

### N-ary tree

```java
class Node {
    int val;
    List<Node> children;

    Node() { children = new ArrayList<>(); }
    Node(int val) { this.val = val; children = new ArrayList<>(); }
}
```

### Array representation (complete trees only)

```
Tree:      1            Array: [1, 2, 3, 4, 5, 6]
          / \                   0  1  2  3  4  5
         2   3
        / \  /           children of i  -> 2i+1, 2i+2
       4  5 6            parent of i    -> (i-1)/2
```

LeetCode shows trees as level-order arrays with `null` for missing nodes, e.g. `[1,2,3,null,4]` means:

```
    1
   / \
  2   3
   \
    4
```

---

## 1.5 Recursion and the call stack, explained from zero

You asked me not to assume anything, so this section goes slowly.

### Step 1: What happens when a function calls itself?

Every time a function is called, Java creates a **frame** on the **call stack**. A frame stores:
1. the function's parameters,
2. its local variables,
3. **where to resume** in the caller when this call finishes.

The stack is last-in, first-out. The most recent call is on top and must finish first.

When a call finishes, its frame is **popped**, the returned value is handed back to the caller, and the caller **resumes on the line right after the call**.

### Step 2: A tiny non-tree example

```java
int sumTo(int n) {
    if (n == 0) return 0;          // base case
    return n + sumTo(n - 1);       // trust that sumTo(n-1) works
}
```

Call `sumTo(3)`:

```
Going down (calls pile up):         Coming back (frames pop, values return):

 sumTo(0)  <- top, returns 0         sumTo(0) returns 0
 sumTo(1)  waiting: 1 + ?            sumTo(1) = 1 + 0 = 1
 sumTo(2)  waiting: 2 + ?            sumTo(2) = 2 + 1 = 3
 sumTo(3)  waiting: 3 + ?            sumTo(3) = 3 + 3 = 6
```

Two rules for every recursive function:
1. **Base case**: when to stop.
2. **Recursive case**: shrink the problem and trust the call to solve the smaller one.

### Step 3: Why trees fit recursion perfectly

A tree is either empty (`null`) or a root with a left tree and a right tree. The definition itself mentions trees, so the code mirrors it:

```
solve(tree):
    if tree is empty:  return something simple       <- base case
    leftResult  = solve(tree.left)                   <- trust
    rightResult = solve(tree.right)                  <- trust
    combine leftResult, rightResult, tree.val        <- your actual logic
```

**The mindset shift.** Do not try to simulate the whole tree in your head. Ask only three questions:
1. What does my function promise to return for a tree rooted at `node`?
2. If I trust that promise for `node.left` and `node.right`, how do I build the answer for `node`?
3. What is the answer for an empty tree?

### Step 4: Complete worked example, Maximum Depth (LeetCode 104)

**Problem.** Return the number of nodes along the longest path from the root down to a leaf.

**Promise.** `maxDepth(node)` returns the max depth of the tree rooted at `node` (counted in nodes).

**Combine.** The deepest path goes through either the left or the right child, plus 1 for the node itself: `1 + max(leftDepth, rightDepth)`.

**Base case.** Empty tree has depth 0.

```java
class Solution {
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;                 // base case
        int leftDepth  = maxDepth(root.left);       // (A)
        int rightDepth = maxDepth(root.right);      // (B)
        return 1 + Math.max(leftDepth, rightDepth); // combine
    }
}
```

**Dry run.** Tree:

```
      3
     / \
    9   20
       /  \
      15   7
```

I label calls by the node value. `null` calls are shown as `null`.

```
maxDepth(3)
 ├─ (A) maxDepth(9)
 │    ├─ (A) maxDepth(null) -> 0
 │    ├─ (B) maxDepth(null) -> 0
 │    └─ returns 1 + max(0,0) = 1
 ├─ (B) maxDepth(20)
 │    ├─ (A) maxDepth(15)
 │    │    ├─ maxDepth(null) -> 0
 │    │    ├─ maxDepth(null) -> 0
 │    │    └─ returns 1
 │    ├─ (B) maxDepth(7)
 │    │    ├─ maxDepth(null) -> 0
 │    │    ├─ maxDepth(null) -> 0
 │    │    └─ returns 1
 │    └─ returns 1 + max(1,1) = 2
 └─ returns 1 + max(1,2) = 3
```

Answer: 3.

**Stack snapshots** (top of the stack is on the right):

| Moment | Stack (bottom to top) | What just happened |
|--------|----------------------|--------------------|
| 1 | `[3]` | Called with the root. |
| 2 | `[3, 9]` | At line (A) of node 3, we called on 9. Node 3 is paused at (A). |
| 3 | `[3, 9, null]` | Node 9 calls left. Base case reached. |
| 4 | `[3, 9]` | `null` returned 0. Execution resumes in node 9, assigning `leftDepth = 0`, then moving to (B). |
| 5 | `[3, 9, null]` | Right child of 9 is null. Base case again. |
| 6 | `[3, 9]` | Resume with `rightDepth = 0`. Compute 1 and return. |
| 7 | `[3]` | Node 9 popped. Back in node 3 at (A): `leftDepth = 1`. Now (B) starts: `[3, 20]`. |
| ... | ... | Same process for 15 and 7. |
| End | `[]` | The value 3 reaches the original caller. |

**Answering your questions about this function**

- *What happens when the function is called?* A new frame is pushed with its own `root`, `leftDepth`, `rightDepth`.
- *What happens at the base case?* No further calls. It returns 0 immediately and its frame is popped.
- *What happens on return?* The value goes back to the caller, which resumes exactly on the line after the call.
- *Where does execution resume?* After (A) it resumes with `leftDepth` filled in, then continues to (B). After (B) it resumes at the `return` line.
- *How are left and right results combined?* By `1 + Math.max(left, right)`.
- *How does the final answer reach the caller?* Each frame returns its value to the frame below it. The bottom frame (called on the real root) returns to your calling code.

**Complexity.** Each node is visited once, so **time O(N)**. The stack depth equals the tree height h, so **space O(h)**: O(log N) for a balanced tree, O(N) for a skewed tree.

---

## 1.6 Two directions of information

Every tree recursion moves information in one or both of two directions. Learning to tell them apart is the single most useful skill in this topic.

### Direction 1: Top-down (pass information to children via parameters)
The parent knows something the child needs, such as the current depth, a running sum, or allowed bounds.

```java
// Example: print each node with its depth
void visit(TreeNode node, int depth) {
    if (node == null) return;
    System.out.println(node.val + " at depth " + depth);
    visit(node.left,  depth + 1);   // pass information DOWN
    visit(node.right, depth + 1);
}
// start: visit(root, 0);
```

### Direction 2: Bottom-up (return information from children via return values)
The parent needs something the children computed, such as a height, a count, or a boolean.

```java
// Example: count nodes
int count(TreeNode node) {
    if (node == null) return 0;
    return 1 + count(node.left) + count(node.right);   // information comes UP
}
```

### Both together
Many hard problems use both (Validate BST passes bounds down and returns a boolean up). Chapter 3 treats this fully. For now, when you meet a problem, ask: **"Does the child need to know something from above, or does the parent need to know something from below?"**

---

## 1.7 How return values travel (and the classic bug)

A frequent beginner bug: calling the recursive function but ignoring its return value.

```java
// WRONG: results are thrown away
int count(TreeNode node) {
    if (node == null) return 0;
    count(node.left);       // returns a number, we dropped it
    count(node.right);
    return 1;               // always returns 1
}
```

The values come back to the line that made the call. If that line does not store or use them, they vanish. The fix is to use the result: `return 1 + count(node.left) + count(node.right);`.

A related pattern is **returning the node** when you modify the tree:

```java
// Insert into a BST (LeetCode 701), shown here to illustrate return values
TreeNode insert(TreeNode node, int val) {
    if (node == null) return new TreeNode(val);        // a new subtree to attach
    if (val < node.val) node.left  = insert(node.left,  val);  // reconnect
    else                node.right = insert(node.right, val);
    return node;                                       // hand the same root back up
}
```

Every call returns "the root of the corrected subtree", and the parent re-attaches it with an assignment. This is why `node.left = insert(node.left, val)` is correct and plain `insert(node.left, val)` would silently lose the new node when `node.left` was null.

---

## 1.8 Recursive vs iterative

| | Recursive | Iterative |
|---|-----------|-----------|
| Memory used | Java call stack | Your own `Deque`/`Stack` |
| Code length | Short and clear | Longer |
| Risk | `StackOverflowError` on very deep trees (about 10,000+ levels, depending on JVM settings) | None from depth |
| When to use | Default for DFS in interviews | When asked, or when the tree can be a skewed list of 10^5 nodes |

**Iterative DFS template** (preorder shown):

```java
List<Integer> preorder(TreeNode root) {
    List<Integer> result = new ArrayList<>();
    if (root == null) return result;
    Deque<TreeNode> stack = new ArrayDeque<>();
    stack.push(root);
    while (!stack.isEmpty()) {
        TreeNode node = stack.pop();
        result.add(node.val);
        if (node.right != null) stack.push(node.right);   // right first, so left pops first
        if (node.left  != null) stack.push(node.left);
    }
    return result;
}
```

**Iterative BFS template**:

```java
List<List<Integer>> levelOrder(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();
    if (root == null) return result;
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
        int size = queue.size();               // freeze the level size BEFORE the loop
        List<Integer> level = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            TreeNode node = queue.poll();
            level.add(node.val);
            if (node.left  != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }
        result.add(level);
    }
    return result;
}
```

Note: `ArrayDeque` does **not allow null elements**, so always check `!= null` before adding. Prefer `ArrayDeque` over the legacy `Stack` class in Java.

Chapter 2 covers all traversals in full detail.

---

## 1.9 Time and space complexity in tree problems

### Time
- If you **visit each node a constant number of times**, time is **O(N)**. This is the usual case.
- Be careful of hidden repeated work. Computing height inside every node's check (the naive Balanced Binary Tree) costs O(N) per node, so **O(N²)** in a skewed tree. The bottom-up fix returns the height and checks balance in the same pass, which is O(N). You will do this in Pattern 4.
- Searching a BST costs **O(h)**, which is O(log N) if balanced and O(N) if skewed.

### Space
- **Recursive DFS**: O(h) for the call stack.
- **BFS**: O(w), where w is the maximum width (nodes on the widest level). In a perfect tree the last level holds about N/2 nodes, so O(N).
- **Output**: if you build a result list of size N, that is also O(N), but interviewers usually count only *auxiliary* space. State which one you mean.

| Tree shape | Height h | DFS space | BFS space |
|-----------|----------|-----------|-----------|
| Balanced / perfect | log N | O(log N) | O(N) |
| Skewed | N | O(N) | O(1) |

This table is the answer to a common follow-up: "When is BFS better than DFS on memory?" (Deep, narrow trees: BFS. Wide, shallow trees: DFS.)

---

## 1.10 Common mistakes and edge cases in this chapter

1. Forgetting the `root == null` base case, which causes a `NullPointerException`.
2. Mixing up height in edges vs nodes (see 1.2).
3. Ignoring the return value of a recursive call (see 1.7).
4. Assuming a BST is balanced.
5. Assuming a node with one child is a leaf. Only a node with **both** children null is a leaf. This is the trap in Minimum Depth (111).
6. Adding `null` to an `ArrayDeque` (throws `NullPointerException`).
7. Not testing the edge cases: empty tree, single node, skewed left, skewed right, duplicate values (if allowed), negative values.

---

## 1.11 Practice for Chapter 1

Work through these in order. Try each one for at least 15 minutes before looking at hints (Chapter 15 describes the hint ladder; you can also paste your code here and I will use it).

| Order | LC | Problem | What to focus on |
|-------|----|---------|------------------|
| 1 | 104 | Maximum Depth of Binary Tree | Write it, then trace the stack on paper |
| 2 | 111 | Minimum Depth of Binary Tree | The one-child trap |
| 3 | 100 | Same Tree | Recursing on two trees at once |
| 4 | 226 | Invert Binary Tree | Return the node |
| 5 | 94 / 144 / 145 | Inorder / Preorder / Postorder | Preview of Chapter 2 |

**Self-check questions** (answer on paper before moving on)
1. What is the base case of a tree recursion, and what does it return for a count? For a boolean "all values positive"?
2. In `1 + max(left, right)`, which part is information going *up*?
3. For which tree shape does recursive DFS use the most stack space?
4. Why does `node.left = insert(node.left, v)` need the assignment?
5. A tree has 15 nodes and is perfect. What is its height in edges?  *(Answer: 3, since 2^4 - 1 = 15.)*

---

## What comes next

**Chapter 2: Tree Traversals.** Preorder, inorder, postorder, level order, reverse level order, zigzag, vertical, boundary and Morris, each with recursive and iterative Java, dry runs, stack/queue pictures, and how to choose the right traversal.

Say **"Chapter 2"** to continue, or paste your attempt at any Chapter 1 problem for feedback.
