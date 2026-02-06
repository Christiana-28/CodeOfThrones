public class Mag extends Entitat {

    private int mana;

    public Mag(String nom, int nivell, int puntsVida, int mana) {
        super(nom, nivell, puntsVida);
        this.mana = mana;
    }

    @Override
    public void atacar() {

        System.out.println(getNom() + " casts a powerful spell! Remaining mana: " + mana);
    }

    public void rebreDany(int quantitat) {

        int novaVida = getPuntsVida() - quantitat;
        setPuntsVida(novaVida);
        System.out.println(getNom() + " took " + quantitat + " damage.");
    }
}


