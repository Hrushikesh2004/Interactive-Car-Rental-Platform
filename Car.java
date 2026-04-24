public class Car {

    private int carId;
    private String brand;
    private boolean isAvailable;

    public Car(int carId, String brand) {
        this.carId = carId;
        this.brand = brand;
        this.isAvailable = true;
    }

    public int getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rentCar() {
        isAvailable = false;
    }

    public void returnCar() {
        isAvailable = true;
    }
}