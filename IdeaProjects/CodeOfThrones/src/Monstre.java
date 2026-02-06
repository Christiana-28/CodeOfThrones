
public class Monstre extends Entitat {

    public Monstre(String nom, int nivell, int puntsVida) {
        super(nom, nivell, puntsVida);
    }

    @Override
    public void atacar() {

        System.out.println(getNom() + " attacks in a wild and savage way!");
    }

    public void rebreDany(int quantitat) {
        setPuntsVida(getPuntsVida() - quantitat);
        System.out.println(getNom() + " suffers " + quantitat + " damage.");
    }
}
