import java.util.ArrayList;
import java.util.List;

public class Inventario {

    public static final int SALDO_INICIAL_PADRAO = 100;

    private final List<Item> itens = new ArrayList<>();
    private int saldoMoedas;

    // O Protagonista chama new Inventario(): mantido, com o mesmo saldo de antes (100).
    public Inventario() {
        this(SALDO_INICIAL_PADRAO);
    }

    public Inventario(int saldoInicial) {
        this.saldoMoedas = Math.max(0, saldoInicial);
    }

    /**
     * Adiciona um item. Itens idênticos empilham (soma a quantidade) e o objeto
     * recebido não entra na lista: use buscarItem() para pegar a instância real.
     * Um item Moedas vira saldo.
     */
    public void adicionarItem(Item item) {
        if (item == null || item.acabou()) {
            return;
        }
        if (item instanceof Moedas) {
            receberMoedas(((Moedas) item).getQuantidadeMoedas());
            return;
        }
        if (itens.contains(item)) {
            System.out.println(item.getNome() + " já está no inventário.");
            return;
        }
        for (Item existente : itens) {
            if (existente.mesmoTipoDe(item)) {
                existente.aumentarQuantidade(item.getQuantidade());
                System.out.println(item.getNome() + " foi adicionado ao inventário! (total: "
                        + existente.getQuantidade() + ")");
                return;
            }
        }
        itens.add(item);
        System.out.println(item.getNome() + " foi adicionado ao inventário!");
    }

    // Antes era void; agora informa se removeu (compatível com quem ignorava o retorno)
    public boolean removerItem(Item item) {
        if (itens.remove(item)) {
            System.out.println(item.getNome() + " foi removido do inventário.");
            return true;
        }
        System.out.println("Item não encontrado no inventário.");
        return false;
    }

    /** Primeiro item com esse nome (ignora maiúsculas/minúsculas), ou null. */
    public Item buscarItem(String nome) {
        if (nome == null) {
            return null;
        }
        for (Item item : itens) {
            if (item.getNome().equalsIgnoreCase(nome)) {
                return item;
            }
        }
        return null;
    }

    public int quantidadeDe(String nome) {
        int total = 0;
        for (Item item : itens) {
            if (item.getNome().equalsIgnoreCase(nome)) {
                total += item.getQuantidade();
            }
        }
        return total;
    }

    /** Usa um item pelo nome e o remove da lista quando a quantidade chega a zero. */
    public boolean usarItem(String nome, Protagonista protagonista) {
        Item item = buscarItem(nome);
        if (item == null) {
            System.out.println("Item não encontrado no inventário.");
            return false;
        }
        boolean usou = item.usar(protagonista);
        if (item.acabou()) {
            itens.remove(item);
        }
        return usou;
    }

    public void mostrarInventario() {
        System.out.println(" ITENS NO INVENTÁRIO ");
        System.out.println("Moedas: " + saldoMoedas);
        if (itens.isEmpty()) {
            System.out.println("O inventário está vazio.");
            return;
        }
        for (Item item : itens) {
            item.mostrarInformacoes();
            System.out.println("--------------------");
        }
    }

    public List<Item> getItens() {
        return List.copyOf(itens);
    }

    public int getSaldoMoedas() {
        return saldoMoedas;
    }

    public void receberMoedas(int valor) {
        if (valor > 0) {
            saldoMoedas += valor;
            System.out.println("Você recebeu " + valor + " moedas. Saldo atual: " + saldoMoedas);
        }
    }

    /** Retorna true se o pagamento foi feito (antes era void). */
    public boolean gastarMoedas(int valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para gasto.");
            return false;
        }
        if (saldoMoedas < valor) {
            System.out.println("Moedas insuficientes.");
            return false;
        }
        saldoMoedas -= valor;
        System.out.println("Compra realizada. Restam " + saldoMoedas + " moedas.");
        return true;
    }
}
