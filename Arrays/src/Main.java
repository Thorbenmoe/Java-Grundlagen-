import java.util.Scanner;

//Aufgabe aus der Probeklausur

public class Main
{

    public static void main(String[] args) {

        //____________________________________________
        //Aufgabe a)
        //____________________________________________
        int eingangZwei;
        int inputEins;
        int inputZwei;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Geben Sie ihre Reichweite ein: ");
        int reichWeite = scanner.nextInt();
        int[] eingangEins = new int[reichWeite];
        System.out.println("\n");
        //Puffer leeren
        scanner.nextLine();


        System.out.println("InputZwei: ");
        inputZwei = scanner.nextInt();

        for (int i = 0; i < eingangEins.length; i++) {

            if (i % 2 == 0) {
                eingangEins[i] = eingangEins[i] + inputZwei;
                System.out.println("\n Wert: " + eingangEins[i] + "\n");
                continue;
            } else {
                eingangEins[i] = eingangEins[i] - inputZwei;
                System.out.println("\n Wert: " + eingangEins[i] + "\n");
                continue;
            }


        }

        //____________________________________________
        //Aufgabe b)
        //____________________________________________
        int[] f = new int[50];
        for (int i = 0; i <= f.length - 1; i++) {
            if (i <= 25) {
                f[i] = 17;
            } else if (i < 50 && i > 25) {
                f[i] = 0;
            }
            System.out.println(f[i]);
        }

        //____________________________________________
        //Aufgabe c)
        //____________________________________________
        for (int i = 0; i <= 2; i++) {


            if (i % 2 == 0) {
                f[i] = f[i] + 2;
            } else {
                f[i] = f[i] - 2;
            }

            System.out.println(f[i]);
        }


    }
}

