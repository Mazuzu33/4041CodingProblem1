package queue;

import org.junit.jupiter.api.Test;

import graph.*;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;
import java.util.ArrayList;

public class PriorityQueueTest {
    /**
     * Tests construction of a priority queue.
     */
    @Test
    void testConstructor() {
        PriorityQueue queue = new PriorityQueue();
        assertEquals(0, queue.getNodeEntries().size());
    }
    /**
     * Tests enqueue operation.
     */
    @Test
    void testEnqueue() {
        PriorityQueue queue = new PriorityQueue();
        MoleculeNode node = new MoleculeNode("H2O");
        queue.enqueue(node, 5.0);
        assertEquals(1, queue.getNodeEntries().size());
        assertEquals("H2O", queue.getNodeEntries().get(0).getKey().getName());
        assertEquals(5.0, queue.getNodeEntries().get(0).getValue());
    }
    /**
     * Tests dequeue operation on a empty queue.
     */
    @Test
    void testDequeueEmpty() {
        ArrayList<String> visited_list = new ArrayList<>();
        PriorityQueue queue = new PriorityQueue();
        Map.Entry<Node,Double> nodeEntry = queue.dequeue(visited_list);
        assertEquals(null, nodeEntry);
    }
    /**
     * Tests dequeue operation.
     */
    @Test
    void testDequeue() {
        ArrayList<String> visited_list = new ArrayList<>();
        PriorityQueue queue = new PriorityQueue();
        MoleculeNode node = new MoleculeNode("H2O");
        queue.enqueue(node, 5.0);
        Map.Entry<Node,Double> nodeEntry = queue.dequeue(visited_list);
        assertEquals(0, queue.getNodeEntries().size());
        assertEquals("H2O", nodeEntry.getKey().getName());
        assertEquals(5.0, nodeEntry.getValue());
    }
    /**
     * Tests dequeue operation with two molecule nodes.
     */
    @Test
    void testDequeueTwoMoleculeNodes() {
        ArrayList<String> visited_list = new ArrayList<>();
        PriorityQueue queue = new PriorityQueue();
        MoleculeNode node1 = new MoleculeNode("H2O");
        MoleculeNode node2 = new MoleculeNode("SO2");
        queue.enqueue(node1, 5.0);
        queue.enqueue(node2, 4.0);
        Map.Entry<Node,Double> nodeEntry = queue.dequeue(visited_list);
        assertEquals(1, queue.getNodeEntries().size());
        assertEquals("SO2", nodeEntry.getKey().getName());
        assertEquals(4.0, nodeEntry.getValue());
    }
    /**
     * Tests dequeue operation with a reaction node whose incoming neighbors have not been visited yet.
     */
    @Test
    void testDequeueReactionNodeUnvisitedNeighbors() {
        ArrayList<String> visited_list = new ArrayList<>();
        PriorityQueue queue = new PriorityQueue();
        MoleculeNode node1 = new MoleculeNode("H2O");
        ReactionNode node2 = new ReactionNode("Hydrolysis");
        node2.addIncomingNeighbor(node1, 10);
        queue.enqueue(node2, 4.0);
        assertEquals(1, queue.getNodeEntries().size());
        Map.Entry<Node,Double> nodeEntry = queue.dequeue(visited_list);
        assertEquals(null, nodeEntry);
    }
    /**
     * Tests dequeue operation with a molecule node and a reaction node whose incoming neighbors have not been visited yet.
     */
    @Test
    void testDequeueMoleculeNodeReactionNodeUnvisitedNeighbors() {
        ArrayList<String> visited_list = new ArrayList<>();
        PriorityQueue queue = new PriorityQueue();
        MoleculeNode node1 = new MoleculeNode("H2O");
        ReactionNode node2 = new ReactionNode("Hydrolysis");
        node2.addIncomingNeighbor(node1, 10);
        queue.enqueue(node1, 6.0);
        queue.enqueue(node2, 4.0);
        Map.Entry<Node,Double> nodeEntry = queue.dequeue(visited_list);
        assertEquals(1, queue.getNodeEntries().size());
        assertEquals("H2O", nodeEntry.getKey().getName());
        assertEquals(6.0, nodeEntry.getValue());
    }
    /**
     * Tests dequeue operation with a molecule node and a reaction node whose incoming neighbors have been visited
     */
    @Test
    void testDequeueMoleculeNodeReactionNodeVisitedNeighbors() {
        ArrayList<String> visited_list = new ArrayList<>();
        visited_list.add("H2O");
        PriorityQueue queue = new PriorityQueue();
        MoleculeNode node1 = new MoleculeNode("H2O");
        ReactionNode node2 = new ReactionNode("Hydrolysis");
        node2.addIncomingNeighbor(node1, 10);
        queue.enqueue(node1, 6.0);
        queue.enqueue(node2, 4.0);
        Map.Entry<Node,Double> nodeEntry = queue.dequeue(visited_list);
        assertEquals(1, queue.getNodeEntries().size());
        assertEquals("Hydrolysis", nodeEntry.getKey().getName());
        assertEquals(4.0, nodeEntry.getValue());
    }
}
