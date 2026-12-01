// package dijkstra;

// import java.util.ArrayList;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import org.junit.jupiter.api.Test;

// import graph.ReactionGraph;

// public class MultiDijkstraTest {
//     private MultiDijkstra dijkstra;
//     private ReactionGraph graph;

//     /**
//      * Tests multi-djikstra's algorithm when there are no starting reactants
//      */
//     @Test
//     void testDijkstraReactionZeroStartingReactants() {
//         ReactionGraph graph = new ReactionGraph();
//         ArrayList<String> initialReactants = new ArrayList<>();
//         String targetProduct = "H2O";
//         graph.addReaction(new String[]{"OH", "H"}, "Dehydration Synthesis", new String[]{"H2O"}, 5.0);
//         String answer = MultiDijkstra.runAlgorithm(graph, initialReactants, targetProduct);
//         assertEquals("No possible path\n", answer);
//     }

//     /**
//      * Tests multi-djikstra's algorithm when there is only 1 of two starting reactants.
//      */
//     @Test
//     void testDijkstraReactionOneOfTwoStartingReactants() {
//         ReactionGraph graph = new ReactionGraph();
//         ArrayList<String> initialReactants = new ArrayList<>();
//         initialReactants.add("OH");
//         String targetProduct = "H2O";
//         graph.addReaction(new String[]{"OH", "H"}, "Dehydration Synthesis", new String[]{"H2O"}, 5.0);
//         String answer = MultiDijkstra.runAlgorithm(graph, initialReactants, targetProduct);
//         assertEquals("No possible path\n", answer);
//     }

//     /**
//      * Tests multi-djikstra's algorithm when there are two of two starting reactants.
//      */
//     @Test
//     void testDijkstraReactionTwoOfTwoStartingReactants() {
//         ReactionGraph graph = new ReactionGraph();
//         ArrayList<String> initialReactants = new ArrayList<>();
//         initialReactants.add("OH");
//         initialReactants.add("H");
//         String targetProduct = "H2O";
//         graph.addReaction(new String[]{"OH", "H"}, "Dehydration Synthesis", new String[]{"H2O"}, 5.0);
//         String answer = MultiDijkstra.runAlgorithm(graph, initialReactants, targetProduct);
//         assertEquals("Min Time: 5.00\nReactions Needed:\nDehydration Synthesis\n", answer);
//     }
    // /**
    //  * Tests multi-djikstra's algorithm when we start with the product.
    //  */
    // @Test
    // void testDijkstraReactionStartWithProduct() {
    //     ReactionGraph graph = new ReactionGraph();
    //     ArrayList<String> initialReactants = new ArrayList<>();
    //     initialReactants.add("H2O");
    //     String targetProduct = "H2O";
    //     graph.addReaction(new String[]{"OH", "H"}, "Dehydration Synthesis", new String[]{"H2O"}, 5.0);
    //     Double answer = MultiDijkstra.runAlgorithm(graph, initialReactants, targetProduct);
    //     assertEquals(0.0, answer);
    // }
    // /**
    //  * Tests multi-djikstra's algorithm when there are two reactions.
    //  */
    // @Test
    // void testDijkstraReactionTwoReactions() {
    //     ReactionGraph graph = new ReactionGraph();
    //     ArrayList<String> initialReactants = new ArrayList<>();
    //     initialReactants.add("OH");
    //     initialReactants.add("H");
    //     initialReactants.add("NAOH");
    //     initialReactants.add("HCL");
    //     String targetProduct = "H2O";
    //     graph.addReaction(new String[]{"OH", "H"}, "Dehydration Synthesis", new String[]{"H2O"}, 5.0);
    //     graph.addReaction(new String[]{"HCL", "NAOH"}, "Acid-Base Neutralization", new String[]{"H2O"}, 10.0);
    //     Double answer = MultiDijkstra.runAlgorithm(graph, initialReactants, targetProduct);
    //     assertEquals(5.0, answer);
    // }
    // /**
    //  * Tests multi-djikstra's algorithm with multiple reactions needed to get to the product, making sure that the limiting reactant's value is usesd..
    //  */
    // @Test
    // void testDijkstraReactionMultipleReactions1() {
    //     ReactionGraph graph = new ReactionGraph();
    //     ArrayList<String> initialReactants = new ArrayList<>();
    //     initialReactants.add("A");
    //     initialReactants.add("B");
    //     initialReactants.add("D");
    //     initialReactants.add("E");
    //     String targetProduct = "G";
    //     graph.addReaction(new String[]{"A", "B"}, "A+B->C", new String[]{"C"}, 5.0);
    //     graph.addReaction(new String[]{"D", "E"}, "D+E->F", new String[]{"F"}, 12.0);
    //     graph.addReaction(new String[]{"C", "F"}, "C+F->G", new String[]{"G"}, 5.0);
    //     Double answer = MultiDijkstra.runAlgorithm(graph, initialReactants, targetProduct);
    //     assertEquals(17.0, answer);
    // }
    // /**
    //  * Tests multi-djikstra's algorithm with multiple reactions needed to get to the product.
    //  */
    // @Test
    // void testDijkstraReactionMultipleReactions2() {
    //     ReactionGraph graph = new ReactionGraph();
    //     ArrayList<String> initialReactants = new ArrayList<>();
    //     initialReactants.add("A");
    //     initialReactants.add("B");
    //     initialReactants.add("D");
    //     initialReactants.add("E");
    //     String targetProduct = "G";
    //     graph.addReaction(new String[]{"A", "B"}, "A+B->C", new String[]{"C"}, 5.0);
    //     graph.addReaction(new String[]{"D", "E"}, "D+E->F", new String[]{"F"}, 12.0);
    //     graph.addReaction(new String[]{"F", "B"}, "D+B->G", new String[]{"G"}, 14.0);
    //     Double answer = MultiDijkstra.runAlgorithm(graph, initialReactants, targetProduct);
    //     assertEquals(26.0, answer);
    // }
    // /**
    //  * Tests multi-djikstra's algorithm with multiple reactions needed to get to the product.
    //  */
    // @Test
    // void testDijkstraReactionMultipleReactions3() {
    //     ReactionGraph graph = new ReactionGraph();
    //     ArrayList<String> initialReactants = new ArrayList<>();
    //     initialReactants.add("A");
    //     initialReactants.add("B");
    //     initialReactants.add("D");
    //     initialReactants.add("E");
    //     String targetProduct = "G";
    //     graph.addReaction(new String[]{"A", "B"}, "A+B->C", new String[]{"C"}, 5.0);
    //     graph.addReaction(new String[]{"D", "E"}, "D+E->F", new String[]{"F"}, 12.0);
    //     graph.addReaction(new String[]{"B", "D"}, "B+D->M", new String[]{"M"}, 7.0);
    //     graph.addReaction(new String[]{"F", "M"}, "F+L->G", new String[]{"G"}, 14.0);
    //     Double answer = MultiDijkstra.runAlgorithm(graph, initialReactants, targetProduct);
    //     assertEquals(26.0, answer);
    // }
// }