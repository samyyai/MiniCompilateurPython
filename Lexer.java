import java.util.Scanner;

public class Lexer {
    String code;
    int i = 0;
    int line = 1;
    int column = 1;

    public Lexer(String code) {
        this.code = code + "#";  // # comme EOF
        this.i = 0;
        this.line = 1;
        this.column = 1;
    }

    public Token nextToken() {
        // ignorer espaces et tabs
        while (code.charAt(i) == ' ' || code.charAt(i) == '\t') {
            i++;
            column++;
        }

        // end of file
        if (code.charAt(i) == '#') {
            return new Token(TokenType.EOF, "#", line, column);
        }

        char current = code.charAt(i);

        //  LETTRES -> mots-clés ou identifiants
        if (Character.isLetter(current) || current == '_') {
            String word = "";
            int startCol = column;

            while (Character.isLetterOrDigit(code.charAt(i)) || code.charAt(i) == '_') {
                word += code.charAt(i);
                i++;
                column++;
            }

            // mots-clés Python essentiels et match case
            switch (word) {

                case "match": return new Token(TokenType.MATCH, word, line, startCol);
                case "case": return new Token(TokenType.CASE, word, line, startCol);
                case "_": return new Token(TokenType.UNDERSCORE, word, line, startCol);


                case "Samy": return new Token(TokenType.SAMY, word, line, startCol);
                case "Aini": return new Token(TokenType.AINI, word, line, startCol);
                case "Mohamed": return new Token(TokenType.MOHAMED, word, line, startCol);


                case "if": return new Token(TokenType.IF, word, line, startCol);
                case "else": return new Token(TokenType.ELSE, word, line, startCol);
                case "for": return new Token(TokenType.FOR, word, line, startCol);
                case "while": return new Token(TokenType.WHILE, word, line, startCol);
                case "def": return new Token(TokenType.DEF, word, line, startCol);
                case "return": return new Token(TokenType.RETURN, word, line, startCol);
                case "print": return new Token(TokenType.IDENTIFIER, word, line, startCol);
                case "True": case "False": case "None":
                    return new Token(TokenType.IDENTIFIER, word, line, startCol);

                default: return new Token(TokenType.IDENTIFIER, word, line, startCol);
            }
        }

        // CHIFFRES -> nombres
        else if (Character.isDigit(current)) {
            String num = "";
            int startCol = column;

            while (Character.isDigit(code.charAt(i))) {
                num += code.charAt(i);
                i++;
                column++;
            }
            return new Token(TokenType.NUMBER, num, line, startCol);
        }

        //  CHAINES SIMPLES
        else if (current == '"' || current == '\'') {
            char quote = current;
            String str = "";
            int startCol = column;
            i++; column++;

            while (code.charAt(i) != quote) {
                str += code.charAt(i);
                i++;
                column++;
            }
            i++; column++;
            return new Token(TokenType.STRING, str, line, startCol);
        }

        // operateurs et delimiteur
        else if (current == '+') {
            i++; column++;
            return new Token(TokenType.PLUS, "+", line, column-1);
        }
        else if (current == '-') {
            i++; column++;
            return new Token(TokenType.MINUS, "-", line, column-1);
        }
        else if (current == '*') {
            i++; column++;
            return new Token(TokenType.MULTIPLY, "*", line, column-1);
        }
        else if (current == '/') {
            i++; column++;
            return new Token(TokenType.DIVIDE, "/", line, column-1);
        }

        // comparaisons
        else if (current == '=') {
            i++; column++;
            if (code.charAt(i) == '=') {
                i++; column++;
                return new Token(TokenType.EQUAL_EQUAL, "==", line, column-2);
            }
            return new Token(TokenType.EQUAL, "=", line, column-1);
        }
        else if (current == '!') {
            i++; column++;
            if (code.charAt(i) == '=') {
                i++; column++;
                return new Token(TokenType.NOT_EQUAL, "!=", line, column-2);
            }
            return new Token(TokenType.ERROR, "!", line, column-1);
        }
        else if (current == '<') {
            i++; column++;
            if (code.charAt(i) == '=') {
                i++; column++;
                return new Token(TokenType.LESS_EQUAL, "<=", line, column-2);
            }
            return new Token(TokenType.LESS, "<", line, column-1);
        }
        else if (current == '>') {
            i++; column++;
            if (code.charAt(i) == '=') {
                i++; column++;
                return new Token(TokenType.GREATER_EQUAL, ">=", line, column-2);
            }
            return new Token(TokenType.GREATER, ">", line, column-1);
        }

        // delimiteur
        else if (current == '(') {
            i++; column++;
            return new Token(TokenType.LPAREN, "(", line, column-1);
        }
        else if (current == ')') {
            i++; column++;
            return new Token(TokenType.RPAREN, ")", line, column-1);
        }
        else if (current == ':') {
            i++; column++;
            return new Token(TokenType.COLON, ":", line, column-1);
        }
        else if (current == ',') {
            i++; column++;
            return new Token(TokenType.COMMA, ",", line, column-1);
        }

        // nvl ligne
        else if (current == '\n') {
            i++;
            line++;
            column = 1;
            return new Token(TokenType.NEWLINE, "\\n", line-1, 0);
        }

        // comments a ignorer
        else if (current == '#') {
            int startCol = column;
            while (code.charAt(i) != '\n' && code.charAt(i) != '#') {
                i++;
                column++;
            }

            return nextToken();
        }

        // erreur
        else {
            i++; column++;
            return new Token(TokenType.ERROR, String.valueOf(current), line, column-1);
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("\n=== LEXER MINI-PYTHON ===");
            System.out.println("Entrez du code :");
            String input = sc.nextLine() + '#';

            Lexer lexer = new Lexer(input);

            System.out.println("\nTokens générés :");
            Token token;
            do {
                token = lexer.nextToken();
                if (token.type != TokenType.EOF) {
                    System.out.println(token);
                }
            } while (token.type != TokenType.EOF);

            System.out.println("=== FIN D'ANALYSE ===");
        }
    }
}