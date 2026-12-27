import java.util.Scanner;
class ArmstrongNumber {
    static boolean isArmstrong(int number) {
        int temp = number;
        int count = 0;
        long sum = 0;
        int n = number;
        do {
            count++;
            n = n / 10;
        } while (n != 0);
        n = number;
        do {
            int digit = n % 10;
            long power = 1;
            for (int i = 1; i <= count; i++)
                power *= digit;
            sum += power;
            n = n / 10;
        } while (n != 0);

        return sum == temp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        if (isArmstrong(number))
            System.out.println(number + " is an Armstrong Number");
        else
            System.out.println(number + " is Not an Armstrong Number");
    }
}
