public class Espada extends Item {

    private static final int DANO_PADRAO = 10;

    public Espada() {
        this("Espada", DANO_PADRAO);
    }

    // Opcional: permite criar espadas com nome/dano próprios (ex.: forjadas pelo Ferreiro)
    public Espada(String nome, int dano) {
        super(nome, "Espada de ferro: bônus de " + Math.max(0, dano) + ".", TIPO_ARMA, 0, dano);
    }
}
