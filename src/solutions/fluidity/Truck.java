package solutions.fluidity;

public class Truck extends Vehicle implements Refuelable, Maintainable {

    private static final int TRUCK_MAX_CARGO = 18000;

    public Truck() {
        super(TRUCK_MAX_CARGO);
    }

    @Override
    public void drive() {
        //implementation hidden
    }

    @Override
    public void fillUpPetrol() {
        //implementation hidden
    }

    @Override
    public void changeOil() {
        //implementation hidden
    }

    @Override
    public void printStats() {
        //implementation hidden
    }
}
