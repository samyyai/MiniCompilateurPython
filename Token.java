public class Token {
    public TokenType type;
    public String value;
    public int line;
    public int column;

    public Token(TokenType type, String value) {
        this.type = type;
        this.value = value;
        this.line = 0;
        this.column = 0;
    }

    public Token(TokenType type, String value, int line, int column) {
        this.type = type;
        this.value = value;
        this.line = line;
        this.column = column;
    }

    @Override
    public String toString() {
        return "L" + line + ":C" + column + " " + type + "('" + value + "')";
    }
}