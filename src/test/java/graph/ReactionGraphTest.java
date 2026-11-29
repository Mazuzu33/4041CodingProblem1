package graph;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Map;

public class ReactionGraphTest {
    /**
     * Tests for the valid construction of a reaction graph.
     */
    @Test 
    void testConstruction() {
        ReactionGraph graph = new ReactionGraph();
        ArrayList<Node> nodes = graph.getNodes();
        assertEquals(0, nodes.size());
    }

    /**
     * Tests adding a reaction.
     */
    @Test 
    void testAddReaction() {
        //Tests that the reaction graph contains the appropriate nodes
        ReactionGraph graph = new ReactionGraph();
        graph.addReaction(new String[]{"H2O"}, "Hydrolysis", new String[]{"OH","H"}, 10.0);
        ArrayList<Node> nodes = graph.getNodes();
        assertEquals(4, nodes.size());
        //Tests that the reaction graph's node contain the proper relationships
        Node curNode;
        ArrayList<Map.Entry<Node, Double>> outgoingNeighbors;
        ArrayList<Map.Entry<Node, Double>> incomingNeighbors;
        //H2O Node
        curNode = graph.getNode("H2O");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("H2O", curNode.getName());
        assertEquals(1, outgoingNeighbors.size());
        assertEquals("Hydrolysis", outgoingNeighbors.get(0).getKey().getName());
        assertEquals(10.0, outgoingNeighbors.get(0).getValue());
        assertEquals(0, incomingNeighbors.size());
        //Hydrolysis Node
        curNode = graph.getNode("Hydrolysis");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("Hydrolysis", curNode.getName());
        assertEquals(2, outgoingNeighbors.size());
        assertEquals("OH", outgoingNeighbors.get(0).getKey().getName());
        assertEquals(0.0, outgoingNeighbors.get(0).getValue());
        assertEquals("H", outgoingNeighbors.get(1).getKey().getName());
        assertEquals(0.0, outgoingNeighbors.get(1).getValue());
        assertEquals(1, incomingNeighbors.size());
        assertEquals("H2O", incomingNeighbors.get(0).getKey().getName());
        assertEquals(10.0, incomingNeighbors.get(0).getValue());
        //OH Node
        curNode = graph.getNode("OH");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("OH", curNode.getName());
        assertEquals(0, outgoingNeighbors.size());
        assertEquals(1, incomingNeighbors.size());
        assertEquals("Hydrolysis", incomingNeighbors.get(0).getKey().getName());
        assertEquals(0.0, incomingNeighbors.get(0).getValue());
        //H Node
        curNode = graph.getNode("H");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("H", curNode.getName());
        assertEquals(0, outgoingNeighbors.size());
        assertEquals(1, incomingNeighbors.size());
        assertEquals("Hydrolysis", incomingNeighbors.get(0).getKey().getName());
        assertEquals(0.0, incomingNeighbors.get(0).getValue());
    }

    /**
     * Tests adding a duplicate reaction.
     */
    @Test 
    void testAddReactionDuplicate() {
        //Tests that the reaction graph contains the appropriate nodes
        ReactionGraph graph = new ReactionGraph();
        graph.addReaction(new String[]{"H2O"}, "Hydrolysis", new String[]{"OH","H"}, 10.0);
        graph.addReaction(new String[]{"H2O"}, "Hydrolysis", new String[]{"OH","H"}, 10.0);
        ArrayList<Node> nodes = graph.getNodes();
        assertEquals(4, nodes.size());
        //Tests that the reaction graph's node contain the proper relationships
        Node curNode;
        ArrayList<Map.Entry<Node, Double>> outgoingNeighbors;
        ArrayList<Map.Entry<Node, Double>> incomingNeighbors;
        //H2O Node
        curNode = graph.getNode("H2O");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("H2O", curNode.getName());
        assertEquals(1, outgoingNeighbors.size());
        assertEquals("Hydrolysis", outgoingNeighbors.get(0).getKey().getName());
        assertEquals(10.0, outgoingNeighbors.get(0).getValue());
        assertEquals(0, incomingNeighbors.size());
        //Hydrolysis Node
        curNode = graph.getNode("Hydrolysis");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("Hydrolysis", curNode.getName());
        assertEquals(2, outgoingNeighbors.size());
        assertEquals("OH", outgoingNeighbors.get(0).getKey().getName());
        assertEquals(0.0, outgoingNeighbors.get(0).getValue());
        assertEquals("H", outgoingNeighbors.get(1).getKey().getName());
        assertEquals(0.0, outgoingNeighbors.get(1).getValue());
        assertEquals(1, incomingNeighbors.size());
        assertEquals("H2O", incomingNeighbors.get(0).getKey().getName());
        assertEquals(10.0, incomingNeighbors.get(0).getValue());
        //OH Node
        curNode = graph.getNode("OH");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("OH", curNode.getName());
        assertEquals(0, outgoingNeighbors.size());
        assertEquals(1, incomingNeighbors.size());
        assertEquals("Hydrolysis", incomingNeighbors.get(0).getKey().getName());
        assertEquals(0.0, incomingNeighbors.get(0).getValue());
        //H Node
        curNode = graph.getNode("H");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("H", curNode.getName());
        assertEquals(0, outgoingNeighbors.size());
        assertEquals(1, incomingNeighbors.size());
        assertEquals("Hydrolysis", incomingNeighbors.get(0).getKey().getName());
        assertEquals(0.0, incomingNeighbors.get(0).getValue());
    }

