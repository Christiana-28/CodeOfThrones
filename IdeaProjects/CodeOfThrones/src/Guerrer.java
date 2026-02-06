public class Guerrer extends Entitat implements Atac {
    private int resistencia;
    private Raresa raresaEscut;

    public Guerrer(String nom, int nivell, int puntsVida, int resistencia, Raresa raresa) {
        super(nom, nivell, puntsVida);
        this.resistencia = resistencia;
        this.raresaEscut = raresa;
    }

    @Override
    public void llançarAtac() {
        System.out.println(getNom() + " performs a physical attack!");
    }

    @Override
    public void atacar() {
        System.out.println(getNom() + " attacks with physical strength! (Shield Rarity: " + raresaEscut + ")");
    }

    public void rebreDany(int quantitat) {
        int danyFinal = quantitat - (resistencia / 2);
        if (danyFinal < 0) danyFinal = 0;
        setPuntsVida(getPuntsVida() - danyFinal);
        System.out.println(getNom() + " received " + danyFinal + " damage.");
    }
}