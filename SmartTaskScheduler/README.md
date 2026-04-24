# ⚡ Smart Task Scheduler — Greedy Algorithms Mini Project

A JavaFX-based desktop application demonstrating 3 core Greedy Algorithms
used in competitive coding and DSA.

---

## 📁 Project Structure

```
SmartTaskScheduler/
├── src/
│   └── scheduler/
│       ├── MainApp.java          ← JavaFX UI (run this)
│       └── GreedyAlgorithms.java ← All 3 algorithm logic
└── README.md
```

---

## ⚙️ How to Run

### Requirements
- Java JDK 11 or higher
- JavaFX SDK (download from https://openjfx.io)

### Steps

**Step 1: Download JavaFX SDK**
Go to https://openjfx.io → Download → Extract to a folder like:
`C:\javafx-sdk-21\` (Windows) or `/opt/javafx-sdk-21/` (Linux/Mac)

**Step 2: Compile**
```bash
cd SmartTaskScheduler
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml -d out src/scheduler/*.java
```

**Step 3: Run**
```bash
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml -cp out scheduler.MainApp
```

### Easier Option — Use IntelliJ IDEA
1. Open IntelliJ → New Project from Existing Sources
2. Add JavaFX as a library (File → Project Structure → Libraries)
3. Add VM Options in Run Configuration:
   `--module-path /path/to/javafx/lib --add-modules javafx.controls`
4. Run MainApp.java

---

## 🧠 Algorithms Covered

### 1. Job Sequencing with Deadlines
- **Input:** Jobs with name, deadline, profit
- **Greedy Choice:** Sort by profit descending
- **Goal:** Maximize total profit
- **Time Complexity:** O(n²)
- **Space Complexity:** O(n)

### 2. Activity Selection Problem
- **Input:** Activities with start and end times
- **Greedy Choice:** Sort by finish time ascending
- **Goal:** Maximum non-overlapping activities
- **Time Complexity:** O(n log n)
- **Space Complexity:** O(n)

### 3. Huffman Coding
- **Input:** Symbols with frequencies
- **Greedy Choice:** Always merge two lowest-frequency nodes
- **Data Structure Used:** Min-Heap (Priority Queue)
- **Goal:** Minimum total encoding bits
- **Time Complexity:** O(n log n)
- **Space Complexity:** O(n)

---

## 🎯 Viva Questions & Answers

**Q1: What is a Greedy Algorithm?**
A: An algorithm that makes the locally optimal choice at each step with the
   hope of finding a global optimum. It never reconsiders past choices.

**Q2: When does Greedy work correctly?**
A: When the problem has:
   - Greedy Choice Property: Local optimal → Global optimal
   - Optimal Substructure: Optimal solution contains optimal sub-solutions

**Q3: Why sort by profit in Job Sequencing?**
A: To ensure we schedule highest-value jobs first, maximizing total profit.
   This is the greedy choice — pick the most profitable job available.

**Q4: Why sort by finish time in Activity Selection?**
A: Choosing the earliest-ending activity leaves maximum time for future
   activities. This greedy choice is provably optimal.

**Q5: What data structure does Huffman use and why?**
A: Min-Heap (Priority Queue). It allows O(log n) extraction of the two
   minimum frequency nodes at each step — essential for the greedy merge.

**Q6: What is the difference between Greedy and DP?**
A: Greedy makes one irrevocable choice per step (O(n log n) typically).
   DP explores all subproblems and stores results (O(n²) or more).
   Greedy is faster but only works for specific problem types.

**Q7: What is an Adjacency Matrix? (bonus from previous project)**
A: An n×n matrix where entry [i][j] = 1 if nodes i and j are connected.

**Q8: Can Huffman coding be applied to any data?**
A: Yes! It's used in JPEG, MP3, ZIP — anywhere data compression is needed.

**Q9: What is the time complexity of building a Huffman tree?**
A: O(n log n) — we do n-1 merge operations, each costing O(log n)
   due to the priority queue.

**Q10: Prove Activity Selection greedy is optimal.**
A: Exchange argument — if any optimal solution picks activity X instead
   of the earliest-finishing Y, we can swap Y in and the solution
   remains valid (Y ends no later than X, so no conflicts introduced).

---

## 📊 Sample Input/Output

### Job Sequencing
Input: J1(d=2,p=100), J2(d=1,p=19), J3(d=2,p=27), J4(d=1,p=25), J5(d=3,p=15)
Output: Scheduled: J1, J3, J5 | Total Profit: ₹142

### Activity Selection
Input: A1[1-3], A2[2-5], A3[4-7], A4[1-8], A5[5-9], A6[8-10]
Output: Selected: A1, A3, A6 (3 activities)

### Huffman Coding
Input: A(5), B(9), C(12), D(13), E(16), F(45)
Output: F→0, C→100, D→101, A→1100, B→1101, E→111
        Original: 688 bits → Compressed: 224 bits
