public class Queimadura extends StatusEffect {
    private final int danoAdicional = 10;

    public Queimadura() {
        super(2, "Queimadura");
    }

    @Override
    public boolean efeitoPorTurno(Personagem alvo) {
        alvo.receberDano(danoAdicional, true); // Ignorar passiva
        System.out.println("    [DANO EFEITO] " + alvo.getNome() + " sofre " + danoAdicional + " de dano de Queimadura. Dura: " + (this.duracao - 1) + "t.");
        return false;
    }
}