import java.util.List;

public class ChicoteVenenoso extends ArmaBase {
    public ChicoteVenenoso() {
        super("Chicote Venenoso", 9, 12, "Destreza", 10);
    }

    // Classe interna para o novo efeito de Veneno
    private class Veneno extends StatusEffect {
        private final int danoAdicional = 3;

        public Veneno() {
            super(4, "Veneno");
        }

        @Override
        public boolean efeitoPorTurno(Personagem alvo) {
            alvo.receberDano(danoAdicional, true);
            System.out.println("    [DANO EFEITO] " + alvo.getNome() + " sofre " + danoAdicional + " de dano de Veneno. Dura: " + (this.duracao - 1) + "t.");
            return false;
        }
    }

    @Override
    public boolean atacar(Personagem atacante, List<Personagem> alvos) {
        if (!atacante.consumirMana(custoMana)) return false;

        Personagem alvo = alvos.get(0);
        int dano = calcularDanoBase(atacante);

        System.out.println("    " + atacante.getNome() + " usa o " + this.nome + " em " + alvo.getNome() + ", causando " + dano + " de dano base.");
        alvo.receberDano(dano,false);

        // Efeito Especial: Envenenamento
        alvo.adicionarEfeito(new Veneno());
        return true;
    }
}