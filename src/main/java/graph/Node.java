package graph;

import java.util.ArrayList;
import java.util.Map;

public abstract class Node {
    private String name;
    private ArrayList<Map.Entry<Node, Float>> outgoingNeighbors;

    /**
     * Initializes a Node's fields.
     * 
     * @param name The name of the node
     */
    public Node(String name) {
        this.name = name;
        this.outgoingNeighbors = new ArrayList<>();
    }
    
    /**
     * Add's a outgoing neighbor to the current node.
     * 
     * @param node the outgoing neighbor
     * @param weight the time it takes to get to the next node
     */
    public void addOutgoingNeighbor(Node node, float weight) {
        outgoingNeighbors.add(Map.entry(node, weight));
    }

    public String getName() {
        return this.name;
    }

    public ArrayList<Map.Entry<Node, Float>> getOutgoingNeighbors() {
        return this.outgoingNeighbors;
    }

    public String toString() {
        String desc = "Name: " + name + "\nOutgoing Neighbors:\n";
        for (Map.Entry<Node, Float> tuple : outgoingNeighbors) {
            desc += tuple.getKey() + ": " + tuple.getValue() + "\n";
        }
        return desc;
    }
}