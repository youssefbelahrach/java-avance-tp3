import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        List<CompteBancaire> comptes = new ArrayList<CompteBancaire>();
        comptes.add(new CompteCourant(111222333, 5000, "Salim", 5000));
        comptes.add(new CompteEpargne(222333444, 25000, "Karim",10));
        comptes.add(new CompteCourant(111222555, 100000, "Ahlam", 10000));
        comptes.add(new CompteCourant(111222666, 200000, "Said", 10000));

        //Affichage initial des comptes
        for(CompteBancaire compte : comptes) {
            compte.affichageSolde();
        }
        System.out.println("------------------------------------------------------");

        //Opérations sur les comptes
            try {
                comptes.get(0).deposer(10000);
                comptes.get(0).retirer(4000);

                comptes.get(0).transferer(comptes.get(2), 15000);

                ((CompteEpargne) comptes.get(1)).genererInteret();

            } catch (FondsInsuffisantsException | CompteInexistantException e) {
                System.out.println("Erreur: " + e.getMessage());
            }

            //Suppression de compte
            comptes.remove(3);

            //Affichage des comptes après opérations
            System.out.println("-----------------------------------------------------");
            for(CompteBancaire compte : comptes) {
                compte.affichageSolde();
            }
    }
}