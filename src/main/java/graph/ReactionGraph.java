package graph;

import java.util.ArrayList;

public class ReactionGraph {
    // Store nodes in a array list
    private ArrayList<Node> nodes;

    /**
     * Initializes a ReactionGraph's fields.
     */
    public ReactionGraph() {
        nodes = new ArrayList<>();
    }

    public ArrayList<Node> getNodes() {
        return nodes;
    }

    /**
     * Gets a node from the graph.
     * 
     * @param name the name of the node
     * @return the specified node or null if it does not exist
     */
    public Node getNode(String name) {
        for (Node node: nodes) {
            if (node.getName().equals(name)){
                return node;
            }
        }
        return null;
    }

    /**
     * Adds a node to the graph or does nothing if it already exists
     * 
     * @param name the name of the node
     * @param type the type of the node
     */
    private void addNode(String name, String type) {
        for (Node node: nodes) {
            if (node.getName().equals(name)){
                return;
            }
        }
        if (type.equals("reaction")) {
            nodes.add(new ReactionNode(name));
        }
        else if (type.equals("molecule")) {
            nodes.add(new MoleculeNode(name));
        }
    }

    /**
     * Adds a reaction to the graph.
     * 
     * @param reactants the names of the reactants
     * @param reactionName the name of the reaction
     * @param products the name of the products
     * @param reactionCost the time the reaction takes
     */
    public void addReaction(String[] reactants, String reactionName, String[] products, double reactionSpeed) {
        // Add only reactant nodes which are not already in the graph
        for (String reactant : reactants) {
            addNode(reactant, "molecule");
        }
        // Adds the reaction node if it is not already in the graph
        addNode(reactionName, "reaction");
        // Add only product nodes which are not already in the graph
        for (String product: products) {
            addNode(product, "molecule");
        }
        // Adds relationships for all nodes
        ReactionNode reactionNode = (ReactionNode) getNode(reactionName);
        for (String reactant: reactants) {
            Node curNode = getNode(reactant);
                curNode.addOutgoingNeighbor(reactionNode, reactionSpeed);
                reactionNode.addIncomingNeighbor(curNode, reactionSpeed);
        }
        for (String product: products) {
            Node curNode = getNode(product);
            reactionNode.addOutgoingNeighbor(curNode, 0);
            curNode.addIncomingNeighbor(reactionNode, 0);
        }
    }

    @Override
    public String toString() {
        String result = "";
        for (int i = 0; i < nodes.size(); i++) {
            result += String.format("------\nNode %d\n", i) + nodes.get(i);
        }
        return result;
    }
}