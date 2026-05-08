public class Personne {
    CompteCheque compteCheque;
    CompteEpargne compteEpargne;
    String destinataire;
    double montant ;

    public Personne(CompteCheque compteCheque, CompteEpargne compteEpargne, String destinataire, double montant)
    {
        this.compteCheque =compteCheque;
        this.compteEpargne = compteEpargne;
        this.destinataire = destinataire;
        this.montant =montant;
    }
    void  affiche(){
        System.out.println(compteCheque.getSolde());
    }
}
