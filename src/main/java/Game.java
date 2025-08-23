import java.util.ArrayList;
import java.util.Random;

public class Game {
    static int wrongGuesses;
    private static final String filePath = "src\\main\\resources\\dictionary.txt";
    static Random random = new Random();
    static ArrayList<Character> wrongLetters;

    public static void start() {
        wrongGuesses = 0;
        wrongLetters = new ArrayList<>();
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

            System.out.println("Ошибок: " + wrongGuesses + "  Уже использованные буквы: " + wrongLetters);
            System.out.print("Введите букву: ");
            char guess = Main.readInput();

            if (word.indexOf(guess) >= 0 ) {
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

            } else if (wrongLetters.contains(guess)) {
                System.out.println("Вы уже вводили эту букву.");
            } else {
                wrongLetters.add(guess);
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


