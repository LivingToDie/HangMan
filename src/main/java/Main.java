import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        while (true) {
            System.out.println("(Н) - Начать новую игру или (В) - выйти из приложения");
            char select = readInput();
            if (select == 'н') {
                Game.start();
            } else if (select == 'в') {
                scanner.close();
                System.exit(0);
            } else {
                System.out.println("Введите (Н) для начала новой игры или (В) для выхода");
            }
        }
    }

    static char readInput() {
        return scanner.nextLine().toLowerCase().charAt(0);
    }

}
