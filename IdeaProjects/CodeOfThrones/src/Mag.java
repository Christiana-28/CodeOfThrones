// Phase 1: Inheritance (Llinatge)
public class Mag extends Entitat {

    // Phase 2: Encapsulation (Private attribute)
    private int mana;

    public Mag(String nom, int nivell, int puntsVida, int mana) {

        super(nom, nivell, puntsVida);
        this.mana = mana;
    }

    // Phase 1: Implementing the mandatory attack method
    @Override
    public void atacar() {

        System.out.println(getNom() + " casts a powerful spell! Remaining mana: " + mana);
    }

    // Phase 2: Method to handle damage
    public void rebreDany(int quantitat) {
        // Mages don't have resistance, so they take full damage
        int novaVida = getPuntsVida() - quantitat;
        setPuntsVida(novaVida);
        System.out.println(getNom() + " took " + quantitat + " damage.");
    }
}


