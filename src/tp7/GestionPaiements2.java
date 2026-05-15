package tp7;
public class GestionPaiements2 {
	public static double lireMontant(String valeur) {
        try {
            // Conversion de la chaîne en nombre
            double montant = Double.parseDouble(valeur);
            
            // Vérification métier
            if (montant < 0) {
                throw new IllegalArgumentException("Le montant ne peut pas être négatif");
            }
            
            return montant;
            
        } catch (NumberFormatException e) {
            System.out.println("Erreur de format : '" + valeur + "' n'est pas un nombre valide");
            return 0.0; // Valeur par défaut
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur métier : " + e.getMessage());
            return 0.0; // Valeur par défaut
        }
    }
    
    public static void main(String[] args) {
        // Tests
        System.out.println("Test 1: " + lireMontant("150.50"));  // 150.5
        System.out.println("Test 2: " + lireMontant("abc"));     // 0.0 avec message d'erreur
        System.out.println("Test 3: " + lireMontant("-30"));     // 0.0 avec message d'erreur
    }
}
