import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        // put your code here
        Scanner scanner = new Scanner(System.in);
        String[] arr = scanner.nextLine().split(" ");
        boolean isOrderRight = true;

        for (int i = 0; i < arr.length - 1; i++){
            if (arr[i].compareTo(arr[i + 1]) <= 0) {
                continue;
            }
            else {
                isOrderRight = false;
                break;
            }
        }

        System.out.println(isOrderRight);
        scanner.close();
    }
}