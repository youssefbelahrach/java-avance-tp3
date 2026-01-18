public class CompteEpargne extends CompteBancaire{
    double interet;

    public CompteEpargne(long numeroCompte, double solde, String nomTitulaire, double interet) {
        super(numeroCompte, solde, nomTitulaire);
        this.interet = interet;
    }
    public void genererInteret(){
        this.solde += (this.interet/100) * this.solde;
    }

}
