package Garage_Auto;

public class Neuve extends Voiture {
	Option op[];
	public int taille=100;
	public int nbOptions=0;
	public Neuve(String n, double p) {
		super(n,p);
		op=new Option[taille];
		
	}

	public double getPrix() {
		 double px = super.prix;
		 for(int i=0;i<nbOptions;i++) {
			 px+=op[i].getPrix();
		 }
		return px;
	}
	public void addOption(Option o) {
		if(nbOptions<taille) {
			op[nbOptions]=o;
			nbOptions++;
		}else {
			System.out.println("Ajout impossible !!!");
		}
	}

	public String toString() {
		return super.getNumero()+"  Prix avec options : "+this.getPrix();
	}
	

}
