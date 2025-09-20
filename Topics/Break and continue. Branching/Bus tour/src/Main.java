import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int busHeight = scanner.nextInt();
        int numBridges = scanner.nextInt();
        int bridgeHeight = scanner.nextInt();
        boolean willCrash = true;

        for (int i = 1; i <= numBridges; i++) {
            if ((bridgeHeight - busHeight < 0) || (bridgeHeight == busHeight)) {
                willCrash = true;
                System.out.println("Will crash on bridge " + i);
                break;
            }
            else {
                willCrash = false;
                if (i != numBridges) {
                    bridgeHeight = scanner.nextInt();
                }
                else {
                    break;
                }
            }

        }

        if(!willCrash){
            System.out.println("Will not crash");
        }
    }
}