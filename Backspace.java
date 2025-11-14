package Editeur_de_texte;

public class Backspace extends Recule {
    @Override
    public void doMod(Position p, Curseur c, Texte t) {
        super.doMod(p,c,t); // recule d'abord
        // puis supprime le caractère à la position actuelle
        Position next = new Position(p.getLigne(), p.getColonne()+1);
        t.cutSubText(p, next);
    }
}
