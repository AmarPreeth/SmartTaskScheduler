package scheduler;

import java.util.*;

public class GreedyAlgorithms {

    // ─────────────────────────────────────────────
    // 1. JOB SEQUENCING WITH DEADLINES
    //    Greedy: Sort by profit (desc), assign to
    //    latest available slot before deadline.
    //    Time Complexity: O(n^2)
    // ─────────────────────────────────────────────
    public static class Job {
        public String name;
        public int deadline;
        public int profit;

        public Job(String name, int deadline, int profit) {
            this.name = name;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    public static class JobResult {
        public List<String> scheduledJobs;
        public int totalProfit;
        public String steps;

        public JobResult(List<String> jobs, int profit, String steps) {
            this.scheduledJobs = jobs;
            this.totalProfit = profit;
            this.steps = steps;
        }
    }

    public static JobResult jobSequencing(List<Job> jobs) {
        // Sort jobs by profit in descending order (Greedy choice)
        jobs.sort((a, b) -> b.profit - a.profit);

        int maxDeadline = jobs.stream().mapToInt(j -> j.deadline).max().orElse(0);
        String[] slots = new String[maxDeadline + 1];
        Arrays.fill(slots, null);

        StringBuilder steps = new StringBuilder();
        steps.append("Sorted by profit (descending):\n");
        for (Job j : jobs) {
            steps.append("  ").append(j.name)
                 .append(" | Deadline: ").append(j.deadline)
                 .append(" | Profit: ₹").append(j.profit).append("\n");
        }
        steps.append("\nScheduling:\n");

        List<String> scheduled = new ArrayList<>();
        int totalProfit = 0;

        for (Job job : jobs) {
            // Find latest free slot before or at deadline
            for (int t = job.deadline; t >= 1; t--) {
                if (slots[t] == null) {
                    slots[t] = job.name;
                    scheduled.add(job.name);
                    totalProfit += job.profit;
                    steps.append("  ✓ ").append(job.name)
                         .append(" → Slot ").append(t)
                         .append(" (Profit +₹").append(job.profit).append(")\n");
                    break;
                }
            }
        }

        steps.append("\nTotal Profit: ₹").append(totalProfit);
        return new JobResult(scheduled, totalProfit, steps.toString());
    }

    // ─────────────────────────────────────────────
    // 2. ACTIVITY SELECTION PROBLEM
    //    Greedy: Always pick activity that finishes
    //    earliest (maximizes remaining time).
    //    Time Complexity: O(n log n)
    // ─────────────────────────────────────────────
    public static class Activity {
        public String name;
        public int start;
        public int end;

        public Activity(String name, int start, int end) {
            this.name = name;
            this.start = start;
            this.end = end;
        }
    }

    public static class ActivityResult {
        public List<Activity> selected;
        public String steps;

        public ActivityResult(List<Activity> selected, String steps) {
            this.selected = selected;
            this.steps = steps;
        }
    }

    public static ActivityResult activitySelection(List<Activity> activities) {
        // Sort by finish time (Greedy choice)
        activities.sort((a, b) -> a.end - b.end);

        StringBuilder steps = new StringBuilder();
        steps.append("Sorted by finish time:\n");
        for (Activity a : activities) {
            steps.append("  ").append(a.name)
                 .append(" [").append(a.start).append("-").append(a.end).append("]\n");
        }
        steps.append("\nSelecting non-overlapping activities:\n");

        List<Activity> selected = new ArrayList<>();
        int lastEnd = -1;

        for (Activity act : activities) {
            if (act.start >= lastEnd) {
                selected.add(act);
                lastEnd = act.end;
                steps.append("  ✓ Selected: ").append(act.name)
                     .append(" [").append(act.start).append("-").append(act.end).append("]\n");
            } else {
                steps.append("  ✗ Skipped: ").append(act.name)
                     .append(" (overlaps with previous)\n");
            }
        }

        steps.append("\nTotal Selected: ").append(selected.size()).append(" activities");
        return new ActivityResult(selected, steps.toString());
    }

    // ─────────────────────────────────────────────
    // 3. HUFFMAN CODING
    //    Greedy: Build optimal prefix tree by always
    //    merging two lowest-frequency nodes.
    //    Time Complexity: O(n log n)
    // ─────────────────────────────────────────────
    public static class HuffmanNode implements Comparable<HuffmanNode> {
        public String symbol;
        public int freq;
        public HuffmanNode left, right;

        public HuffmanNode(String symbol, int freq) {
            this.symbol = symbol;
            this.freq = freq;
        }

        @Override
        public int compareTo(HuffmanNode other) {
            return this.freq - other.freq;
        }
    }

    public static class HuffmanResult {
        public Map<String, String> codes;
        public String steps;
        public int originalBits;
        public int compressedBits;

        public HuffmanResult(Map<String, String> codes, String steps, int orig, int comp) {
            this.codes = codes;
            this.steps = steps;
            this.originalBits = orig;
            this.compressedBits = comp;
        }
    }

    public static HuffmanResult huffmanCoding(Map<String, Integer> freqMap) {
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        StringBuilder steps = new StringBuilder();

        steps.append("Input frequencies:\n");
        for (Map.Entry<String, Integer> e : freqMap.entrySet()) {
            pq.add(new HuffmanNode(e.getKey(), e.getValue()));
            steps.append("  ").append(e.getKey()).append(": ").append(e.getValue()).append("\n");
        }

        steps.append("\nBuilding Huffman Tree (merge lowest two):\n");
        int step = 1;
        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();
            HuffmanNode merged = new HuffmanNode(
                left.symbol + "+" + right.symbol,
                left.freq + right.freq
            );
            merged.left = left;
            merged.right = right;
            pq.add(merged);
            steps.append("  Step ").append(step++).append(": Merge [")
                 .append(left.symbol).append("(").append(left.freq).append(")] + [")
                 .append(right.symbol).append("(").append(right.freq).append(")] = ")
                 .append(merged.freq).append("\n");
        }

        Map<String, String> codes = new LinkedHashMap<>();
        generateCodes(pq.peek(), "", codes);

        steps.append("\nGenerated Codes:\n");
        int originalBits = 0;
        int compressedBits = 0;

        for (Map.Entry<String, Integer> e : freqMap.entrySet()) {
            String code = codes.get(e.getKey());
            int orig = 8 * e.getValue();
            int comp = code.length() * e.getValue();
            originalBits += orig;
            compressedBits += comp;
            steps.append("  ").append(e.getKey()).append(" → ").append(code)
                 .append("  (freq: ").append(e.getValue()).append(")\n");
        }

        steps.append("\nOriginal bits: ").append(originalBits);
        steps.append("\nCompressed bits: ").append(compressedBits);
        steps.append("\nSaved: ").append(originalBits - compressedBits).append(" bits");

        return new HuffmanResult(codes, steps.toString(), originalBits, compressedBits);
    }

    private static void generateCodes(HuffmanNode node, String code, Map<String, String> codes) {
        if (node == null) return;
        if (node.left == null && node.right == null) {
            codes.put(node.symbol, code.isEmpty() ? "0" : code);
            return;
        }
        generateCodes(node.left, code + "0", codes);
        generateCodes(node.right, code + "1", codes);
    }
}
