package Classes;

import java.util.List;

public class Main {
    private static final int[] INSTANCE_SIZES = {5, 10, 15, 20, 25, 30};

    public static void main(String[] args){
        AvailableCities available = new AvailableCities();
        for (int size : INSTANCE_SIZES){
            City[] cities = new City[size];
            System.arraycopy(available.cities, 0, cities, 0, size);
            City start = cities[0];
            RoadTripProblem problem = new RoadTripProblem(cities, start);

            long dfsStart = System.nanoTime();
            ResearchAlgorithm.SearchResult dfs = ResearchAlgorithm.depthFirstSearch(problem);
            long dfsTime = (System.nanoTime() - dfsStart) / 1_000_000;

            long bbStart = System.nanoTime();
            ResearchAlgorithm.SearchResult branch = ResearchAlgorithm.branchAndBound(problem);
            long bbTime = (System.nanoTime() - bbStart) / 1_000_000;

            long astarStart = System.nanoTime();
            ResearchAlgorithm.SearchResult astar = ResearchAlgorithm.aStar(problem);
            long astarTime = (System.nanoTime() - astarStart) / 1_000_000;

            System.out.println("n=" + size);
            printResult("DFS", dfs, dfsTime);
            printResult("A*", astar, astarTime);
            printResult("Branch-and-bound", branch, bbTime);
        }
    }

    private static void printResult(String name, ResearchAlgorithm.SearchResult result, long timeMs){
        System.out.println("  " + name + ": cost=" + result.getCost()
                + ", explored=" + result.getExploredNodes()
                + ", pruned=" + result.getPrunedNodes()
                + ", time=" + timeMs + "ms");
        List<Node> path = result.getSolutionPath();
        if (!path.isEmpty()){
            StringBuilder cities = new StringBuilder();
            for (Node node : path){
                if (cities.length() > 0){
                    cities.append(" -> ");
                }
                cities.append(node.getState().getCurrentPosition().getId());
            }
            System.out.println("    path=" + cities);
        }
    }
}
