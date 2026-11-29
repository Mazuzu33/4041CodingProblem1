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

    @Override 
    public String toString() {
        return "Type: Molecule\n" + super.toString();
    }
}
   
   
