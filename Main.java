import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========================================================");
        System.out.println("   Dijkstra's Shortest Path Finder (Java Mini Project)  ");
        System.out.println("========================================================");

        try {
            // 1. Read the number of vertices.
            System.out.print("Enter the number of vertices: ");
            int V = scanner.nextInt();
            if (V <= 0) {
                System.out.println("Error: The number of vertices must be greater than 0.");
                return;
            }

            // 2. Read the adjacency matrix of the graph.
            int[][] adjacencyMatrix = new int[V][V];
            System.out.println("Enter the adjacency matrix (size " + V + "x" + V + "):");
            System.out.println("(Enter positive weight for edge, and 0 if there is no edge)");
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    System.out.printf("Weight from Vertex %d to %d: ", i, j);
                    int weight = scanner.nextInt();
                    if (weight < 0) {
                        System.out.println("Error: Edge weights must be non-negative.");
                        return;
                    }
                    adjacencyMatrix[i][j] = weight;
                }
            }

            // 3. Read the source vertex.
            System.out.print("Enter the source vertex (0 to " + (V - 1) + "): ");
            int source = scanner.nextInt();
            if (source < 0 || source >= V) {
                System.out.println("Error: Invalid source vertex. Must be between 0 and " + (V - 1));
                return;
            }

            // Run Dijkstra's Algorithm
            Dijkstra.findShortestPath(adjacencyMatrix, source);

        } catch (Exception e) {
            System.out.println("Error: Invalid input. Please enter integers only.");
        } finally {
            scanner.close();
        }
    }
}
