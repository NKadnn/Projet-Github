import java.util.Scanner;

public class Calculatrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Calculatrice : tape par exemple 5 * 3 (ou q pour quitter)");

        while (true) {
            System.out.print("> ");
            if (!sc.hasNextLine()) break;
            String ligne = sc.nextLine().trim();
            if (ligne.equalsIgnoreCase("q")) break;

            String[] parties = ligne.split("\\s+");
            if (parties.length != 3) {
                System.out.println("Format attendu : nombre opérateur nombre");
                continue;
            }

            try {
                double a = Double.parseDouble(parties[0]);
                double b = Double.parseDouble(parties[2]);

                switch (parties[1]) {
                    case "+": System.out.println(a + b); break;
                    case "-": System.out.println(a - b); break;
                    case "*": System.out.println(a * b); break;
                    case "/":
                        if (b == 0) System.out.println("Division par zero impossible");
                        else System.out.println(a / b);
                        break;
                    case "%":
                        if (b == 0) System.out.println("Modulo par zéro impossible");
                        else System.out.println(a % b);
                        break;
                    case "^":
    System.out.println(Math.pow(a, b));
    break;
                    default: System.out.println("Opérateur inconnu (+ - * / % ^)");
                }
            } catch (NumberFormatException e) {
                System.out.println("Nombre invalide");
            }
        }
        System.out.println("Au revoir !");
        sc.close();
    }
}
