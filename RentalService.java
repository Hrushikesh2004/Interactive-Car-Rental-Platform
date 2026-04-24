import java.util.ArrayList;

public class RentalService {

    private ArrayList<Car> cars = new ArrayList<>();

    public void addCar(Car car) {
        cars.add(car);
    }

    public void displayAvailableCars() {

        System.out.println("\nAvailable Cars:");

        for (Car car : cars) {

            if (car.isAvailable()) {

                System.out.println(
                        "Car ID: " + car.getCarId() +
                        " | Brand: " + car.getBrand()
                );
            }
        }
    }

    public void rentCar(int carId) {

        for (Car car : cars) {

            if (car.getCarId() == carId) {

                if (car.isAvailable()) {

                    car.rentCar();

                    System.out.println(
                            "Car rented successfully!"
                    );

                } else {

                    System.out.println(
                            "Car is already rented."
                    );
                }

                return;
            }
        }

        System.out.println("Car not found.");
    }

    public void returnCar(int carId) {

        for (Car car : cars) {

            if (car.getCarId() == carId) {

                car.returnCar();

                System.out.println(
                        "Car returned successfully!"
                );

                return;
            }
        }

        System.out.println("Car not found.");
    }
}
