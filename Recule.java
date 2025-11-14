package Editeur_de_texte;

public class Recule implements Modification {
    @Override
    public void doMod(Position p, Curseur c, Texte t) {
        int ligne = p.getLigne();
        int col = p.getColonne();

        if (col > 0) {
            p.setColonne(col - 1);
        } else {
            // reculer à la fin de la ligne précédente
            p.setLigne(ligne - 1);
            String prev = t.getLigne(ligne - 1);
            p.setColonne(prev.length());
        }
    }
}
