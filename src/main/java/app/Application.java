package app;

import dijkstra.MultiDijkstra;
import graph.ReactionGraph;

public class Application {
    public static void main(String[] args) {
        //Test Example 1
        ReactionGraph graph1 = new ReactionGraph();
        graph1.addReaction(new String[]{"OH","H"}, "Dehydration Synthesis", new String[]{"H2O"}, 2.00);
        graph1.addReaction(new String[]{"CH4","O2"}, "Combustion of CH4", new String[]{"CO2"}, 5.00);
        String result1 = MultiDijkstra.runAlgorithm(graph1, new String[]{"OH","H","CH4","O2"}, "H2O");
        System.out.print("-----\nTest Example 1\n" + result1);
        //Test Example 2
        ReactionGraph graph2 = new ReactionGraph();
        graph2.addReaction(new String[]{"H2O"}, "Hydrolysis", new String[]{"OH","H"}, 5.00);
        graph2.addReaction(new String[]{"Zn","HCl"}, "Metal-Acid Displacement", new String[]{"ZnCl2", "H"}, 5.00);
        graph2.addReaction(new String[]{"H","Na"}, "Hydride Formation", new String[]{"NaH"}, 9.00);
        String result2 = MultiDijkstra.runAlgorithm(graph2, new String[]{"H2O","Zn","HCl","Na"}, "NaH");
        System.out.print("-----\nTest Example 2\n" + result2);
        //Test Example 3
        ReactionGraph graph3 = new ReactionGraph();
        graph3.addReaction(new String[]{"S","O2"}, "Combustion of S", new String[]{"SO2"}, 5.00);
        graph3.addReaction(new String[]{"OH","H"}, "Dehydration Synthesis", new String[]{"H2O"}, 2.00);
        graph3.addReaction(new String[]{"SO2","H2O"}, "Sulfuric Acid Production", new String[]{"H2SO3"}, 7.00);
        String result3 = MultiDijkstra.runAlgorithm(graph3, new String[]{"S","O2","OH","H"}, "H2SO3");
        System.out.print("-----\nTest Example 3\n" + result3);
        // //Test Example 4
        ReactionGraph graph4 = new ReactionGraph();
        graph4.addReaction(new String[]{"CH4","O2"}, "Combustion of CH4", new String[]{"CO2","H2O"}, 5.00);
        graph4.addReaction(new String[]{"OH","H"}, "Dehydration Sythesis", new String[]{"H2O"}, 2.00);
        graph4.addReaction(new String[]{"H2O"}, "Hydrolysis", new String[]{"OH","H"}, 5.00);
        graph4.addReaction(new String[]{"Na","Cl"}, "Ionic Bond Formation", new String[]{"NaCl"}, 6.00);
        graph4.addReaction(new String[]{"Na2CO3","H2O"}, "CO2 Scrubbing", new String[]{"NaOH", "CO2"}, 35.00);
        graph4.addReaction(new String[]{"NaCl","H2O"}, "Brine Electrolysis", new String[]{"NaOH", "Cl2","H2"}, 17.00);
        graph4.addReaction(new String[]{"FeCl","NaOH"}, "Precipitation", new String[]{"FeOH"}, 23.00);
        String result4 = MultiDijkstra.runAlgorithm(graph4, new String[]{"CH4","O2","H","OH","Na","Cl","FeCl","Na2CO3"}, "FeOH");
        System.out.print("-----\nTest Example 4\n" + result4);
    }
}