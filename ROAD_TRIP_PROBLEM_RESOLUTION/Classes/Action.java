package Classes;

public class Action {
    private final City CityToGoTo;

    public Action(City cityToGoTo) {
        this.CityToGoTo = cityToGoTo;
    }

    public City getCityToGoTo() {
        return CityToGoTo;
    }

    public Float CostToMove(City fromCity) {
        return fromCity.DistanceTo(CityToGoTo);
    }
}
