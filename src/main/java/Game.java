import java.util.ArrayList;
import java.util.Random;

public class Game {
    static int wrongGuesses = 0;
    private static final String filePath = "src\\main\\resources\\dictionary.txt";
    static Random random = new Random();

    public static void start() {
        ArrayList<String> words = DictionaryLoader.loadDictionary(filePath);
        String word = words.get(random.nextInt(words.size()));
        ArrayList<Character> wordState = new ArrayList<>();
        int size = word.length();
        for (int i = 0; i < size; i++) {
            wordState.add('_');
        }
        System.out.println("Попробуйте угадать слово: ");

        while (wrongGuesses < 6) {
            System.out.println(HangMan.getHangmanArt(wrongGuesses));
            for (char c : wordState) {
                System.out.print(" " + c);
            }
            System.out.println();

            System.out.print("Введите букву: ");
            char guess = Main.readInput();

            if (word.indexOf(guess) >= 0) {
                System.out.println("Есть такая буква!");
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess) {
                        wordState.set(i, guess);
                    }
                }

                if (!wordState.contains('_')) {
                    System.out.println(HangMan.getHangmanArt(wrongGuesses));
                    System.out.println("   Вы угадали!");
                    System.out.println("Слово было: " + word);
                    break;
                }

            } else {
                System.out.println("Нет такой буквы!");
                wrongGuesses++;
            }
        }

        if (wrongGuesses >= 6) {
            System.out.println(HangMan.getHangmanArt(wrongGuesses));
            System.out.println("   Вы проиграли!");
            System.out.println("Слово было: " + word);
        }

    }

}


