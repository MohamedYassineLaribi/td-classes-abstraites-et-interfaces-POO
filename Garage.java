package Garage_Auto;



public class Garage {

    public static void trier(Voiture[] voitures) {
        for (int i = 0; i < voitures.length - 1; i++) {
            for (int j = 0; j < voitures.length - i - 1; j++) {
                if (voitures[j].getPrix() > voitures[j + 1].getPrix()) {
                    Voiture temp = voitures[j];
                    voitures[j] = voitures[j + 1];
                    voitures[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {

        Option[] options = {
                new Option( "Airbag", 800),
                new Option( "Toit ouvrant", 1300),
                new Option( "GPS", 600)
        };

        Voiture[] voitures = new Voiture[6];

        voitures[0] = new Occasion("9874IY94", 7000, 50000, 2);
        voitures[1] = new Occasion("1023AB22", 5500, 30000, 1);
        voitures[2] = new Occasion("4458TU88", 9000, 90000, 4);

        Neuve v1 = new Neuve("123AZE93", 10000);
        v1.addOption(options[0]);
        v1.addOption(options[1]);
        voitures[3] = v1;

        Neuve v2 = new Neuve("458TT99", 15000);
        v2.addOption(options[2]);
        voitures[4] = v2;

        Neuve v3 = new Neuve("995JK44", 18000);
        v3.addOption(options[1]);
        v3.addOption(options[2]);
        voitures[5] = v3;
        
        trier(voitures);

        System.out.println("Liste des véhicules triés par prix :\n");
        for (Voiture v : voitures) {
            System.out.println(v);
        }
    }
}
