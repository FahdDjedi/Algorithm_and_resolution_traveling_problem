package Classes;

import java.util.HashMap;

public class UnitedStates {
    private final HashMap<City, Integer> Currentstate;
    private final City CurrentPosition;
    private final Float score;

    public UnitedStates(HashMap<City, Integer> currentstate, City currentPosition, Float score) {
        this.Currentstate = new HashMap<>(currentstate);
        this.CurrentPosition = currentPosition;
        this.score = score;
    }

    public HashMap<City, Integer> getCurrentstate() {
        return Currentstate;
    }

    public City getCurrentPosition() {
        return CurrentPosition;
    }

    public Float getScore() {
        return score;
    }

    public boolean isVisited(City city){
        if(Currentstate.containsKey(city)){
            return Currentstate.get(city) == 1;
        }
        return false;
    }

    public boolean isUnvisited(City city){
        return Currentstate.containsKey(city) && Currentstate.get(city) == 0;
    }

    /** Vérifie si la ville appartient au problème. */
    public boolean isValidPosition(City city){
        return Currentstate.containsKey(city);
    }

    public boolean allVisited(){
        for (Integer value : Currentstate.values()){
            if (value == 0){
                return false;
            }
        }
        return true;
    }
 
}
