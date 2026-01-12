import java.util.Scanner;

//Klasse Anlegen, beschreiben und lesen.

public class Main
{
    public static void main(String[] args)
    {
        int reifen;
        int preis=10;
        String marke;
        Scanner scanner = new Scanner(System.in);
        Auto bmw = new Auto();

        System.out.println("Geben sie eine Automarke ein: ");
        bmw.marke=scanner.nextLine();
        System.out.println("\n Geben sie eine Preis ein: ");
        bmw.preis=scanner.nextInt();
        System.out.println(bmw.marke +" kostet: "+ bmw.preis+ "Euro");



    }
}
