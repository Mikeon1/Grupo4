public class PocaoGrande extends Item {

    private static final int CURA = 50;

    public PocaoGrande() {
        super("Poção Grande", "Recupera até " + CURA + " de vida.", TIPO_CURA, CURA, 0);
    }
}
