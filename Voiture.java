package Garage_Auto;

public abstract class Voiture {
	private String numero;
	protected double prix;
	
	
	public Voiture(String n,double p) {
		numero=n;
		prix=p;
	}


	public String getNumero() {
		return numero;
	}
	public abstract double getPrix();
	public abstract String toString();


}