    /**
     * Tests adding two reactions.
     */
    @Test 
    void testAddTwoReactions() {
        //Tests that the reaction graph contains the appropriate nodes
        ReactionGraph graph = new ReactionGraph();
        graph.addReaction(new String[]{"H2O"}, "Hydrolysis", new String[]{"OH","H"}, 10.0);
        graph.addReaction(new String[]{"OH", "H"}, "Dehydration Synthesis", new String[]{"H2O"}, 5.0);
        ArrayList<Node> nodes = graph.getNodes();
        assertEquals(5, nodes.size());
        //Tests that the reaction graph's node contain the proper relationships
        Node curNode;
        ArrayList<Map.Entry<Node, Double>> outgoingNeighbors;
        ArrayList<Map.Entry<Node, Double>> incomingNeighbors;
        //H2O Node
        curNode = graph.getNode("H2O");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("H2O", curNode.getName());
        assertEquals(1, outgoingNeighbors.size());
        assertEquals("Hydrolysis", outgoingNeighbors.get(0).getKey().getName());
        assertEquals(10.0, outgoingNeighbors.get(0).getValue());
        assertEquals(1, incomingNeighbors.size());
        assertEquals("Dehydration Synthesis", incomingNeighbors.get(0).getKey().getName());
        assertEquals(0.0, incomingNeighbors.get(0).getValue());
        //Hydrolysis Node
        curNode = graph.getNode("Hydrolysis");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("Hydrolysis", curNode.getName());
        assertEquals(2, outgoingNeighbors.size());
        assertEquals("OH", outgoingNeighbors.get(0).getKey().getName());
        assertEquals(0.0, outgoingNeighbors.get(0).getValue());
        assertEquals("H", outgoingNeighbors.get(1).getKey().getName());
        assertEquals(0.0, outgoingNeighbors.get(1).getValue());
        assertEquals(1, incomingNeighbors.size());
        assertEquals("H2O", incomingNeighbors.get(0).getKey().getName());
        assertEquals(10.0, incomingNeighbors.get(0).getValue());
        //OH Node
        curNode = graph.getNode("OH");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("OH", curNode.getName());
        assertEquals(1, outgoingNeighbors.size());
        assertEquals("Dehydration Synthesis", outgoingNeighbors.get(0).getKey().getName());
        assertEquals(5.0, outgoingNeighbors.get(0).getValue());
        assertEquals(1, incomingNeighbors.size());
        assertEquals("Hydrolysis", incomingNeighbors.get(0).getKey().getName());
        assertEquals(0.0, incomingNeighbors.get(0).getValue());
        //H Node
        curNode = graph.getNode("H");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("H", curNode.getName());
        assertEquals(1, outgoingNeighbors.size());
        assertEquals("Dehydration Synthesis", outgoingNeighbors.get(0).getKey().getName());
        assertEquals(5.0, outgoingNeighbors.get(0).getValue());
        assertEquals(1, incomingNeighbors.size());
        assertEquals("Hydrolysis", incomingNeighbors.get(0).getKey().getName());
        assertEquals(0.0, incomingNeighbors.get(0).getValue());
        //Dehydration Synthesis Node
        curNode = graph.getNode("Dehydration Synthesis");
        outgoingNeighbors = curNode.getOutgoingNeighbors();
        incomingNeighbors = curNode.getIncomingNeighbors();
        assertEquals("Dehydration Synthesis", curNode.getName());
        assertEquals(1, outgoingNeighbors.size());
        assertEquals("H2O", outgoingNeighbors.get(0).getKey().getName());
        assertEquals(0.0, outgoingNeighbors.get(0).getValue());
        assertEquals(2, incomingNeighbors.size());
        assertEquals("OH", incomingNeighbors.get(0).getKey().getName());
        assertEquals(5.0, incomingNeighbors.get(0).getValue());
        assertEquals("H", incomingNeighbors.get(1).getKey().getName());
        assertEquals(5.0, incomingNeighbors.get(1).getValue());
    }
}
