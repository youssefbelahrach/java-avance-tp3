public class NombreNegatifException extends Exception{
    private int valeur;

    //public NombreNegatifException() {}
    public NombreNegatifException(int val) {
        this.valeur = val;
    }
    public void consulterErreur(){
        System.out.println("Erreur : Nombre négatif = " + this.valeur);
    }
}
