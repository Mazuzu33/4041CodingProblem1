package dijkstra;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import graph.MoleculeNode;
import graph.Node;
import graph.ReactionGraph;
import graph.ReactionNode;
import queue.PriorityQueue;

public class MultiDijkstra {
    /**
     * Runs multi-dijkstra algorithm on a reaction graph given initial reactants and a target product.
     * 
     * @param reactionGraph the reaction graph
     * @param initialReactants the initial reactants
     * @param targetProduct the target product
     * @return a string stating the time the shortest path took and the reacitons necessary, or that no path could be found
     */
    public static String runAlgorithm(ReactionGraph reactionGraph, String[] initialReactants, String targetProduct) {
        // Store the shortest times to each node, this will be essential to reconstructing the path later on
        Map<Node,Double> shortestTimes = new HashMap<>();
        // Intialize a visited list and priority queue
        ArrayList<String> visited = new ArrayList<>();
        PriorityQueue queue = new PriorityQueue();
        // Push initial reactants into priority queue with the highest priority
        Node curReactant;
        for (String reactant : initialReactants) {
            curReactant = reactionGraph.getNode(reactant);
            if (curReactant != null) {
                queue.enqueue(curReactant, 0);
            }
        }
        // Continue dequeing entries until there are no valid entries
        Map.Entry<Node,Double> curEntry;
        Node curNode;
        String curNodeName;
        double curNodeValue;
        ArrayList<Map.Entry<Node, Double>> outgoingNeighbors;
        while ((curEntry = queue.dequeue()) != null) {
            // Extract node information
            curNode = curEntry.getKey();
            curNodeName = curNode.getName();
            curNodeValue = curEntry.getValue();
            // If we have already visited the node, ignore it and continue on, otherwise add it to the visited list
            if (visited.contains(curNodeName)) {
                continue;
            }
            visited.add(curNodeName);
            //Store the shortest cost to get to the current node
            shortestTimes.put(curNode, curNodeValue);
            // If we have reached our target product, return a string describing the time the path took and the reactions needed
            if (curNodeName.equals(targetProduct)) {
                return String.format("Min Time: %.2f\nReactions Needed:\n", curNodeValue) + getReactionsNeeded(shortestTimes, curNode);
            }
            // Enqueue the appropriate outgoing neighbors from the current node
            outgoingNeighbors = curEntry.getKey().getOutgoingNeighbors();
            for (Map.Entry<Node, Double> outgoingNeighbor : outgoingNeighbors) {
                Node outgoingNeighborNode = outgoingNeighbor.getKey();
                double outgoingNeighborCost = outgoingNeighbor.getValue();
                // If the outgoing neighbor is a reaction node, only enqueue it if all of its incoming neighbors have been visited
                boolean reactantsReady = true;
                if (outgoingNeighborNode instanceof ReactionNode) {
                    for (Map.Entry<Node, Double> incomingNeighbor: outgoingNeighborNode.getIncomingNeighbors()) {
                        if (!(visited.contains(incomingNeighbor.getKey().getName()))) {
                            reactantsReady = false;
                        }
                    }
                    if (reactantsReady) {
                        queue.enqueue(outgoingNeighborNode, curNodeValue + outgoingNeighborCost);
                    }
                }
                // If the outgoing neighbor is a molecule node, enqueue it
                else {
                    queue.enqueue(outgoingNeighborNode, curNodeValue + outgoingNeighborCost);
                }
            }
        }
        // If we reach this spot, then there are no more possible valid nodes to dequeue.
        return "No possible path\n";
    }

    /**
     * Returns a string stating the reactions needed seperated by a newline.
     * 
     * @param shortestTimes a map storing nodes and their associated shortest time to reach
     * @param targetProduct the node that was the target product
     * @return a string detailing the reactions needed
     */
    public static String getReactionsNeeded(Map<Node,Double> shortestTimes, Node targetProduct) {
        ArrayList<String> recordedReactions = new ArrayList<>();
        return reconstructPath(shortestTimes, targetProduct, recordedReactions);
    }

    /**
     * Helper method for getReactionsNeeded.
     * 
     * Recorded reactions is necessary because a reaction may be necessary for multiple essential products,
     * however, we only wish to record each necessary reaction once.
     * 
     * @param shortestTimes a map storing nodes and their associated shortest time to reach
     * @param lastNode the node we are operating on
     * @param recordedReactions a list storing reactions that have been recorded
     * @return a string detailing the reactions needed
     */
    public static String reconstructPath(Map<Node,Double> shortestTimes, Node lastNode, ArrayList<String> recordedReactions) {
        // If the last node is null or is a molecule node with shortest time 0.0, we have reached the start of the path.
        if (lastNode == null || ((lastNode instanceof MoleculeNode) && shortestTimes.get(lastNode) == 0)) {
            return "";
        }
        // Record the last node if it was a reaction node as long as it is not already recorded
        if (lastNode instanceof ReactionNode) {
            if (!recordedReactions.contains(lastNode.getName())) {
                recordedReactions.add(lastNode.getName());
            }
        }
        // Build a list of incoming nodes
        ArrayList<Node> fromNodes = new ArrayList<>();
        for (Map.Entry<Node, Double> neighbor : lastNode.getIncomingNeighbors()) {
                fromNodes.add(neighbor.getKey());
        }
        // Recursively call this function on each of last node's incoming neighbors if it is a reaction node.
        if (lastNode instanceof ReactionNode) {
            for (Node curNode : fromNodes) {
                reconstructPath(shortestTimes, curNode, recordedReactions);
            }
        }
        // Recursively call this function on the last node's incoming neighbor with the shortest time if it is a molecule node.
        else {
            double minTime = Double.POSITIVE_INFINITY;
            Node minNode = null;
            double curTime;
            for (Node curNode : fromNodes) {
                if (shortestTimes.containsKey(curNode)) {
                    curTime = shortestTimes.get(curNode);
                    if (curTime < minTime) {
                        minTime = curTime;
                        minNode = curNode;
                    }
                }
            }
            reconstructPath(shortestTimes, minNode, recordedReactions);
        }
        // Return the string containing every reaction
        String path = "";
        for (String reaction : recordedReactions) {
            path += reaction + "\n";
        }
        return path;
    }
}
