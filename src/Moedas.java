/**
 * Pacote de moedas. Ao ser adicionado a um Inventario, vira saldo
 * (ver Inventario.adicionarItem).
 */
public class Moedas extends Item {

    private int quantidadeMoedas;

    public Moedas(int quantidadeMoedas) {
        super("Moedas", "Usadas para transações", TIPO_MOEDA, 0, 0);
        this.quantidadeMoedas = Math.max(0, quantidadeMoedas);
    }

    public int getQuantidadeMoedas() {
        return quantidadeMoedas;
    }

    public void setQuantidadeMoedas(int quantidadeMoedas) {
        this.quantidadeMoedas = Math.max(0, quantidadeMoedas);
    }
}
