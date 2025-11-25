import java.util.Scanner;

public class graph {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        int[][] adj = new int[v][v];  

        for (int i = 0; i < e; i++) {
            System.out.print("Enter edge " + (i+1) + " (start end): ");
            int start = sc.nextInt();
            int end = sc.nextInt();

            
            adj[start][end] = 1;
            adj[end][start] = 1;
        }


        System.out.println("\nAdjacency Matrix:");
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print(adj[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
