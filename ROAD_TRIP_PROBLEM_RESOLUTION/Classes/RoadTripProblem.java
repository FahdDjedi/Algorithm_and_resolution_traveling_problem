package Classes;

import java.util.*;

public class RoadTripProblem {
    private final City[] cities;
    private final City startCity;

    public RoadTripProblem() {
        this(new AvailableCities().cities, null);
    }

    public RoadTripProblem(City[] cities, City startCity) {
        if (cities == null || cities.length == 0){
            throw new IllegalArgumentException("The problem must contain at least one city.");
        }
        this.cities = cities.clone();
        this.startCity = startCity == null ? this.cities[0] : startCity;
    }

    public City[] getCities(){
        return cities.clone();
    }

    public City getStartCity(){
        return startCity;
    }

    public UnitedStates getInitialState() {
        HashMap<City, Integer> initialState = new HashMap<>();
        for (City city : cities) {
            if (city.getId() == startCity.getId()) {
                initialState.put(city, 2);
            } else {
                initialState.put(city, 0);
            }
        }
        Float initialScore = 0.0f;

        return new UnitedStates(initialState, startCity, initialScore);
    }

    public List<Action> getAction(){
        List<Action> actionList = new ArrayList<>();
        for (City city : cities) {
            actionList.add(new Action(city));
        }
        return actionList;
    }

    public boolean isGoalState(UnitedStates state){
        return state.allVisited();
    }

    public UnitedStates succession(UnitedStates state, Action action){
        HashMap<City, Integer> newCurrentState = new HashMap<>(state.getCurrentstate());
        newCurrentState.put(state.getCurrentPosition(), 1);
        newCurrentState.put(action.getCityToGoTo(), 2);
        UnitedStates newstate = new UnitedStates(newCurrentState, action.getCityToGoTo(), 
            state.getScore() + state.getCurrentPosition().DistanceTo(action.getCityToGoTo()));
        return newstate;
    }
}
