package Editeur_de_texte;

public class Insere extends Avance {
    private char ch;

    public Insere(char ch) {
        this.ch = ch;
    }

    @Override
    public void doMod(Position p, Curseur c, Texte t) {
        t.insertSubText(p, ""+ch);
        super.doMod(p,c,t); // avance le curseur
    }
}

