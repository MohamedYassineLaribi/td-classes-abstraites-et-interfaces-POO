package Editeur_de_texte;

import java.util.*;

public class Texte {
    private ArrayList<StringBuilder> lignes;

    public Texte(String contenu) {
        lignes = new ArrayList<>();
        for (String ligne : contenu.split("\n")) {
            lignes.add(new StringBuilder(ligne));
        }
    }

    public char getChar(Position p) {
        return lignes.get(p.getLigne()-1).charAt(p.getColonne());
    }

    public String getLigne(int n) {
        return lignes.get(n-1).toString();
    }

    public String getSubText(Position begin, Position end) {
        StringBuilder sb = new StringBuilder();

        for(int i = begin.getLigne(); i <= end.getLigne(); i++) {
            StringBuilder ligne = lignes.get(i-1);

            int debut = (i == begin.getLigne()) ? begin.getColonne() : 0;
            int fin = (i == end.getLigne()) ? end.getColonne() : ligne.length();

            sb.append(ligne.substring(debut, fin));

            if (i < end.getLigne()) sb.append("\n");
        }
        return sb.toString();
    }

    public String cutSubText(Position begin, Position end) {
        String text = getSubText(begin,end);
        deleteSubText(begin,end);
        return text;
    }

    private void deleteSubText(Position begin, Position end) {
        for(int i = begin.getLigne(); i <= end.getLigne(); i++) {
            StringBuilder ligne = lignes.get(i-1);

            int debut = (i == begin.getLigne()) ? begin.getColonne() : 0;
            int fin = (i == end.getLigne()) ? end.getColonne() : ligne.length();

            ligne.delete(debut, fin);
        }
    }

    public void insertSubText(Position where, String text) {
        StringBuilder ligne = lignes.get(where.getLigne()-1);
        ligne.insert(where.getColonne(), text);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for(StringBuilder l : lignes) sb.append(l).append("\n");
        return sb.toString();
    }
}
