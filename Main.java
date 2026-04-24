import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RentalService service =
                new RentalService();

        service.addCar(
                new Car(1, "Toyota")
        );

        service.addCar(
                new Car(2, "Honda")
        );

        service.addCar(
                new Car(3, "Hyundai")
        );

        int choice;

        do {

            System.out.println(
                    "\n===== Car Rental System ====="
            );

            System.out.println("1. View Available Cars");
            System.out.println("2. Rent Car");
            System.out.println("3. Return Car");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    service.displayAvailableCars();
                    break;

                case 2:

                    System.out.print(
                            "Enter Car ID to rent: "
                    );

                    int rentId = sc.nextInt();

                    service.rentCar(rentId);
                    break;

                case 3:

                    System.out.print(
                            "Enter Car ID to return: "
                    );

                    int returnId = sc.nextInt();

                    service.returnCar(returnId);
                    break;

                case 4:

                    System.out.println(
                            "Thank you!"
                    );
                    break;

                default:

                    System.out.println(
                            "Invalid choice."
                    );
            }

        } while (choice != 4);

        sc.close();
    }
}
