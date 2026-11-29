package queue;

import java.util.ArrayList;
import java.util.Map;
import graph.*;

public class PriorityQueue {
    private ArrayList<Map.Entry<Node, Double>> nodeEntries;

    /**
     * Intializes a priority queue.
     */
    public PriorityQueue() {
        nodeEntries = new ArrayList<>();
    }

    /**
     * Adds a node and its value to the priority queue.
     * 
     * @param node the specified node
     * @param value the value of the node, or the time it took to get to the node
     */
    public void enqueue(Node node, double value) {
        nodeEntries.add(Map.entry(node, value));
    }

    /**
     * Dequeues the highest prioity entry which has the smallest value associated with a node.
     * 
     * If the node is a reaction node, all reactants must already be in the visited list as a sub-requirement
     * 
     * @param visited list containing the names of visited nodes
     * @return the highest prioirty entry or null if there are no valid entries
     */
    public Map.Entry<Node,Double> dequeue(ArrayList<String> visited) {
        boolean missingReactant;
        ArrayList<Map.Entry<Node, Double>> incomingNeighbors;
        Map.Entry<Node, Double> minEntry = null;
        // Find the highest priority node and record it
        for (Map.Entry<Node, Double> curEntry : nodeEntries) {
            missingReactant = false;
            // If curNode is a reaction node, check that all its incoming neighbors are in the visited list
            if (curEntry.getKey() instanceof ReactionNode) {
                incomingNeighbors = curEntry.getKey().getIncomingNeighbors();
                for (Map.Entry<Node, Double> neighbor : incomingNeighbors) {
                    // If a reactant hasn't been visited, move on to the next node
                    if (visited.contains(neighbor.getKey().getName()) == false) {
                        missingReactant = true;
                        break;
                    }
                }
            }
            // Move on to the next node if we are missing a reactant
            if (missingReactant) {
                continue;
            }
            // Update minEntry if it is not the minimum valid entry anymore of if it is null
            if (minEntry == null || curEntry.getValue() < minEntry.getValue()) {
                minEntry = curEntry;
            }
        }
        // Remove the specified entry
        if (minEntry != null) {
            nodeEntries.remove(minEntry);
        }
        return minEntry;
    }

    public ArrayList<Map.Entry<Node, Double>> getNodeEntries() {
        return nodeEntries;
    }
}