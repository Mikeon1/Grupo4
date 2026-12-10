public class Teste {

    public static void main(String[] args) {
        Protagonista heroi = new Protagonista("Hugo", 100, 15, 5, 0.1);
        Inventario inv = heroi.getInventario();

        System.out.println("=== Poção de vida ===");
        PocaoVida pocao = new PocaoVida();
        pocao.mostrarInformacoes();
        System.out.println("Está esgotada? " + pocao.acabou());            // false
        inv.adicionarItem(pocao);
        heroi.perderVida(50);
        System.out.println("Vida antes: " + heroi.getVida());              // 50
        inv.usarItem("Poção de Vida", heroi);
        System.out.println("Vida depois: " + heroi.getVida());             // 70
        System.out.println("Está esgotada? " + pocao.acabou());            // true
        System.out.println("Ainda no inventário? " + (inv.buscarItem("Poção de Vida") != null)); // false

        System.out.println("\n=== Poção com vida cheia (não deve consumir) ===");
        heroi.setVida(heroi.getVidamaxima());
        PocaoVida pocao2 = new PocaoVida();
        inv.adicionarItem(pocao2);
        inv.usarItem("Poção de Vida", heroi);
        System.out.println("Quantidade restante: " + pocao2.getQuantidade()); // 1

        System.out.println("\n=== Empilhamento ===");
        inv.adicionarItem(new PocaoVida());
        System.out.println("Quantidade de Poção de Vida: " + inv.quantidadeDe("Poção de Vida")); // 2

        System.out.println("\n=== Espada ===");
        Espada espada = new Espada();
        espada.mostrarInformacoes();
        System.out.println("Nome: " + espada.getNome());
        inv.adicionarItem(espada);
        System.out.println("Dano antes: " + heroi.calcularDanoTotal());     // 15
        inv.usarItem("Espada", heroi);
        System.out.println("Dano depois: " + heroi.calcularDanoTotal());    // 25
        System.out.println("Espada ainda no inventário? " + (inv.buscarItem("Espada") != null)); // false (consumida)

        System.out.println("\n=== Armadura ===");
        ArmaduraBasica armadura = new ArmaduraBasica();
        armadura.mostrarInformacoes();
        inv.adicionarItem(armadura);
        inv.usarItem("Armadura Básica", heroi); // ainda não suportado: avisa que não pode ser usada

        System.out.println("\n=== Alteração de quantidade ===");
        pocao2.aumentarQuantidade(-5); // ignorado
        System.out.println("Quantidade após -5: " + pocao2.getQuantidade());
        pocao2.aumentarQuantidade(3);
        System.out.println("Quantidade após +3: " + pocao2.getQuantidade());

        System.out.println("\n=== Moedas ===");
        System.out.println("Saldo inicial: " + inv.getSaldoMoedas());       // 100
        System.out.println("Gastar 40: " + inv.gastarMoedas(40));           // true
        System.out.println("Gastar 1000: " + inv.gastarMoedas(1000));       // false
        inv.adicionarItem(new Moedas(50));                                  // saldo vira 110
        System.out.println("Saldo final: " + inv.getSaldoMoedas());         // 110

        System.out.println();
        inv.mostrarInventario();
    }
}
