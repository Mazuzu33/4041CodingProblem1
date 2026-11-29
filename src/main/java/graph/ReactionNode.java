package graph;

import java.util.ArrayList;
import java.util.Map;

public class ReactionNode extends Node {
    /**
     * Initializes a ReactionNode's fields.
     * 
     * @param name The name of the node
     */
    public ReactionNode(String name) {
        super(name);
    }

    public String toString() {
        return "Type: Reaction\n" + super.toString();
    }
}