package Editeur_de_texte;

public class Test {
    public static void main(String[] args) {
        Texte t = new Texte("Bonjour\nMon ami");
        Curseur c = new Curseur(new Position(1,3));

        new Insere('X').doMod(c.getPosition(), c, t);
        new Avance().doMod(c.getPosition(), c, t);
        new Backspace().doMod(c.getPosition(), c, t);

        System.out.println(t);
        System.out.println(c);
    }
}

