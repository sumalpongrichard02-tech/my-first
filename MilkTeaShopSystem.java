import java.util.InputMismatchException;
import java.util.Scanner;

public class MilkTeaShopSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

       
        String[] drinks = {
                "Wintermelon Milk Tea",
                "Taro Milk Tea",
                "Matcha Milk Tea",
                "Chocolate Milk Tea",
                "Okinawa Milk Tea",
                "Hokkaido Milk Tea",
                "Thai Milk Tea",
                "Strawberry Milk Tea",
                "Mango Milk Tea",
                "Blueberry Milk Tea",
                "Caramel Milk Tea",
                "Hazelnut Milk Tea",
                "Vanilla Milk Tea",
                "Honeydew Milk Tea",
                "Almond Milk Tea",
                "Black Forest Milk Tea",
                "Cookies & Cream Milk Tea",
                "Red Velvet Milk Tea",
                "Cheesecake Milk Tea",
                "Brown Sugar Milk Tea"
        };

        double[] prices = {
                90, 95, 100, 105, 110,
                115, 120, 125, 130, 135,
                140, 145, 150, 155, 160,
                165, 170, 175, 180, 185
        };

        String[] orderList = new String[100];
        double[] orderPrices = new double[100];

        int orderCount = 0;
        double total = 0;
        boolean running = true;

        System.out.println("=================================");
        System.out.println("      SUMALPONG MILK TEA SHOP ");
        System.out.println("=================================");

        while (running) {
            try {
                System.out.println("\n------- MENU -------");
                for (int i = 0; i < drinks.length; i++) {
                    System.out.println((i + 1) + ". " + drinks[i] + " - php" + prices[i]);
                }

                System.out.println((drinks.length + 1) + ". Checkout");
                System.out.println((drinks.length + 2) + ". Exit");

                System.out.print("Choose option: ");
                int choice = scanner.nextInt();

                if (choice >= 1 && choice <= drinks.length) {
                    String drinkName = drinks[choice - 1];
                    double basePrice = prices[choice - 1];

                   
                    System.out.println("\nSelect Size:");
                    System.out.println("1. Small");
                    System.out.println("2. Medium (+10)");
                    System.out.println("3. Large (+20)");
                    System.out.print("Enter size: ");
                    int size = scanner.nextInt();

                    double sizePrice = 0;
                    if (size == 2) sizePrice = 10;
                    else if (size == 3) sizePrice = 20;

                    System.out.println("\nSugar Level:");
                    System.out.println("1. 0%");
                    System.out.println("2. 25%");
                    System.out.println("3. 50%");
                    System.out.println("4. 75%");
                    System.out.println("5. 100%");
                    System.out.print("Choose sugar level: ");
                    int sugar = scanner.nextInt();

                   
                    System.out.print("Enter quantity: ");
                    int qty = scanner.nextInt();

                    if (qty <= 0) {
                        System.out.println("Quantity must be greater than 0.");
                        continue;
                    }

                    double subtotal = (basePrice + sizePrice) * qty;

                    orderList[orderCount] = drinkName + " x" + qty;
                    orderPrices[orderCount] = subtotal;
                    orderCount++;
                    total += subtotal;

                    System.out.println("Item added! Subtotal: php" + subtotal);
                }

                else if (choice == drinks.length + 1) {  
                    if (orderCount == 0) {
                        System.out.println("No orders yet.");
                        continue;
                    }

                    System.out.println("\n=========== RECEIPT ===========");
                    for (int i = 0; i < orderCount; i++) {
                        System.out.println(orderList[i] + " - php" + orderPrices[i]);
                    }

                    System.out.println("-------------------------------");
                    System.out.println("TOTAL: php" + total);

                    double payment = 0;
                    while (true) {
                        System.out.print("Enter payment: php ");
                        payment = scanner.nextDouble();
                        if (payment < total) {
                            System.out.println("Not enough money. Try again.");
                        } else {
                            break;
                        }
                    }

                    double change = payment - total;
                    System.out.println("-------------------------------");
                    System.out.println("Payment: php" + payment);
                    System.out.println("Change : php" + change);
                    System.out.println("================================");
                    System.out.println("Thank you! Come again!");

                    total = 0;
                    orderCount = 0;
                }

                else if (choice == drinks.length + 2) { 
                    running = false;
                    System.out.println("Exiting system...");
                }

                else {
                    System.out.println("Invalid choice.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                scanner.nextLine(); 
            }
        }

        scanner.close();
        System.out.println("System closed.");
    }
}

