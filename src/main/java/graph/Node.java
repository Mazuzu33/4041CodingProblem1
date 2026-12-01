package graph;

import java.util.ArrayList;
import java.util.Map;

public abstract class Node {
    private String name;
    private ArrayList<Map.Entry<Node, Double>> incomingNeighbors;
    private ArrayList<Map.Entry<Node, Double>> outgoingNeighbors;

    /**
     * Initializes a Node's fields.
     * 
     * @param name The name of the node
     */
    public Node(String name) {
        this.name = name;
        this.incomingNeighbors = new ArrayList<>();
        this.outgoingNeighbors = new ArrayList<>();
    }

    /**
     * Add's a incoming neighbor to the current node or does nothing if it already exists.
     * 
     * @param node the incoming molecule node
     * @param weight the time it takes to get from the incoming node to the current node
     */
    public void addIncomingNeighbor(Node node, double weight) {
        for (Map.Entry<Node,Double> tuple : incomingNeighbors) {
            if (tuple.getKey().getName().equals(node.getName())){
                return;
            }
        }
        incomingNeighbors.add(Map.entry(node, weight));
    }
    
    /**
     * Add's a outgoing neighbor to the current node or does nothing if it already exists.
     * 
     * @param node the outgoing neighbor
     * @param weight the time it takes to get to the next node
     */
    public void addOutgoingNeighbor(Node node, double weight) {
        for (Map.Entry<Node,Double> tuple : outgoingNeighbors) {
            if (tuple.getKey().getName().equals(node.getName())){
                return;
            }
        }
        outgoingNeighbors.add(Map.entry(node, weight));
    }


    public String getName() {
        return this.name;
    }

    public ArrayList<Map.Entry<Node, Double>> getIncomingNeighbors() {
        return incomingNeighbors;
    }

    public ArrayList<Map.Entry<Node, Double>> getOutgoingNeighbors() {
        return this.outgoingNeighbors;
    }

    @Override
    public String toString() {
        String desc = "Name: " + name + "\nIncoming Neighbors:\n";
        for (Map.Entry<Node, Double> tuple : incomingNeighbors) {
            desc += tuple.getKey().getName() + ": " + tuple.getValue() + "\n";
        }
        desc += "Outgoing Neighbors:\n";
        for (Map.Entry<Node, Double> tuple : outgoingNeighbors) {
            desc += tuple.getKey().getName() + ": " + tuple.getValue() + "\n";
        }
        return desc;
    }
}