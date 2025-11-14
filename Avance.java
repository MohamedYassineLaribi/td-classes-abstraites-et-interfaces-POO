package Editeur_de_texte;

public class Avance implements Modification {
    public void doMod(Position p, Curseur c, Texte t) {
        int ligne = p.getLigne();
        int col = p.getColonne();

        String ligneTexte = t.getLigne(ligne);

        if (col + 1 < ligneTexte.length()) {
            p.setColonne(col + 1);
        } else {
            // passage à la ligne suivante
            p.setLigne(ligne + 1);
            p.setColonne(0);
        }
    }
}

