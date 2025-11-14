package Editeur_de_texte;

public class Position {
    private int ligne;
    private int colonne;

    public Position(int ligne, int colonne) {
        if (ligne <= 0) throw new IllegalArgumentException("Ligne doit être > 0");
        if (colonne < 0) throw new IllegalArgumentException("Colonne doit être >= 0");
        this.ligne = ligne;
        this.colonne = colonne;
    }

    public int getLigne() { return ligne; }
    public int getColonne() { return colonne; }

    public void setLigne(int ligne) {
        if (ligne <= 0) throw new IllegalArgumentException("Ligne doit être > 0");
        this.ligne = ligne;
    }

    public void setColonne(int colonne) {
        if (colonne < 0) throw new IllegalArgumentException("Colonne doit être >= 0");
        this.colonne = colonne;
    }

    public String toString() {
        return "("+ligne+","+colonne+")";
    }
}

