import java.util.*;

public class AdjacencyMatrix {

    private int[][] adjacencyMatrix;
    private int size = 0;
    private List<String> vertices = new ArrayList<>();
    public List<String[]> edges = new ArrayList<>();
    private Map<String, Integer> indexMap = new HashMap<>();

    /**
     * Default Constructor
     */
    public AdjacencyMatrix()  {

    }

    /**
     * Adds a dependency indicating assetName2 must be retrieved before assetName1.
     * Error check: make sure dependencies exist before importing
     * @param dependent
     * @param dependee
     */
    public void addDependnecies(String dependent, String dependee) {
        //Create Array of Strings with the dependencies
        String[] dependencies = new String[]{dependent, dependee};

        //Add these dependencies to the edges
        edges.add(dependencies);

        for(String[] edge : edges) {
            int i = indexMap.get(edge[0]);
            int j = indexMap.get(edge[1]);

            adjacencyMatrix[i][j] = 1;
        }

        //Check if dependencies exist before assignming matrix
        if(indexMap.containsKey(dependencies[0]) && indexMap.containsKey(dependencies[1])) {
            int i = indexMap.get(dependencies[0]);
            int j = indexMap.get(dependencies[1]);
            adjacencyMatrix[i][j] = 1;
        } else {
            //Provide error message
            System.out.println("Error: Provided dependency does not exist.");
        }

    }

    /**
     * removes dependency if it exists
     * @param dependency1
     */
    public void removeDependency(String dependency1) {
        edges.removeIf(edge -> edge[0].equals(dependency1) || edge[1].equals(dependency1));
    }

    /**
     * Checks if an asset can be retrieved based on dependencies.
     * @param v1
     * @return false if there is a dependecy, returns true if not
     */
    public boolean checkConnectivity(String v1) {
        int i = indexMap.get(v1);
        for(int j : adjacencyMatrix[i]) {
            if(j == 1) {
                return false;
            }
        }
        return true;
    }

    /**
     * Resizes the adjacency map, note this clears the adjacency map
     * @param assetNames
     */
    public void adjustMatrix(Set<String> assetNames) {
        vertices.clear();
        vertices.addAll(assetNames);
        size = vertices.size();

        adjacencyMatrix = new int[size][size];


        for (int i = 0; i < size; i++) {
            indexMap.put(vertices.get(i), i);
        }

        for(String[] edge : edges) {
            int i = indexMap.get(edge[0]);
            int j = indexMap.get(edge[1]);

            adjacencyMatrix[i][j] = 1;
        }

    }


    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("  ");

        for (String v : vertices) {
            stringBuilder.append(v).append(" ");
        }
        stringBuilder.append("\n");
        for (int i = 0; i < size; i++) {
            stringBuilder.append(vertices.get(i)).append(" ");

            for (int j = 0; j < size; j++) {
                stringBuilder.append(adjacencyMatrix[i][j]).append("  ");
            }
            stringBuilder.append("\n");
        }

        return stringBuilder.toString();
    }
}
