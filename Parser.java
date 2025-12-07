import java.util.ArrayList;
import java.util.List;

public class Parser {
    private Lexer lexer;
    private Token currentToken;
    private List<String> errors;

    public Parser(Lexer lexer) {
        this.lexer = lexer;
        this.currentToken = lexer.nextToken();
        this.errors = new ArrayList<>();
    }

    // methodes

    private void avancer() {
        if (currentToken.type != TokenType.EOF) {
            currentToken = lexer.nextToken();
        }
    }



    public boolean analyser() {
        errors.clear();

        //  verifier match expression :
        if (!verifierMatch()) {
            return false;
        }

        // verifier au moins un case
        if (!verifierCases()) {
            errors.add("ERREUR: Au moins un 'case' attendu");
            return false;
        }

        // verifier que on est bien dans la fin
        if (currentToken.type != TokenType.EOF) {
            errors.add("ERREUR: Caractères en trop à la fin: '" + currentToken.value + "'");
        }

        return errors.isEmpty();
    }

    private boolean verifierMatch() {
        // match
        if (currentToken.type != TokenType.MATCH) {
            errors.add("ERREUR: Le programme doit commencer par 'match'");
            return false;
        }
        avancer();

        // expression
        if (!verifierExpressionMatch()) {
            errors.add("ERREUR: Expression attendue après 'match'");
            return false;
        }

        // :
        if (currentToken.type != TokenType.COLON) {
            errors.add("ERREUR: ':' attendu après l'expression");
            return false;
        }
        avancer();

        return true;
    }

    private boolean verifierExpressionMatch() {
        // il accepte  identifiant, nombre ou '(' expression ')'
        if (currentToken.type == TokenType.IDENTIFIER ||
                currentToken.type == TokenType.NUMBER ||
                currentToken.type == TokenType.SAMY ||
                currentToken.type == TokenType.AINI ||
                currentToken.type == TokenType.MOHAMED) {
            avancer();
            return true;
        } else if (currentToken.type == TokenType.LPAREN) {
            avancer();


            if (!verifierExpressionMatch()) {
                errors.add("ERREUR: Expression attendue entre parenthèses");
                return false;
            }

            // opérateur + -
            if (currentToken.type == TokenType.PLUS || currentToken.type == TokenType.MINUS) {
                avancer();
                if (!verifierExpressionMatch()) {
                    errors.add("ERREUR: Expression attendue après l'opérateur");
                    return false;
                }
            }

            if (currentToken.type != TokenType.RPAREN) {
                errors.add("ERREUR: ')' attendu");
                return false;
            }
            avancer();
            return true;
        }
        return false;
    }

    private boolean verifierCases() {
        // on doit avoir au moins un cas
        if (currentToken.type != TokenType.CASE) {
            return false;
        }

        // tq on a des cases
        while (currentToken.type == TokenType.CASE) {
            if (!verifierUnCase()) {
                return false;
            }
        }

        return true;
    }

    private boolean verifierUnCase() {

        avancer();

        // pattern
        if (!(currentToken.type == TokenType.NUMBER ||
                currentToken.type == TokenType.STRING ||
                currentToken.type == TokenType.IDENTIFIER ||
                currentToken.type == TokenType.SAMY ||
                currentToken.type == TokenType.AINI ||
                currentToken.type == TokenType.MOHAMED ||
                currentToken.type == TokenType.UNDERSCORE)) {
            errors.add("ERREUR: Pattern attendu après 'case'");
            return false;
        }
        avancer();

        // :
        if (currentToken.type != TokenType.COLON) {
            errors.add("ERREUR: ':' attendu après le pattern");
            return false;
        }
        avancer();

        // instruction
        if (!verifierInstruction()) {
            errors.add("ERREUR: Instruction attendue après ':'");
            return false;
        }

        return true;
    }

    private boolean verifierInstruction() {

        if (currentToken.type == TokenType.IDENTIFIER &&
                currentToken.value.equals("print")) {
            avancer();

            if (currentToken.type != TokenType.LPAREN) {
                errors.add("ERREUR: '(' attendu après print");
                return false;
            }
            avancer();

            // argument de print
            if (!(currentToken.type == TokenType.STRING ||
                    currentToken.type == TokenType.NUMBER ||
                    currentToken.type == TokenType.IDENTIFIER ||
                    currentToken.type == TokenType.SAMY ||
                    currentToken.type == TokenType.AINI ||
                    currentToken.type == TokenType.MOHAMED)) {
                errors.add("ERREUR: Argument attendu dans print()");
                return false;
            }
            avancer();

            if (currentToken.type != TokenType.RPAREN) {
                errors.add("ERREUR: ')' attendu après l'argument");
                return false;
            }
            avancer();
        }

        else if (currentToken.type == TokenType.IDENTIFIER ||
                currentToken.type == TokenType.SAMY ||
                currentToken.type == TokenType.AINI ||
                currentToken.type == TokenType.MOHAMED) {
            avancer();
        }

        else if (currentToken.type == TokenType.NUMBER) {
            avancer();
        }
        else {
            return false;
        }

        return true;
    }



    public List<String> getErreurs() {
        return errors;
    }

    public void afficherErreurs() {
        if (errors.isEmpty()) {
            System.out.println("✅ Syntaxe CORRECTE");
        } else {
            System.out.println("❌ ERREURS syntaxiques :");
            for (int i = 0; i < errors.size(); i++) {
                System.out.println("  " + (i+1) + ". " + errors.get(i));
            }
        }
    }
}