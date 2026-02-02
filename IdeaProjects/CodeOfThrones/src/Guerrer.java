public class Guerrer extends Entitat {
    private int resistencia;

    public Guerrer(String nom, int nivell, int puntsVida, int resistencia) {
        // This is the missing piece! It must be the FIRST line.
        super(nom, nivell, puntsVida);
        this.resistencia = resistencia;
    }

    @Override
    public void atacar() {
        System.out.println(getNom() + " attacks with physical strength! (Resistance: " + resistencia + ")");
    }

    public void rebreDany(int quantitat) {
        int danyFinal = quantitat - (resistencia / 2);
        if (danyFinal < 0) danyFinal = 0;

        setPuntsVida(getPuntsVida() - danyFinal);
        System.out.println(getNom() + " received " + danyFinal + " damage.");
    }
}