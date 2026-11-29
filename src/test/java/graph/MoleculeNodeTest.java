package graph;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MoleculeNodeTest {
    /**
     * Tests for the valid construction of a MoleculeNode.
     */
    @Test
    void testConstruction() {
        MoleculeNode node = new MoleculeNode("H2O");
        assertEquals("H2O", node.getName());
    }
}