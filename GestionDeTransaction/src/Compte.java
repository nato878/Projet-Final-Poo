public class Compte {
   private String titulaire;
    private  String adresseCourriel;
    private  double solde;
    Pays pays;
    public Compte(String titulaire, String adresseCourriel, double solde, Pays pays) {
        this.titulaire =titulaire;
        this.adresseCourriel = adresseCourriel;
        this.solde =solde;
        this.pays = pays;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }

    public String getAdresseCourriel() {
        return adresseCourriel;
    }

    public void setAdresseCourriel(String adresseCourriel) {
        this.adresseCourriel = adresseCourriel;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public Pays getPays() {
        return pays;
    }

    public void setPays(Pays pays) {
        this.pays = pays;
    }
}
