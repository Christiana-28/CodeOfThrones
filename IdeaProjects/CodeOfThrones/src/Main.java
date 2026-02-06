import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Entitat> personatges = new ArrayList<>();
        personatges.add(new Guerrer("Aragorn", 1, 100, 50, Raresa.LLEGENDARI));
        personatges.add(new Mag("Gandalf", 1, 80, 150));
        personatges.add(new Monstre("Llop", 1, 60));

        System.out.println("--- THE BATTLE BEGINS ---");
        for (Entitat e : personatges) {
            e.atacar();

            if (e instanceof Atac) {
                ((Atac) e).llançarAtac();
            }
        }

        System.out.println("\n--- TESTING HEALTH PROTECTION ---");
        personatges.get(0).setPuntsVida(-500); // Try to cheat!
        System.out.println(personatges.get(0).getNom() + " health is now: " + personatges.get(0).getPuntsVida());
    }
}