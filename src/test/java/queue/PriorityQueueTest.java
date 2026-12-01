package queue;

import java.util.ArrayList;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import graph.MoleculeNode;
import graph.Node;
import graph.ReactionNode;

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
     * Tests enqueue on a molecule node.
     */
    @Test
    void testEnqueueMolecule() {
        ArrayList<String> visited = new ArrayList<>();
        PriorityQueue queue = new PriorityQueue();
        MoleculeNode node = new MoleculeNode("H2O");
        queue.enqueue(node, 5.0, visited);
        assertEquals(1, queue.getNodeEntries().size());
        assertEquals("H2O", queue.getNodeEntries().get(0).getKey().getName());
        assertEquals(5.0, queue.getNodeEntries().get(0).getValue());
    }
    /**
     * Tests enqueue on a reaction node with unvisited neighbors.
     */
    @Test
    void testEnqueueReactionUnvisited() {
        ArrayList<String> visited = new ArrayList<>();
        PriorityQueue queue = new PriorityQueue();
        ReactionNode node = new ReactionNode("Hydrolysis");
        node.addIncomingNeighbor(new MoleculeNode("H2O"), 10.0);
        queue.enqueue(node, 5.0, visited);
        assertEquals(0, queue.getNodeEntries().size());
    }
     /**
     * Tests enqueue on a reaction node with visited neighbors.
     */
    @Test
    void testEnqueueReactionVisited() {
        ArrayList<String> visited = new ArrayList<>();
        visited.add("H2O");
        PriorityQueue queue = new PriorityQueue();
        ReactionNode node = new ReactionNode("Hydrolysis");
        node.addIncomingNeighbor(new MoleculeNode("H2O"), 10.0);
        queue.enqueue(node, 5.0, visited);
        assertEquals(1, queue.getNodeEntries().size());
        assertEquals("Hydrolysis", queue.getNodeEntries().get(0).getKey().getName());
        assertEquals(5.0, queue.getNodeEntries().get(0).getValue());
    }
    /**
     * Tests dequeue operation on a empty queue.
     */
    @Test
    void testDequeueEmpty() {
        PriorityQueue queue = new PriorityQueue();
        Map.Entry<Node,Double> nodeEntry = queue.dequeue();
        assertEquals(null, nodeEntry);
    }
    /**
     * Tests dequeue operation.
     */
    @Test
    void testDequeue() {
        ArrayList<String> visited = new ArrayList<>();
        PriorityQueue queue = new PriorityQueue();
        MoleculeNode node = new MoleculeNode("H2O");
        queue.enqueue(node, 5.0, visited);
        Map.Entry<Node,Double> nodeEntry = queue.dequeue();
        assertEquals(0, queue.getNodeEntries().size());
        assertEquals("H2O", nodeEntry.getKey().getName());
        assertEquals(5.0, nodeEntry.getValue());
    }
    /**
     * Tests dequeue operation with two molecule nodes.
     */
    @Test
    void testDequeueTwoMoleculeNodes() {
        ArrayList<String> visited = new ArrayList<>();
        PriorityQueue queue = new PriorityQueue();
        MoleculeNode node1 = new MoleculeNode("H2O");
        MoleculeNode node2 = new MoleculeNode("SO2");
        queue.enqueue(node1, 5.0, visited);
        queue.enqueue(node2, 4.0, visited);
        Map.Entry<Node,Double> nodeEntry = queue.dequeue();
        assertEquals(1, queue.getNodeEntries().size());
        assertEquals("SO2", nodeEntry.getKey().getName());
        assertEquals(4.0, nodeEntry.getValue());
    }
}
