import java.util.*;

public class ques2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> shopcart = new ArrayList<>();

        shopcart.add("0.Phone");
        shopcart.add("1.Phone case");
        shopcart.add("2.Watch");
        shopcart.add("3.TV");
        shopcart.add("4.Tablet");
        shopcart.add("5.Laptop");
        shopcart.add("6.Mixer");

        System.out.println(shopcart);

        while (true) {
            System.out.print("Enter item number you wish to buy: ");
            try {
                int choice = sc.nextInt(); 
                System.out.println("Your choice is: " + shopcart.get(choice));
                break; 
            } catch (InputMismatchException e) {
                System.out.println(" Please enter a number only!");
                sc.nextLine(); 
            } catch (IndexOutOfBoundsException e) {
                System.out.println(" Please enter a proper number. " );
            } finally {
                System.out.println("Order processed.");
            }
        }
        sc.close();
    }
}
