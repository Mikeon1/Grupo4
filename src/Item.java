import static java.lang.Math.max;

public class Item {

    // Constantes para evitar erro de digitação nas strings de tipo
    public static final String TIPO_CURA = "CURA";
    public static final String TIPO_ARMA = "ARMA";
    public static final String TIPO_ARMADURA = "ARMADURA";
    public static final String TIPO_MOEDA = "MOEDA";

    private final String nome;
    private final String descricao;
    private final String tipo;
    private final int valorCura;
    private final int valorDano;
    private int quantidade;

    // Mesma assinatura de antes: as subclasses (PocaoVida, Espada...) continuam compilando.
    public Item(String nomeRecebido, String descricaoRecebida, String tipoRecebido, int curaRecebida, int danoRecebido) {
        if (nomeRecebido == null || nomeRecebido.isBlank()) {
            throw new IllegalArgumentException("O item precisa de um nome.");
        }
        this.nome = nomeRecebido;
        this.descricao = descricaoRecebida == null ? "" : descricaoRecebida;
        this.tipo = tipoRecebido == null ? "" : tipoRecebido;
        this.valorCura = max(0, curaRecebida);
        this.valorDano = max(0, danoRecebido);
        this.quantidade = 1;
    }

    public String getNome() {
        return nome;
    }

    public void mostrarInformacoes() {
        System.out.println("Item: " + nome);
        System.out.println("Descrição: " + descricao);
        System.out.println("Tipo: " + tipo);
        System.out.println("Quantidade: " + quantidade);
    }

    public void aumentarQuantidade(int valor) {
        if (valor > 0) {
            this.quantidade += valor;
        }
    }

    public void reduzirQuantidade(int valor) {
        if (valor > 0) {
            this.quantidade = max(0, this.quantidade - valor);
        }
    }

    public boolean acabou() {
        return quantidade <= 0;
    }

    /** Retorna true se o item foi de fato usado (antes era void; quem ignorava o retorno continua funcionando). */
    public boolean usar(Protagonista protagonista) {
        if (protagonista == null) {
            return false;
        }
        if (acabou()) {
            System.out.println("Este item acabou.");
            return false;
        }

        if (TIPO_CURA.equalsIgnoreCase(tipo)) {
            int vidaAntes = protagonista.getVida();
            int vidaDepois = protagonista.recuperarVida(valorCura);
            if (vidaDepois == vidaAntes) {
                System.out.println("A vida já está cheia.");
                return false;
            }
            quantidade--;
            System.out.println("Vida recuperada: " + (vidaDepois - vidaAntes));
            return true;
        } else if (TIPO_ARMA.equalsIgnoreCase(tipo)) {
            protagonista.equiparArma(valorDano);
            quantidade--;
            System.out.println("Arma equipada: " + nome);
            return true;
        } else {
            System.out.println("Esse item não pode ser usado agora.");
            return false;
        }
    }

    /** Itens idênticos podem ser empilhados no inventário. */
    public boolean mesmoTipoDe(Item outro) {
        return outro != null
                && nome.equalsIgnoreCase(outro.nome)
                && tipo.equalsIgnoreCase(outro.tipo)
                && valorCura == outro.valorCura
                && valorDano == outro.valorDano;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getTipo() {
        return tipo;
    }

    public int getValorCura() {
        return valorCura;
    }

    public int getValorDano() {
        return valorDano;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
