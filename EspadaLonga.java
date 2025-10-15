import java.util.List;

public class EspadaLonga extends ArmaBase {
    public EspadaLonga() {
        super("Espada Longa", 15, 0, "Forca", 10);
    }

    @Override
    public boolean atacar(Personagem atacante, List<Personagem> alvos) {
        if (!atacante.consumirMana(custoMana)) return false;

        Personagem alvo = alvos.get(0);
        int dano = calcularDanoBase(atacante);

        System.out.println("    " + atacante.getNome() + " ataca " + alvo.getNome() + " com a " + this.nome + ", causando " + dano + " de dano base.");
        alvo.receberDano(dano, false);

        // Efeito Especial: Corte Profundo (Sangramento)
        if (random.nextDouble() < 0.30) {
            alvo.adicionarEfeito(new Sangramento());
        }
        return true;
    }
}