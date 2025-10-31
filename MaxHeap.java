// MaxHeap class to manage the max heap of candidates based on their vote counts
import java.util.*;
public class MaxHeap {
    public static List<Candidate> candidates = new ArrayList<>();

    private MaxHeap() {
    }

    // Insert a new candidate into the max heap
    public static void insert(Candidate candidate) {
        candidates.add(candidate);
        heapifyUp(candidates.size() - 1);
    }

    // Heapify up to maintain the max heap property after insertion
    private static void heapifyUp(int index) {
        int parentIndex = (index - 1) / 2;
        while (index > 0 && candidates.get(index).votes > candidates.get(parentIndex).votes) {
            swap(index, parentIndex);
            index = parentIndex;
            parentIndex = (index - 1) / 2;
        }
    }

    // Swap two candidates in the max heap
    private static void swap(int i, int j) {
        Candidate temp = candidates.get(i);
        candidates.set(i, candidates.get(j));
        candidates.set(j, temp);
    }

    // Get the candidate with the maximum votes (the root of the max heap)
    public static Candidate getMax() {
        if (candidates.isEmpty()) {
            return null;
        }
        return candidates.get(0);
    }

    // Remove and return the candidate with the maximum votes (the root of the max heap)
    public static Candidate extractMax() {
        if (candidates.isEmpty()) {
            return null;
        }
        Candidate maxCandidate = candidates.get(0);
        candidates.set(0, candidates.get(candidates.size() - 1));
        candidates.remove(candidates.size() - 1);
        heapifyDown(0);
        return maxCandidate;
    }

    // Heapify down to maintain the max heap property after extraction
    private static void heapifyDown(int index) {
        int leftChildIndex = 2 * index + 1;
        int rightChildIndex = 2 * index + 2;
        int largestIndex = index;

        if (leftChildIndex < candidates.size() && candidates.get(leftChildIndex).votes > candidates.get(largestIndex).votes) {
            largestIndex = leftChildIndex;
        }
        if (rightChildIndex < candidates.size() && candidates.get(rightChildIndex).votes > candidates.get(largestIndex).votes) {
            largestIndex = rightChildIndex;
        }
        if (largestIndex != index) {
            swap(index, largestIndex);
            heapifyDown(largestIndex);
        }
    }

    // Check if the max heap is empty
    public static boolean isEmpty() {
        return candidates.isEmpty();
    }

    // Get the size of the max heap
    public static int size() {
        return candidates.size();
    }

    // Display the candidates in the max heap
    public static void display() {
        System.out.println("Candidate Information (Name, Campaign Symbol, Votes):");
        for (Candidate candidate : candidates) {
            System.out.println(candidate.name + ", " + candidate.campaignSymbol + ", " + candidate.votes);
        }
    }

    // Increment votes for a candidate based on campaign symbol
    public static void raiseVotes(String campaignSymbol) {
        for (Candidate candidate : candidates) {
            if (candidate.campaignSymbol.equals(campaignSymbol)) {
                candidate.votes++;
                break; // Assuming each symbol corresponds to a unique candidate
            }
        }
    }
}