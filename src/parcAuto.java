public class parcAuto {
    public static void main(String[] args) {

        Voiture voi1 = new Voiture ("Peugeot", "208", 2022, 48000);
        Voiture voi2 = new Voiture("Renault", "Clio", 2020, 80000);

        //utilisation des instances pour éviter les erreurs
        System.out.println(voi1.afficherInfos());
        System.out.println(voi2.afficherInfos());
        System.out.println(voi2.demarrer());
        System.out.println("La révision de la clio est dans: " + voi2.faireReviser() +" km.");
        System.out.println(voi2.afficherInfos());
    
    }
        public static class Voiture{
            protected String marque;
            protected String modele;
            protected int annee;
            protected int kilometrage;
       
            //constructeur inefficace
       //public Voiture(){}

       //constructeur efficace de mes voiture
        public Voiture(String marque, String modele, int annee, int kilometrage) {
            this.marque = marque;
            this.modele = modele;
            this.annee = annee;
            this.kilometrage = kilometrage;
        }


//les infos collectées lors de la création de l'objet
           protected String afficherInfos(){
            return "marque: " + marque +", Modèle: " + modele + ", Année: " + annee +", Kilométrage: " + kilometrage +" km";
           }

// L'état de fonctionnement du véhicule commence par son démarrage
           protected boolean  demarrer(){
            return true;
           }
//les révision se font tous les 15 000 km
            protected int faireReviser(){
                int prochainEntretien = (15000 - (kilometrage % 15000));
               return prochainEntretien;
            }
        }
    
}
