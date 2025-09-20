import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int size = scanner.nextInt();
        int[] arr = new int[size];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = scanner.nextInt();
        }

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        boolean isNext = false;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == n) {
                if (arr[i + 1] == m) {
                    isNext = true;
                }
            }

            else if (arr[i] == m) {
                if (arr[i + 1] == n) {
                    isNext = true;
                }
            }

        }

        System.out.println(isNext);
    }
}