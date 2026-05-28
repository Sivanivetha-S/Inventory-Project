import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        InventoryController controller =
                new InventoryController();

        InventoryView view =
                new InventoryView();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            view.showMenu();

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    controller.addProduct();
                    break;

                case 2:
                    controller.viewProducts();
                    break;

                case 3:
                    controller.updateStock();
                    break;

                case 4:
                    controller.removeProduct();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while(choice != 5);
    }
}