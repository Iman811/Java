import java.util.Scanner;

public class PlayerAnalysis {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter number of players: ");
        int n = input.nextInt();
        
        // Parallel arrays for related data
        String[] names = new String[n];
        int[] scores = new int[n];
        
        // Storing names and scores
        for (int i = 0; i < n; i++) {
            System.out.print("Player " + (i + 1) + " Name: ");
            names[i] = input.next();
            System.out.print("Player " + (i + 1) + " Score: ");
            scores[i] = input.nextInt();
        }
        
        // Simple analysis: Finding the highest score
        int highestIdx = 0;
        double total = 0;
        
        for (int i = 0; i < n; i++) {
            total += scores[i];
            if (scores[i] > scores[highestIdx]) {
                highestIdx = i;
            }
        }
        
        System.out.println("\n--- Analysis Report ---");
        System.out.println("Average Score: " + (total / n));
        System.out.println("Highest Scorer: " + names[highestIdx] + " with " + scores[highestIdx]);
    }
}


