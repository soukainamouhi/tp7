package tp7;

public class GestionPaiements {
	    public static double effectuerPaiement(double montant, double solde) 
	            throws IllegalArgumentException {
	        
	        if (montant <= 0) {
	            throw new IllegalArgumentException("Erreur métier : Le montant doit être supérieur à zéro");
	        }
	        
	        if (montant > solde) {
	            throw new IllegalArgumentException("Erreur métier : Solde insuffisant");
	        }
	        
	        return solde - montant;
	    }
	    
	    
	    public static void main(String[] args) {
	        
	        // Test 1: Paiement valide
	        try {
	            double nouveauSolde = effectuerPaiement(50, 100);
	            System.out.println("Paiement réussi. Nouveau solde : " + nouveauSolde);
	        } catch (IllegalArgumentException e) {
	            System.out.println("Erreur : " + e.getMessage());
	        } finally {
	            System.out.println("Fin de la transaction");
	        }
	        
	        // Test 2: Montant négatif
	        try {
	            double nouveauSolde = effectuerPaiement(-10, 100);
	            System.out.println("Paiement réussi. Nouveau solde : " + nouveauSolde);
	        } catch (IllegalArgumentException e) {
	            System.out.println("Erreur : " + e.getMessage());
	        } finally {
	            System.out.println("Fin de la transaction");
	        }
	        
	        // Test 3: Solde insuffisant
	        try {
	            double nouveauSolde = effectuerPaiement(150, 100);
	            System.out.println("Paiement réussi. Nouveau solde : " + nouveauSolde);
	        } catch (IllegalArgumentException e) {
	            System.out.println("Erreur : " + e.getMessage());
	        } finally {
	            System.out.println("Fin de la transaction");
	        }
	    }
	}

