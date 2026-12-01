package dijkstra;

import java.util.ArrayList;
import java.util.Map;

import graph.Node;
import graph.ReactionGraph;
import queue.PriorityQueue;

public class MultiDijkstra {
    public static double runAlgorithm(ReactionGraph reactionGraph, ArrayList<String> initialReactants, String targetProduct) {
        ArrayList<String> visited = new ArrayList<>();
        PriorityQueue queue = new PriorityQueue();
        // Push initial reactants into priority queue with the highest priority
        Node curReactant;
        for (String reactant : initialReactants) {
            curReactant = reactionGraph.getNode(reactant);
            queue.enqueue(curReactant, 0, visited);
        }
        // Continue dequeing entries until there are no valid entries
        Map.Entry<Node,Double> curEntry;
        String curNodeName;
        double curNodeValue;
        ArrayList<Map.Entry<Node, Double>> outgoingNeighbors;
        while ((curEntry = queue.dequeue()) != null) {
            curNodeName = curEntry.getKey().getName();
            curNodeValue = curEntry.getValue();
            // If we have reached our target product, return the value of the node
            if (curNodeName.equals(targetProduct)) {
                return curNodeValue;
            }
            // If we have already visited the node, ignore it and continue on
            if (visited.contains(curNodeName)) {
                continue;
            }
            // Add the node to the visited list and enqueue its outgoing neighbors
            visited.add(curNodeName);
            outgoingNeighbors = curEntry.getKey().getOutgoingNeighbors();
            for (Map.Entry<Node, Double> neighbor : outgoingNeighbors) {
                Node neighborNode = neighbor.getKey();
                double neighborCost = neighbor.getValue();
                queue.enqueue(neighborNode, curNodeValue + neighborCost, visited);
            }
        }
        // If we reach this spot, then there are no more possible valid node to dequeue.
        return -1;
    }
}
