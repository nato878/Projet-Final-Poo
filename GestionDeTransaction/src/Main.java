//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.


    // Création des classes principales

    Pays pays = new Pays("canada", "CAd", 0.03);
    Compte compte =  new Compte("nathan", "a@gmail", 7000.00, pays);
    CompteEpargne compteEpargne = new CompteEpargne("nathan", "a@gmail", 7000.00,0.002, pays);
    CompteCheque compteCheque = new CompteCheque("canada", "CAd", 0.03,03, pays);
    Personne personne = new Personne(compteCheque,compteEpargne,"receveur",210.23);

   // Création de l'interface

    personne.affiche();

}
