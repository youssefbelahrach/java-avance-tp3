public class CompteBancaire {
    protected long numeroCompte;
    protected double solde;
    protected String nomTitulaire;

    public CompteBancaire(long numeroCompte, double solde, String nomTitulaire) {
        this.numeroCompte = numeroCompte;
        this.solde = solde;
        this.nomTitulaire = nomTitulaire;
    }

    public void deposer(double montant){
        if(montant > 0){
            this.solde += montant;
        }else{
            System.out.println("Montant invalide !");
        }
    }
    public void retirer(double montant) throws FondsInsuffisantsException {
        if(montant > this.solde){
            throw new FondsInsuffisantsException();
        }
        this.solde -= montant;
    }
    public void affichageSolde(){
        System.out.println("Compte N°: " + this.numeroCompte + " - Titulaire: " + this.nomTitulaire + " - Solde: " + this.solde + " DH");
    }
    public void transferer(CompteBancaire c1, double montant) throws FondsInsuffisantsException, CompteInexistantException {
        if (c1 != null){
            this.retirer(montant);
            c1.deposer(montant);
        }else{
            throw new CompteInexistantException();
        }
    }

}
