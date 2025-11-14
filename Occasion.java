package Garage_Auto;

public class Occasion extends Voiture {
	private int nbKms;
	private int age;
	
	
	
	public Occasion(String n, double p,int nbk,int a) {
		super(n,p);
		nbKms=nbk;
		age=a;
	}

	public double getPrix() {
	    double prixBase = super.prix;
	    int kmsNormaux = 20000 * age;
	    
	    int ecart = nbKms - kmsNormaux; 
	    return prixBase - (ecart * 0.05);
	}


	public int getNbKms() {
		return nbKms;
	}

	public int getAge() {
		return age;
	}
	public String toString() {
		return super.getNumero()+"  Nb  de km :"+nbKms+"  ancienneté : "+age+"  Prix de vente :"+this.getPrix();
	}

}
