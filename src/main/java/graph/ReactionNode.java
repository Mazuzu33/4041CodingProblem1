package graph;

import java.util.ArrayList;
import java.util.Map;

public class ReactionNode extends Node {
    // Tracks the nodes needed to reach a reaction node
    private ArrayList<Map.Entry<Node, Float>> incomingNeighbors;
    /**
     * Initializes a ReactionNode's fields.
     * 
     * @param name The name of the node
     */
    public ReactionNode(String name) {
        super(name);
        incomingNeighbors = new ArrayList<>();
    }

    /**
     * Add's a outgoing molecule node to the current node.
     * 
     * @param node the outgoing molecule node
     * @param weight the time it takes to get to the next node
     */
    @Override
    public void addOutgoingNeighbor(Node moleculeNode, float weight) {
        super.addOutgoingNeighbor(moleculeNode, weight);
    }

    /**
     * Add's a incoming molecule node to the current node.
     * 
     * @param node the incoming molecule node
     * @param weight the time it takes to get from the incoming node to the current node
     */
    public void addIncomingNeighbor(Node moleculeNode, float weight) {
        incomingNeighbors.add(Map.entry(moleculeNode, weight));
    }

    public ArrayList<Map.Entry<Node, Float>> getIncomingNeighbors() {
        return incomingNeighbors;
    }

    public String toString() {
        String desc = "Incoming Neighbors:\n";
        for (Map.Entry<Node, Float> tuple : incomingNeighbors) {
            desc += tuple.getKey() + ": " + tuple.getValue() + "\n";
        }
        return "Type: Reaction\n" + super.toString() + desc;
    }
}