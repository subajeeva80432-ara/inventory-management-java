import java.util.*;

public class Inventory_Management_System {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        HashMap<String,Integer> stock = new HashMap<>();

        while(true){

            System.out.println("1. Add Product");
            System.out.println("2. Update Stock");
            System.out.println("3. View Inventory");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch(choice){

                case 1:

                    System.out.print("Enter Product Name: ");
                    String name = sc.next();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    stock.put(name,qty);

                    System.out.println("Product added successfully!");
                    break;

                case 2:

                    System.out.print("Enter Product Name: ");
                    name = sc.next();

                    if(stock.containsKey(name)){

                        System.out.print("Enter quantity to add: ");
                        qty = sc.nextInt();

                        stock.put(name,stock.get(name) + qty);

                        System.out.println("Stock updated successfully!");

                    }else{

                        System.out.println("Product not found");

                    }

                    break;

                case 3:

                    System.out.println("--- Inventory List ----");

                    for(Map.Entry<String,Integer> item : stock.entrySet()){

                        System.out.println(item.getKey() + " : " + item.getValue());

                    }

                    break;

                case 4:

                    System.out.println("Exiting Program...");
                    return;

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}
