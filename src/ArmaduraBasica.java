public class ArmaduraBasica extends Item {

    private static final int DEFESA = 15;

    public ArmaduraBasica() {
        // Antes a defesa era enviada no campo de cura (valorCura = 15). Agora a cura é 0
        // e a defesa fica guardada na própria armadura, disponível em getDefesa().
        super("Armadura Básica", "Aumenta a defesa em " + DEFESA + ".", TIPO_ARMADURA, 0, 0);
    }

    public int getDefesa() {
        return DEFESA;
    }
}
