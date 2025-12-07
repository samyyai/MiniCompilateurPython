

# 1 CORRECT:
match x: case 1: print("un")

# 2 CORRECT:
match nom: case Samy: print("c'est moi!")

# 3 CORRECT:
match valeur: case 1: print("un") case 2: print("deux")

# 4 ERREUR LEXICALE:
match x @ y: case 3: print("erreur lexicale")

# 5 ERREUR SYNTAXIQUE:
match x case 4: print("erreur syntaxique")
