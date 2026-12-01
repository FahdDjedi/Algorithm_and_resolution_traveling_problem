package Classes;

import java.util.List;

public class Exercise {
    private static final int[] INSTANCE_SIZES = {5, 10, 15, 20, 25, 30};

    public static void main(String[] args) {
        AvailableCities availableCities = new AvailableCities();

        for (int size : INSTANCE_SIZES) {
            City[] cities = new City[size];
            System.arraycopy(availableCities.cities, 0, cities, 0, size);

            // City 1 is the chosen starting city for the L(n) instances.
            RoadTripProblem problem = new RoadTripProblem(cities, cities[0]);

            System.out.println("Road-trip instance L(" + size + ")");

            printResult("Depth-first search",
                    ResearchAlgorithm.depthFirstSearch(problem));
            printResult("A*",
                    ResearchAlgorithm.aStar(problem));
            printResult("Branch-and-bound",
                    ResearchAlgorithm.branchAndBound(problem));
        }
    }

    private static void printResult(String algorithm,
            ResearchAlgorithm.SearchResult result) {
        System.out.println("  " + algorithm
                + ": cost=" + formatCost(result.getCost())
                + ", explored=" + result.getExploredNodes()
                + ", pruned=" + result.getPrunedNodes());

        List<Node> path = result.getSolutionPath();
        if (!path.isEmpty()) {
            StringBuilder route = new StringBuilder();
            for (Node node : path) {
                if (route.length() > 0) {
                    route.append(" -> ");
                }
                route.append(node.getState().getCurrentPosition().getId());
            }
            System.out.println("  Path: " + route);
        } else {
            System.out.println("  No solution found.");
        }
    }

    private static String formatCost(float cost) {
        return Float.isInfinite(cost) ? "infinity" : String.format("%.3f", cost);
    }
}
