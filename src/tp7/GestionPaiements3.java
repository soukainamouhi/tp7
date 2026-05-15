package tp7;
public class GestionPaiements3 {
	 // Version avec propagation (throws)
    public static double lireMontant(String valeur) 
            throws NumberFormatException, IllegalArgumentException {
        
        double montant = Double.parseDouble(valeur); // Peut lancer NumberFormatException
        
        if (montant < 0) {
            throw new IllegalArgumentException("Le montant ne peut pas être négatif");
        }
        
        return montant;
    }
    
    // 8. Gestion centralisée dans main
    public static void main(String[] args) {
        
        // Test avec propagation
        try {
            double montant = lireMontant("150.50");
            System.out.println("Montant valide : " + montant);
        } catch (NumberFormatException e) {
            System.out.println("Erreur de format : " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur métier : " + e.getMessage());
        }
        
        // Test avec erreur
        try {
            double montant = lireMontant("abc");
            System.out.println("Montant valide : " + montant);
        } catch (NumberFormatException e) {
            System.out.println("Erreur de format : " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur métier : " + e.getMessage());
        }
    }
}
