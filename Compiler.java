import java.io.*;
import java.util.*;

public class Compiler {
    public static void main(String[] args) {

        System.out.println("-----------------------------");
        System.out.println("---MINI COMPILATEUR PYTHON---");
        System.out.println("-----------------------------\n");

        // si un argument est fourni, lire le fichier
        if (args.length > 0) {
            String nomFichier = args[0];
            compilerFichier(nomFichier);
        } else {
            // sinon, utiliser le fichier test par défaut
            compilerFichier("test.py");
        }
    }

    static void compilerFichier(String nomFichier) {
        System.out.println(" Fichier : " + nomFichier);
        System.out.println("=".repeat(60));

        try {
            //lire tout le fichier
            BufferedReader lecteur = new BufferedReader(new FileReader(nomFichier));
            String ligne;
            int numeroLigne = 1;

            while ((ligne = lecteur.readLine()) != null) {
                ligne = ligne.trim();

                // ignorer les lignes vides et commentaires
                if (ligne.isEmpty() || ligne.startsWith("#")) {
                    numeroLigne++;
                    continue;
                }

                System.out.println("\n" + "─".repeat(40));
                System.out.println("Ligne " + numeroLigne + " : " + ligne);
                System.out.println("─".repeat(40));

                // analyser cette ligne
                compilerLigne(ligne, numeroLigne);

                numeroLigne++;
            }

            lecteur.close();
            System.out.println("\n" + "=".repeat(60));
            System.out.println("✅ Analyse du fichier terminée !");

        } catch (FileNotFoundException e) {
            System.out.println("❌ Erreur : Fichier '" + nomFichier + "' non trouvé !");
            System.out.println("Créez un fichier 'test_program.py' avec du code Python.");
        } catch (IOException e) {
            System.out.println("❌ Erreur de lecture du fichier.");
        }
    }

    static void compilerLigne(String code, int ligneNum) {
        // Analyse lexicale
        System.out.println("Analyse lexicale :");
        Lexer lexer = new Lexer(code);
        List<String> erreursLexicales = new ArrayList<>();

        Token token;
        int tokenCount = 0;
        do {
            token = lexer.nextToken();
            if (token.type != TokenType.EOF) {
                tokenCount++;
                if (token.type == TokenType.ERROR) {
                    erreursLexicales.add("Caractère invalide : '" + token.value + "'");
                } else {
                    System.out.println("  " + token.type.toString().toLowerCase() +
                            " '" + token.value + "'");
                }
            }
        } while (token.type != TokenType.EOF);

        if (!erreursLexicales.isEmpty()) {
            System.out.println("Erreurs lexicales :");
            for (String err : erreursLexicales) {
                System.out.println("  • " + err);
            }
        }

        //  Analyse syntaxique
        System.out.println("\n Analyse syntaxique :");
        lexer = new Lexer(code); // Réinitialiser
        Parser parser = new Parser(lexer);
        boolean syntaxeOk = parser.analyser();

        if (syntaxeOk) {
            System.out.println("✅ Syntaxe CORRECTE");
        } else {
            System.out.println("❌ Erreurs syntaxiques :");
            for (String err : parser.getErreurs()) {
                System.out.println("  • Ligne " + ligneNum + " : " + err);
            }
        }

        System.out.println("Résumé : " + tokenCount + " tokens, " +
                erreursLexicales.size() + " erreurs lexicales, " +
                parser.getErreurs().size() + " erreurs syntaxiques");
    }
}