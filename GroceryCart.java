import java.util.*;
class GroceryCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> prices = new ArrayList<>();
        int n = sc.nextInt();
        int total = 0;
        for (int i = 0; i < n; i++) {
            int price = sc.nextInt();
            prices.add(price);
            total += price;
        }
        int max = Collections.max(prices);
        int min = Collections.min(prices);
        System.out.println("Product Prices: " + prices);
        System.out.println("Total Price: " + total);
        System.out.println("Highest Price: " + max);
        System.out.println("Lowest Price: " + min);
    }
}
