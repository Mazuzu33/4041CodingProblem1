package graph;

public class MoleculeNode extends Node {

    /**
     * Initializes a MoleculeNode's fields.
     * 
     * @param name The name of the node
     */
    public MoleculeNode(String name) {
        super(name);
    }

    /**
     * Add's a outgoing reaction node to the current node.
     * 
     * @param node the outgoing reaction node
     * @param weight the time it takes to get to the next node
     */
    @Override 
    public void addOutgoingNeighbor(Node reactionNode, float weight) {
        super.addOutgoingNeighbor(reactionNode, weight);
    }

    @Override 
    public String toString() {
        return "Type: Molecule\n" + super.toString();
    }
}
   
   
