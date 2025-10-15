import java.util.List;

public class MachadoGuerra extends ArmaBase {
    public MachadoGuerra() {
        super("Machado de Guerra", 18, 5, "Forca", 15);
    }

    @Override
    public boolean atacar(Personagem atacante, List<Personagem> alvos) {
        if (!atacante.consumirMana(custoMana)) return false;

        Personagem alvo = alvos.get(0);
        int dano = calcularDanoBase(atacante);

        System.out.println("    " + atacante.getNome() + " usa Golpe Esmagador com o " + this.nome + ", causando " + dano + " de dano base.");
        alvo.receberDano(dano,false);

        // Efeito Especial: Golpe Esmagador (Atordoado)
        if (random.nextDouble() < 0.25) {
            alvo.adicionarEfeito(new Atordoado());
        }
        return true;
    }
}