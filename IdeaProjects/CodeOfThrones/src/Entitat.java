public abstract class Entitat {
    private String nom;
    private int nivell;
    private int puntsVida;

    public Entitat(String nom, int nivell, int puntsVida) {
        this.nom = nom;
        this.nivell = nivell;
        this.puntsVida = puntsVida;
    }
    public abstract void atacar();
    public void setNivell(int n) {
        if (n == this.nivell + 1) { // Phase 2: Logic
            this.nivell = n;
        }
    }

    public void setPuntsVida(int v) {
        if (v <= 0) { // Phase 2: Death logic
            this.puntsVida = 0;
        } else {
            this.puntsVida = v;
        }
    }

    public String getNom() {
        return nom;
}

    public int getPuntsVida() {
        return this.puntsVida;
    }
}

