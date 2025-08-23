import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        while (true) {
            System.out.print("(Н) - Начать новую игру или (В) - выйти из приложения ");
            char select = readInput();
            if (select == 'н') {
                Game.start();
            } else if (select == 'в') {
                scanner.close();
                System.exit(0);
            } else {
                System.out.print("Введите (Н) для начала новой игры или (В) для выхода ");
            }
        }
    }

    static char readInput() {
        char first = ' ';
        do {
            String line = scanner.nextLine();
            if (!line.isEmpty())
                first = line.toLowerCase().charAt(0);
            else
                System.out.println("invalid input");
        } while (!Character.isLetter(first));
        return first;
    }

}
