package queue;

import java.util.ArrayList;
import java.util.Map;

import graph.Node;
import graph.ReactionNode;

public class PriorityQueue {
    private ArrayList<Map.Entry<Node, Double>> nodeEntries;

    /**
     * Intializes a priority queue.
     */
    public PriorityQueue() {
        nodeEntries = new ArrayList<>();
    }

    /**
     * Adds a node and its value to the priority queue in sorted order.
     * 
     * Reaction nodes are only added if their neighbors have all been visited already
     * 
     * @param node the specified node
     * @param value the value of the node, or the time it took to get to the node
     * @param visited the list containing the visited nodes
     */
    public void enqueue(Node node, double value, ArrayList<String> visited) {
        // If the node is a reaction node, check that all of its neighbors have been visited
        if (node instanceof ReactionNode) {
            for (Map.Entry<Node, Double> neighbor: node.getIncomingNeighbors()) {
                    // If a reactant's node has
                    if (!(visited.contains(neighbor.getKey().getName()))) {
                        return;
                    }
                }
        }
        // Add the node while keeping sorted order
        Map.Entry<Node, Double> curNodeEntry;
        double curNodeValue;
        for (int i = 0; i < nodeEntries.size(); i++) {
            curNodeEntry = nodeEntries.get(i);
            curNodeValue = curNodeEntry.getValue();
            if (curNodeValue > value) {
                nodeEntries.add(i, Map.entry(node, value));
                return;
            }
        }
        nodeEntries.add(Map.entry(node, value));
    }

    /**
     * Dequeues the highest prioity entry which has the smallest value associated with a node.
     * 
     * @return the highest prioirty entry or null if there are no valid entries
     */
    public Map.Entry<Node,Double> dequeue() {
        if (nodeEntries.isEmpty()) {
            return null;
        }
        // Get the highest priority entry, remove it, and return it
        Map.Entry<Node, Double> minEntry = nodeEntries.get(0);
        nodeEntries.remove(minEntry);
        return minEntry;
    }

    public ArrayList<Map.Entry<Node, Double>> getNodeEntries() {
        return nodeEntries;
    }
}