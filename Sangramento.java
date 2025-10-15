public class Sangramento extends StatusEffect {
    private final int danoAdicional = 5;

    public Sangramento() {
        super(3, "Sangramento");
    }

    @Override
    public boolean efeitoPorTurno(Personagem alvo) {
        alvo.receberDano(danoAdicional, true); // Ignorar passiva para dano de efeito
        System.out.println("    [DANO EFEITO] " + alvo.getNome() + " sofre " + danoAdicional + " de dano de Sangramento. Dura: " + (this.duracao - 1) + "t.");
        return false;
    }
}