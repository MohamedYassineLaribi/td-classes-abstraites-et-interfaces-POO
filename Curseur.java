package Editeur_de_texte;

public class Curseur {
    private Position position;

    public Curseur(Position p) {
        this.position = p;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position p) {
        this.position = p;
    }

    public String toString() {
        return "Curseur en : " + position;
    }
}
