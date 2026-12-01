package Classes;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class ResearchAlgorithm {

    public static SearchResult depthFirstSearch(RoadTripProblem problem){
        Node root = new Node(problem.getInitialState(), null, null);
        SearchResult result = new SearchResult();
        depthFirstVisit(problem, root, result);
        return result;
    }

    private static void depthFirstVisit(RoadTripProblem problem, Node node, SearchResult result){
        result.exploredNodes++;
        if (problem.isGoalState(node.getState())){
            result.addSolution(node);
            return;
        }
        List<Node> children = node.expand(problem);
        sortByNearestCity(children);
        for (Node child : children){
            depthFirstVisit(problem, child, result);
        }
    }

    public static SearchResult aStar(RoadTripProblem problem){
        Node root = new Node(problem.getInitialState(), null, null);
        PriorityQueue<SearchEntry> frontier = new PriorityQueue<>(
                Comparator.comparingDouble(entry -> entry.estimate));
        Map<String, Float> bestCost = new HashMap<>();

        SearchResult result = new SearchResult();
        frontier.add(new SearchEntry(root, 0.0f));
        bestCost.put(stateKey(root), 0.0f);

        while (!frontier.isEmpty()){
            SearchEntry entry = frontier.remove();
            Node node = entry.node;
            Float knownBest = bestCost.get(stateKey(node));
            if (knownBest == null || node.getState().getScore() > knownBest){
                continue;
            }

            result.exploredNodes++;
            if (problem.isGoalState(node.getState())){
                result.addSolution(node);
                return result;
            }

            List<Node> children = node.expand(problem);
            sortByNearestCity(children);
            for (Node child : children){
                float cost = child.getState().getScore();
                String key = stateKey(child);
                if (cost < bestCost.getOrDefault(key, Float.POSITIVE_INFINITY)){
                    bestCost.put(key, cost);
                    float estimate = cost + minimumSpanningTreeLowerBound(
                            problem, child.getState());
                    frontier.add(new SearchEntry(child, estimate));
                }
            }
        }
        return result;
    }

    public static SearchResult branchAndBound(RoadTripProblem problem){
        Node root = new Node(problem.getInitialState(), null, null);
        SearchResult result = new SearchResult();
        List<Node> greedyPath = greedySolution(problem);
        if (!greedyPath.isEmpty()){
            Node best = greedyPath.get(greedyPath.size() - 1);
            result.addSolution(best);
        }

        branchAndBoundVisit(problem, root, result);
        return result;
    }

    private static void branchAndBoundVisit(RoadTripProblem problem, Node node, SearchResult result){
        result.exploredNodes++;
        if (problem.isGoalState(node.getState())){
            result.consider(node);
            return;
        }

        float lowerBound = node.getState().getScore()
                + minimumSpanningTreeLowerBound(problem, node.getState());
        if (result.hasSolution() && lowerBound >= result.getCost()){
            result.prunedNodes++;
            return;
        }

        List<Node> children = node.expand(problem);
        sortByNearestCity(children);
        for (Node child : children){
            float childBound = child.getState().getScore()
                    + minimumSpanningTreeLowerBound(problem, child.getState());
            if (!result.hasSolution() || childBound < result.getCost()){
                branchAndBoundVisit(problem, child, result);
            } else {
                result.prunedNodes++;
            }
        }
    }

    public static float minimumSpanningTreeLowerBound(RoadTripProblem problem,
            UnitedStates state){
        List<City> remaining = new ArrayList<>();
        remaining.add(state.getCurrentPosition());
        for (City city : problem.getCities()){
            if (state.isUnvisited(city)){
                remaining.add(city);
            }
        }
        if (remaining.size() <= 1){
            return 0.0f;
        }

        Set<City> inTree = new HashSet<>();
        inTree.add(remaining.get(0));
        float cost = 0.0f;
        while (inTree.size() < remaining.size()){
            float best = Float.POSITIVE_INFINITY;
            for (City inside : inTree){
                for (City outside : remaining){
                    if (!inTree.contains(outside)){
                        best = Math.min(best, inside.DistanceTo(outside));
                    }
                }
            }
            if (Float.isInfinite(best)){
                break;
            }
            cost += best;

            City nearest = null;
            float nearestCost = Float.POSITIVE_INFINITY;
            for (City inside : inTree){
                for (City outside : remaining){
                    if (!inTree.contains(outside)){
                        float distance = inside.DistanceTo(outside);
                        if (distance < nearestCost){
                            nearestCost = distance;
                            nearest = outside;
                        }
                    }
                }
            }
            if (nearest != null){
                inTree.add(nearest);
            }
        }
        return cost;
    }

    private static List<Node> greedySolution(RoadTripProblem problem){
        Node node = new Node(problem.getInitialState(), null, null);
        List<Node> path = new ArrayList<>();
        path.add(node);
        while (!problem.isGoalState(node.getState())){
            List<Node> children = node.expand(problem);
            if (children.isEmpty()){
                return new ArrayList<>();
            }
            sortByNearestCity(children);
            node = children.get(0);
            path.add(node);
        }
        return path;
    }

    private static void sortByNearestCity(List<Node> nodes){
        nodes.sort(Comparator.comparingDouble(node ->
                node.getState().getScore()
                - node.getParent().getState().getScore()));
    }

    private static String stateKey(Node node){
        UnitedStates state = node.getState();
        StringBuilder key = new StringBuilder();
        key.append(state.getCurrentPosition().getId()).append(':');
        List<Integer> visited = new ArrayList<>();
        for (City city : state.getCurrentstate().keySet()){
            if (state.getCurrentstate().get(city) == 1){
                visited.add(city.getId());
            }
        }
        java.util.Collections.sort(visited);
        for (Integer id : visited){
            key.append(id).append(',');
        }
        return key.toString();
    }

    private static final class SearchEntry {
        final Node node;
        final float estimate;

        SearchEntry(Node node, float estimate){
            this.node = estimate == Float.POSITIVE_INFINITY ? null : node;
            this.estimate = estimate;
        }
    }

    public static final class SearchResult {
        private Node solution;
        private long exploredNodes;
        private long prunedNodes;

        private SearchResult(){}

        public Node getSolution(){
            return solution;
        }

        public List<Node> getSolutionPath(){
            return solution == null ? new ArrayList<Node>() : solution.getPath();
        }

        public float getCost(){
            return solution == null ? Float.POSITIVE_INFINITY : solution.getState().getScore();
        }

        public long getExploredNodes(){
            return exploredNodes;
        }

        public long getPrunedNodes(){
            return prunedNodes;
        }

        private void addSolution(Node node){
            if (solution == null || node.getState().getScore() < solution.getState().getScore()){
                solution = node;
            }
        }

        private void consider(Node node){
            addSolution(node);
        }

        private boolean hasSolution(){
            return solution != null;
        }
    }
}
