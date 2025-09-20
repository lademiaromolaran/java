import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // start coding here
        String shape = scanner.nextLine();

        switch(shape){
            case "rectangle":
                double a = scanner.nextDouble();
                double b = scanner.nextDouble();
                System.out.println(a * b);
                break;

            case "triangle":
                double ta = scanner.nextDouble();
                double tb = scanner.nextDouble();
                double tc = scanner.nextDouble();
                double p = (ta + tb + tc) / 2;
                System.out.println(Math.sqrt(p * (p - ta) * (p - tb) * (p - tc)));
                break;
            case "circle":
                double r = scanner.nextDouble();
                System.out.println(3.14 * r * r);
                break;
            default:
                System.out.println("invalid shape");
                break;
        }
    }
}