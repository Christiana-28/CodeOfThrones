// Phase 1: Inheritance (Llinatge)
public class Monstre extends Entitat {

    // The Constructor
    public Monstre(String nom, int nivell, int puntsVida) {
        // Monsters use the standard attributes from the base class
        super(nom, nivell, puntsVida);
    }

    // Phase 1: Implementing the abstract method
    @Override
    public void atacar() {
        // The instructions require a "wild" (salvatge) attack message
        System.out.println(getNom() + " attacks in a wild and savage way!");
    }

    // Phase 2: Implementation of rebreDany
    public void rebreDany(int quantitat) {
        // Monsters take direct damage as they have no armor logic mentioned
        setPuntsVida(getPuntsVida() - quantitat);
        System.out.println(getNom() + " suffers " + quantitat + " damage.");
    }
}
