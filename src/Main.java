import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean loop = true;

        int schritte = 0;

        System.out.println("Unteres Limit angeben:");
        double u_limit = scanner.nextDouble();

        System.out.println("Oberes Limit angeben:");
        double o_limit = scanner.nextDouble();

        System.out.println("Schrittweite angeben:");
        while (loop == true){
            schritte = scanner.nextInt();
            if (schritte == 0){
                System.out.println("Div durch 0 ist hier nicht erlaubt!");
            }
            else{
                loop = false;
            }
        }

        double differenz = o_limit - u_limit;
        double schrittweite = differenz / schritte;

        System.out.println("Die Schrittweite beträgt: " + schrittweite);

        for (int i = 0; i <= schritte; i++) {
            double aktuellerPreis = u_limit + (i * schrittweite);

            System.out.printf("Stufe %2d: %.2f €%n", i, aktuellerPreis);
        }
    }
}