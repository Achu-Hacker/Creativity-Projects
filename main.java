import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner scoy = new Scanner(System.in);
        System.out.print("What position in the sequence?");
        int position = scoy.nextInt();
        System.out.println(fib(position));
    }
    
    static int fib(int x) {
        if (x == 1) {
            return 0;
        }
        else if (x == 2) {
            return 1;
        }
        else {
            return fib(x-1) + fib(x-2);
        }
    }

}