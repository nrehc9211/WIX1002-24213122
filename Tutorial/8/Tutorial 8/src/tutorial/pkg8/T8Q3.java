package tutorial.pkg8;

class Coordinate2D {
    private int x;
    private int y;

    Coordinate2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    Coordinate2D() {
        this.x = 0;
        this.y = 0;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void displayCoordinate() {
        System.out.println("Coordinate: (" + x + ", " + y + ")");
    }
}

public class T8Q3 {

}
