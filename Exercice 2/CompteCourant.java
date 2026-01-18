public class CompteCourant extends CompteBancaire{
    double decouvert;

    public CompteCourant(long numeroCompte, double solde, String nomTitulaire, double decouvert) {
        super(numeroCompte, solde, nomTitulaire);
        this.decouvert = decouvert;
    }

    @Override
    public void retirer(double montant) throws FondsInsuffisantsException {
        if(montant > (this.solde + this.decouvert)){
            throw new FondsInsuffisantsException();
        }
        this.solde -= montant;
    }
}
