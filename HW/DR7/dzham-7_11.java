import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

class Dzham7_11 {
    public static void main(String[] args) {
        Graph graph = new Graph(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        System.out.println("Після додавання:");
        graph.print();

        graph.removeEdge(0, 2);
        System.out.println("Після видалення ребра 0–2:");
        graph.print();
    }
}

class Graph {
    private final List<Set<Integer>> adjacency = new ArrayList<>();

    Graph(int vertexCount) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("Кількість вершин має бути невід’ємною.");
        }

        for (int i = 0; i < vertexCount; i++) {
            adjacency.add(new LinkedHashSet<>());
        }
    }

    boolean addEdge(int from, int to) {
        Set<Integer> first = adjacency.get(from);
        Set<Integer> second = adjacency.get(to);
        if (from == to || !first.add(to)) {
            return false;
        }

        second.add(from);
        return true;
    }

    boolean removeEdge(int from, int to) {
        Set<Integer> first = adjacency.get(from);
        Set<Integer> second = adjacency.get(to);
        if (!first.remove(to)) {
            return false;
        }

        second.remove(from);
        return true;
    }

    boolean hasEdge(int from, int to) {
        return adjacency.get(from).contains(to);
    }

    void print() {
        for (int i = 0; i < adjacency.size(); i++) {
            System.out.println(i + ": " + adjacency.get(i));
        }
    }
}
