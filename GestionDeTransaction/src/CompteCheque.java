public class CompteCheque extends Compte{
    double fraisDeTransfere;
    public CompteCheque(String titulaire, String adresseCourriel, double solde,double fraisDeTransfere, Pays pays) {
        super(titulaire, adresseCourriel, solde, pays);
        this.fraisDeTransfere = fraisDeTransfere;
    }
}
