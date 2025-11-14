package Garage_Auto;

public class Option {
	private int numero;
	private String libelle;
	private double prix;
	static int n=1;
	
	
	public Option(String l,double p) {
		numero=n;
		n++;
		libelle=l;
		prix=p;
	}
	
	
	public int getNumero() {
		return numero;
	}

	public String getLibelle() {
		return libelle;
	}
	public double getPrix() {
		return prix;
	}
	
	public String toString() {
		return "Numero :"+numero+" Libelle:"+libelle+" Prix : "+this.getPrix();
	}
}
