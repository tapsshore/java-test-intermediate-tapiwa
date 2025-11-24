package solutions.fluidity;

public abstract class Vehicle {

    protected int cargoSpace = 0;
    protected final int maxCargoCapacity;

    public Vehicle(int maxCargoCapacity) {
        this.maxCargoCapacity = maxCargoCapacity;
    }

    public void addCargo(int kgs) {
        if (kgs > maxCargoCapacity) {
            throw new IllegalArgumentException("too heavy");
        }
        this.cargoSpace = kgs;
    }

    public abstract void drive();

    public abstract void printStats();
}
