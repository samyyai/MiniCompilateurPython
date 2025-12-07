public enum TokenType {
    // ===== MOTS-CLÉS PYTHON COMPLETS =====
    // Structure de contrôle
    IF,
    ELIF,
    ELSE,
    FOR,
    WHILE,
    BREAK,
    CONTINUE,
    PASS,
    RETURN,

    // Définition
    DEF,
    CLASS,
    LAMBDA,

    // Import
    IMPORT,
    FROM,
    AS,

    // Exception
    TRY,
    EXCEPT,
    FINALLY,
    RAISE,
    ASSERT,

    // Contexte
    WITH,
    ASYNC,
    AWAIT,

    // Logique
    AND,
    OR,
    NOT,
    IN,
    IS,
    NONE,
    TRUE,
    FALSE,

    // Match/Case (ta partie)
    MATCH,
    CASE,
    UNDERSCORE,  // _

    // ===== MOTS-CLÉS PERSONNALISÉS (ton nom) =====
    SAMY,
    AINI,
    MOHAMED,

    // ===== IDENTIFIANTS ET LITTÉRAUX =====
    IDENTIFIER,
    NUMBER,
    STRING,

    // ===== OPÉRATEURS =====
    // Arithmétique
    PLUS,        // +
    MINUS,       // -
    MULTIPLY,    // *
    DIVIDE,      // /
    MODULO,      // %
    POWER,       // **
    FLOOR_DIV,   // //

    // Affectation
    EQUAL,       // =
    PLUS_EQUAL,  // +=
    MINUS_EQUAL, // -=
    MULTIPLY_EQUAL, // *=
    DIVIDE_EQUAL,   // /=

    // Comparaison
    EQUAL_EQUAL, // ==
    NOT_EQUAL,   // !=
    LESS,        // <
    GREATER,     // >
    LESS_EQUAL,  // <=
    GREATER_EQUAL, // >=

    // Logique
    AND_OP,      // and
    OR_OP,       // or
    NOT_OP,      // not

    // ===== DÉLIMITEURS =====
    LPAREN,      // (
    RPAREN,      // )
    LBRACKET,    // [
    RBRACKET,    // ]
    LBRACE,      // {
    RBRACE,      // }
    COLON,       // :
    COMMA,       // ,
    DOT,         // .
    SEMICOLON,   // ;

    // ===== SPÉCIAL PYTHON =====
    NEWLINE,     // \n
    INDENT,      // augmentation d'indentation
    DEDENT,      // diminution d'indentation
    COMMENT,     // # ...

    // ===== FIN =====
    EOF,         // End Of File

    // ===== ERREUR =====
    ERROR
}