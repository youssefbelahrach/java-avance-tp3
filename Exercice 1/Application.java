public class Application {
    public static void main(String[] args) {

        try {
            EntierNaturel test = new EntierNaturel(-10);
        }catch (NombreNegatifException e) {
            e.consulterErreur();
        }

        try {
            EntierNaturel nombre = new EntierNaturel(1);
            nombre.decrementer();
            nombre.decrementer();
            System.out.println(nombre.getVal());

        } catch (NombreNegatifException e) {
            e.consulterErreur();
        }
    }
}
