import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

public class AdjacencyMatrix {

    private int[][] ajacencyMatrix;
    private int size = 0;
    private List<String> vertices = new ArrayList<>();
    private List<String[]> edges = new ArrayList<>();
    private Map<String, Integer> indexMap = new HashMap<>();
    private Scanner fileReader;


    public AdjacencyMatrix(String FILE_NAME) throws FileNotFoundException {
        File textParser = new File(FILE_NAME);
        fileReader = new Scanner(textParser);
    }

    public void constructMatrix() {
        String line;
        Boolean readingEdges = false;

        //loop through file and add vertices and edges to respective arrayList
        while((fileReader.hasNextLine())) {
            line = fileReader.nextLine();
            if (line.equals("EDGES")) {
                readingEdges = true;
                continue;
            }
            if (!readingEdges) {
                vertices.add(line.trim());
            } else {
                edges.add(line.trim().split("\\s+"));


            }
        }
        //set size of ajacencyMatric based on number of verticies
        size = vertices.size();
        ajacencyMatrix = new int[size][size];



        for (int i = 0; i < size; i++) {
            indexMap.put(vertices.get(i), i);
        }

        for (String[] edge : edges) {
            int i = indexMap.get(edge[0]);
            int j = indexMap.get(edge[1]);
            ajacencyMatrix[i][j] = 1;
            ajacencyMatrix[j][i] = 1; // undirected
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
                stringBuilder.append(ajacencyMatrix[i][j]).append(" ");
            }
            stringBuilder.append("\n");
        }

        return stringBuilder.toString();
    }

    public boolean checkConnectivity(String v1, String v2) {
        if (indexMap.containsKey(v1) && indexMap.containsKey(v2)) {
            int i = indexMap.get(v1);
            int j = indexMap.get(v2);
            return ajacencyMatrix[i][j] == 1;
        }
        return false;
    }

    public void close() throws IOException {
        fileReader.close();
    }

}
