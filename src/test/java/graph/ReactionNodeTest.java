package graph;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Map;

public class ReactionNodeTest {
    /**
     * Tests for the valid construction of a reaction node.
     */
    @Test
    void testConstruction() {
        ReactionNode node = new ReactionNode("Hydrolysis");
        ArrayList<Map.Entry<Node, Double>> outgoingNeighbors = node.getOutgoingNeighbors();
        ArrayList<Map.Entry<Node, Double>> incomingNeighbors = node.getIncomingNeighbors();
        assertEquals("Hydrolysis", node.getName());
        assertEquals(0, outgoingNeighbors.size());
        assertEquals(0, incomingNeighbors.size());
    }
    /**
     * Tests adding two outgoing neighbor's to a reaction node.
     */
    @Test 
    void testAddOutGoingNeighbor() {
        ReactionNode node = new ReactionNode("Hydrolysis");
        node.addOutgoingNeighbor(new MoleculeNode("OH"), 0);
        node.addOutgoingNeighbor(new MoleculeNode("H"), 0);
        ArrayList<Map.Entry<Node, Double>> outgoingNeighbors = node.getOutgoingNeighbors();
        Map.Entry<Node, Double> firstNeighbor = outgoingNeighbors.get(0);
        Map.Entry<Node, Double> secondNeighbor = outgoingNeighbors.get(1);
        assertEquals("OH", firstNeighbor.getKey().getName());
        assertEquals(0, firstNeighbor.getValue());
        assertEquals("H", secondNeighbor.getKey().getName());
        assertEquals(0, secondNeighbor.getValue());
    }

    /**
     * Tests adding a duplicate outgoing neighbor to a reaction node.
     */
    @Test 
    void testAddOutGoingNeighborDuplicate() {
        ReactionNode node = new ReactionNode("Hydrolysis");
        node.addOutgoingNeighbor(new MoleculeNode("OH"), 0);
        node.addOutgoingNeighbor(new MoleculeNode("OH"), 0);
        ArrayList<Map.Entry<Node, Double>> outgoingNeighbors = node.getOutgoingNeighbors();
        assertEquals(1, outgoingNeighbors.size());
    }

    /**
     * Tests adding an incoming neighbor to a reaction node.
     */
    @Test 
    void testAddIncomingNeighbor() {
        ReactionNode node = new ReactionNode("Hydrolysis");
        node.addIncomingNeighbor(new MoleculeNode("H2O"), 10.0);
        ArrayList<Map.Entry<Node, Double>> incomingNeighbors = node.getIncomingNeighbors();
        Map.Entry<Node, Double> neighbor = incomingNeighbors.get(0);
        assertEquals("H2O", neighbor.getKey().getName());
        assertEquals(10.0, neighbor.getValue());
    }

     /**
     * Tests adding a duplicate incoming neighbor to a reaction node.
     */
    @Test 
    void testAddIncomingNeighborDuplicate() {
        ReactionNode node = new ReactionNode("Hydrolysis");
        node.addIncomingNeighbor(new MoleculeNode("H2O"), 10.0);
        node.addIncomingNeighbor(new MoleculeNode("H2O"), 10.0);
        ArrayList<Map.Entry<Node, Double>> incomingNeighbors = node.getIncomingNeighbors();
        assertEquals(1, incomingNeighbors.size());
    }

    /**
     * Tests printing out a reaction node's information.
     */
    @Test 
    void testToString() {
        ReactionNode node = new ReactionNode("Hydrolysis");
        node.addOutgoingNeighbor(new MoleculeNode("OH"), 0.0);
        node.addOutgoingNeighbor(new MoleculeNode("H"), 0.0);
        node.addIncomingNeighbor(new MoleculeNode("H2O"), 10.0);
        String result = String.format("Type: Reaction\nName: Hydrolysis\nIncoming Neighbors:\nH2O: 10.0\nOutgoing Neighbors:\nOH: 0.0\nH: 0.0\n");
        assertEquals(result, node.toString());
    }
}
