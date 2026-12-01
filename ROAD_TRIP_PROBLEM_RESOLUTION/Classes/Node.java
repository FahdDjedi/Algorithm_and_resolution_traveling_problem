package Classes;
import java.util.*;

public class Node {
    private final UnitedStates state;
    private final Node parent;
    private final Action parentAction; 

    public Node(UnitedStates state, Node parent, Action parentAction) {
        this.state = state;
        this.parent = parent;
        this.parentAction = parentAction;
    }

    public UnitedStates getState() {
        return state;
    }

    public Node getParent() {
        return parent;
    }

    public Action getParentAction() {
        return parentAction;
    }

    public List<Node> expand(RoadTripProblem problem){
        List<Node> children = new LinkedList<>();

        for (Action action : problem.getAction()) {
            Node child = this.buildChild(problem, action);
            if (child != null) {
                children.add(child);
            }
        }
        return children;
    }

    /** Vérifie si une action est valide pour ce noeud */
    private boolean isActionValid(Action action){
        City candidatePosition = action.getCityToGoTo();
        if (!this.getState().isValidPosition(candidatePosition)){
            return false;
        }
        return this.getState().isUnvisited(candidatePosition);
    }

    /** Génère un nœud enfant pour une action donnée. Si l'action n'est pas valide, retourne null */
    private Node buildChild(RoadTripProblem problem, Action action){
        if (!this.isActionValid(action)){
            return null;
        }
    
        UnitedStates childState = problem.succession(this.state, action);
        return new Node(childState, this, action);
        
    }

    /** Retourne la liste des noeuds formant le chemin de la racine à ce noeud */
    public List<Node> getPath() {
        List<Node> path_back = new LinkedList<>();
        Node node = this;
        while (node != null) {
            path_back.add(0, node); // ajoute au début pour inverser l'ordre
            node = node.getParent();
        }
        return path_back;
    }
}