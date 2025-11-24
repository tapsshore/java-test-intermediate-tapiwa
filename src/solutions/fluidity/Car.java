package solutions.fluidity;

public class Car extends Vehicle implements Refuelable, Maintainable {

    private static final int CAR_MAX_CARGO = 500;

    public Car() {
        super(CAR_MAX_CARGO);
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
