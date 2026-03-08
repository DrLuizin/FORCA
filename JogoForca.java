import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class JogoForca {

    private static final int MAX_ERROS = 6;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean jogarNovamente = true;

        while (jogarNovamente) {
            jogar(scanner);
            System.out.print("\nDeseja jogar novamente? (S/N): ");
            String resposta = scanner.nextLine().trim().toUpperCase();
            jogarNovamente = resposta.equals("S");
        }

        System.out.println("Obrigado por jogar!");
        scanner.close();
    }

    private static void jogar(Scanner scanner) {
        String palavra = obterPalavra().toUpperCase();
        char[] letrasDescobertas = new char[palavra.length()];
        for (int i = 0; i < letrasDescobertas.length; i++) {
            letrasDescobertas[i] = '_';
        }

        Set<Character> letrasTentadas = new HashSet<>();
        int erros = 0;

        while (erros < MAX_ERROS) {
            limparTela();
            System.out.println("=== JOGO DA FORCA ===");
            System.out.println(exibirForca(erros));
            System.out.print("Palavra: ");
            for (char c : letrasDescobertas) {
                System.out.print(c + " ");
            }
            System.out.println("\nLetras tentadas: " + letrasTentadas);
            System.out.println("Chances restantes: " + (MAX_ERROS - erros));

            if (isPalavraCompleta(letrasDescobertas)) {
                System.out.println("\nPARABÉNS! Você venceu! A palavra era: " + palavra);
                return;
            }

            System.out.print("\nDigite uma letra: ");
            String entrada = scanner.nextLine().trim().toUpperCase();

            if (entrada.isEmpty() || entrada.length() > 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Entrada inválida. Digite apenas uma letra.");
                esperar(scanner);
                continue;
            }

            char tentativa = entrada.charAt(0);

            if (letrasTentadas.contains(tentativa)) {
                System.out.println("Você já tentou a letra '" + tentativa + "'.");
                esperar(scanner);
                continue;
            }

            letrasTentadas.add(tentativa);

            if (palavra.indexOf(tentativa) >= 0) {
                for (int i = 0; i < palavra.length(); i++) {
                    if (palavra.charAt(i) == tentativa) {
                        letrasDescobertas[i] = tentativa;
                    }
                }
            } else {
                erros++;
                System.out.println("Que pena! A letra '" + tentativa + "' não está na palavra.");
                esperar(scanner);
            }
        }

        limparTela();
        System.out.println("=== GAME OVER ===");
        System.out.println(exibirForca(erros));
        System.out.println("Você perdeu!");
        System.out.println("A palavra secreta era: " + palavra);
    }

    private static String obterPalavra() {
        List<String> palavras = new ArrayList<>();
        try {
            File file = new File("palavras.txt");
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                palavras.add(reader.nextLine().trim());
            }
            reader.close();
        } catch (FileNotFoundException e) {
            return "JAVA";
        }

        if (palavras.isEmpty()) return "JAVA";
        return palavras.get(new Random().nextInt(palavras.size()));
    }

    private static String exibirForca(int erros) {
        String[] estagios = {
            "\n  ------\n  |    |\n  |\n  |\n  |\n  |\n---------",
            "\n  ------\n  |    |\n  |    O\n  |\n  |\n  |\n---------",
            "\n  ------\n  |    |\n  |    O\n  |    |\n  |\n  |\n---------",
            "\n  ------\n  |    |\n  |    O\n  |   /|\n  |\n  |\n---------",
            "\n  ------\n  |    |\n  |    O\n  |   /|\\\n  |\n  |\n---------",
            "\n  ------\n  |    |\n  |    O\n  |   /|\\\n  |   /\n  |\n---------",
            "\n  ------\n  |    |\n  |    O\n  |   /|\\\n  |   / \\\n  |\n---------"
        };
        return estagios[erros];
    }

    private static boolean isPalavraCompleta(char[] letras) {
        for (char c : letras) {
            if (c == '_') return false;
        }
        return true;
    }

    private static void limparTela() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception ignored) {}
    }

    private static void esperar(Scanner scanner) {
        System.out.println("Pressione Enter para continuar...");
        scanner.nextLine();
    }
}
