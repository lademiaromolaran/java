import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // put your code here
        int n = scanner.nextInt();
        int first = n / 100;
        int second = (n % 100) / 10;
        int third = n  % 10;

        if (third != 0){
            System.out.println(third + "" + second + "" + first);
        }
        else {
            System.out.println(second + "" + first);
        }
    }
}