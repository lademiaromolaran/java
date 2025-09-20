import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // put your code here
        // You can use scanner.nextBoolean() to read a boolean value
        int numReeseCups = scanner.nextInt();
        boolean isWeekend = scanner.nextBoolean();

        if (numReeseCups >= 10 && numReeseCups <= 20){
            if(!isWeekend){
                System.out.println(true);
            }
            else{
                System.out.println(false);
            }
        }

        else if (numReeseCups >= 15 && numReeseCups <= 25){
            if(isWeekend){
                System.out.println(true);
            }
            else{
                System.out.println(false);
            }
        }

        else {
            System.out.println(false);
        }
        scanner.close();
    }
}