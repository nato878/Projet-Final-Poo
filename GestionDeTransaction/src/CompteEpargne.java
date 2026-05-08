public class CompteEpargne extends  Compte {
    double tauxInteret;
    public CompteEpargne(String titulaire, String adresseCourriel, double solde,double tauxInteret, Pays pays) {
        super(titulaire, adresseCourriel, solde, pays);
        this.tauxInteret =  tauxInteret;
    }


}
