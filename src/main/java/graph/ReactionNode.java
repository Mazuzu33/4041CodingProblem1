package graph;

public class ReactionNode extends Node {
    /**
     * Initializes a ReactionNode's fields.
     * 
     * @param name The name of the node
     */
    public ReactionNode(String name) {
        super(name);
    }

    @Override
    public String toString() {
        return "Type: Reaction\n" + super.toString();
    }
}