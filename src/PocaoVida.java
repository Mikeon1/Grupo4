public class PocaoVida extends Item {

    private static final int CURA = 20;

    public PocaoVida() {
        super("Poção de Vida", "Recupera até " + CURA + " de vida.", TIPO_CURA, CURA, 0);
    }
}
