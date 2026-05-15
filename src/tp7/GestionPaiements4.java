package tp7;
public class GestionPaiements4 {
	 public static double lireTransaction(double[] tab, int index) {
	        // L'accès peut lancer ArrayIndexOutOfBoundsException ou NullPointerException
	        return tab[index];
	    }
	    
	    // 13. Gestion avec plusieurs blocs catch
	    public static void main(String[] args) {
	        
	        // Test avec tableau valide
	        double[] transactions = {100.0, 250.0, 300.0, 150.0};
	        
	        try {
	            double valeur = lireTransaction(transactions, 2);
	            System.out.println("Transaction lue : " + valeur);
	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Erreur : Index hors limites - L'indice demandé n'existe pas dans le tableau");
	        } catch (NullPointerException e) {
	            System.out.println("Erreur : Tableau non initialisé - La référence est nulle");
	        }
	        
	        // Test index invalide
	        try {
	            double valeur = lireTransaction(transactions, 10);
	            System.out.println("Transaction lue : " + valeur);
	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Erreur : Index hors limites - L'indice demandé n'existe pas dans le tableau");
	        } catch (NullPointerException e) {
	            System.out.println("Erreur : Tableau non initialisé - La référence est nulle");
	        }
	        
	        // Test tableau null
	        double[] tableauNull = null;
	        try {
	            double valeur = lireTransaction(tableauNull, 0);
	            System.out.println("Transaction lue : " + valeur);
	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Erreur : Index hors limites - L'indice demandé n'existe pas dans le tableau");
	        } catch (NullPointerException e) {
	            System.out.println("Erreur : Tableau non initialisé - La référence est nulle");
	        }
	    }
}
