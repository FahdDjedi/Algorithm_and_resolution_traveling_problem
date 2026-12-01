package Classes;

public class City {
    private final int Id;
    private final Coordonate coordonate;

    public City(int id, Coordonate coordonate) {
        this.Id = id;
        this.coordonate = coordonate;
    }

    public int getId() {
        return Id;
    }

    public Coordonate getCoordonate() {
        return coordonate;
    }

    public float DistanceTo(City other) {
        int x1 = this.coordonate.getX();
        int y1 = this.coordonate.getY();
        int x2 = other.getCoordonate().getX();
        int y2 = other.getCoordonate().getY();

        return (float) Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    
}
