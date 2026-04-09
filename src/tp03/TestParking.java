package tp03;

public class TestParking {
    public static void main(String[] args) {

        // a. Tableau polymorphe
        Vehicule[] v = new Vehicule[4];

        // b. Initialisation
        v[0] = new Voiture("A123", "Toyota", 4);
        v[1] = new Voiture("B456", "Renault", 5);
        v[2] = new Moto("C789", "Yamaha", true);
        v[3] = new Camion("D012", "Volvo", 12.5);

        // c. Parcours + appel méthodes
        for (Vehicule veh : v) {
            veh.stationner();
            veh.afficher();
            System.out.println("------------------");
        }

        // d. Afficher uniquement les voitures
        System.out.println("=== Les voitures uniquement ===");
        for (Vehicule veh : v) {
            if (veh instanceof Voiture) {
                veh.afficher();
                System.out.println("------------------");
            }
        }

        // e. Downcasting
        Vehicule x = new Moto("11C22", "Yamaha", true);

        // ❌ Mauvais cast (erreur à l'exécution)
        // Voiture v1 = (Voiture) x;

        // ✔ Correction
        if (x instanceof Voiture) {
            @SuppressWarnings("unused")
			Voiture v1 = (Voiture) x;
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Erreur : impossible de caster Moto en Voiture");
        }
    }
}