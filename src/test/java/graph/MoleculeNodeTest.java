package graph;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Map;

public class MoleculeNodeTest {
    /**
     * Tests for the valid construction of a molecule node.
     */
    @Test
    void testConstruction() {
        MoleculeNode node = new MoleculeNode("H2O");
        ArrayList<Map.Entry<Node, Double>> outgoingNeighbors = node.getOutgoingNeighbors();
        ArrayList<Map.Entry<Node, Double>> incomingNeighbors = node.getIncomingNeighbors();
        assertEquals("H2O", node.getName());
        assertEquals(0, outgoingNeighbors.size());
        assertEquals(0, incomingNeighbors.size());
    }
    /**
     * Tests adding a outgoing neighbor to a molecule node.
     */
    @Test 
    void testAddOutGoingNeighbor() {
        MoleculeNode node = new MoleculeNode("H2O");
        node.addOutgoingNeighbor(new ReactionNode("Hydrolysis"), 10);
        ArrayList<Map.Entry<Node, Double>> outgoingNeighbors = node.getOutgoingNeighbors();
        Map.Entry<Node, Double> neighbor = outgoingNeighbors.get(0);
        assertEquals("Hydrolysis", neighbor.getKey().getName());
        assertEquals(10, neighbor.getValue());
    }

    /**
     * Tests adding a duplicate outgoing neighbor to a reaction node.
     */
    @Test 
    void testAddOutGoingNeighborDuplicate() {
        MoleculeNode node = new MoleculeNode("H2O");
        node.addOutgoingNeighbor(new ReactionNode("Hydrolysis"), 10);
        node.addOutgoingNeighbor(new ReactionNode("Hydrolysis"), 10);
        ArrayList<Map.Entry<Node, Double>> outgoingNeighbors = node.getOutgoingNeighbors();
        assertEquals(1, outgoingNeighbors.size());
    }

    /**
     * Tests adding an incoming neighbor to a molecule node.
     */
    @Test 
    void testAddIncomingNeighbor() {
        MoleculeNode node = new MoleculeNode("H2O");
        node.addIncomingNeighbor(new ReactionNode("Dehydration Synthesis"), 5.0);
        ArrayList<Map.Entry<Node, Double>> incomingNeighbors = node.getIncomingNeighbors();
        Map.Entry<Node, Double> neighbor = incomingNeighbors.get(0);
        assertEquals("Dehydration Synthesis", neighbor.getKey().getName());
        assertEquals(5.0, neighbor.getValue());
    }

     /**
     * Tests adding a duplicate incoming neighbor to a molecule node.
     */
    @Test 
    void testAddIncomingNeighborDuplicate() {
        MoleculeNode node = new MoleculeNode("H2O");
        node.addIncomingNeighbor(new ReactionNode("Dehydration synthesis"), 5.0);
        node.addIncomingNeighbor(new ReactionNode("Dehydration synthesis"), 5.0);
        ArrayList<Map.Entry<Node, Double>> incomingNeighbors = node.getIncomingNeighbors();
        assertEquals(1, incomingNeighbors.size());
    }

    /**
     * Tests printing out a molecule node's information.
     */
    @Test 
    void testToString() {
        MoleculeNode node = new MoleculeNode("H2O");
        node.addOutgoingNeighbor(new ReactionNode("Hydrolysis"), 10.0);
        node.addIncomingNeighbor(new ReactionNode("Dehydration Synthesis"), 5.0);
        String result = String.format("Type: Molecule\nName: H2O\nIncoming Neighbors:\nDehydration Synthesis: 5.0\nOutgoing Neighbors:\nHydrolysis: 10.0\n");
        assertEquals(result, node.toString());
    }
}