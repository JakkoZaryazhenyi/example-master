import java.util.Stack;

public class DepthFirstSearch<V> extends Search<V> {

    public DepthFirstSearch(UnweightedGraph<V> graph, V source) {
        super(source);

        dfs(graph, source);
    }

    private void dfs(UnweightedGraph<V> graph, V source) {
        Stack<V> stack = new Stack<>();

        stack.push(source);
        marked.add(source);

        while (!stack.isEmpty()) {
            V current = stack.pop();

            for (V neighbor : graph.adjacencyList(current)) {
                if (!marked.contains(neighbor)) {
                    marked.add(neighbor);
                    edgeTo.put(neighbor, current);
                    stack.push(neighbor);
                }
            }
        }
    }
}