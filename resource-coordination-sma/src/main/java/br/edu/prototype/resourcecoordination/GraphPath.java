package br.edu.prototype.resourcecoordination;
import java.util.Collections;
import java.util.List;
public final class GraphPath {
    private final int cost; private final List<String> nodes;
    public GraphPath(int cost, List<String> nodes) { this.cost = cost; this.nodes = Collections.unmodifiableList(nodes); }
    public int getCost() { return cost; }
    public List<String> getNodes() { return nodes; }
}
