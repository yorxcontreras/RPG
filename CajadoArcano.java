import java.util.List;

public class CajadoArcano extends ArmaBase {
    public CajadoArcano() {
        super("Cajado Arcano", 8, 25, "Inteligencia", 12);
    }

    @Override
    public boolean atacar(Personagem atacante, List<Personagem> alvos) {
        if (!atacante.consumirMana(custoMana)) return false;

        Personagem alvo = alvos.get(0);
        int dano = calcularDanoBase(atacante);

        System.out.println("    " + atacante.getNome() + " lança Bola de Fogo do " + this.nome + ", causando " + dano + " de dano base.");
        alvo.receberDano(dano,false);

        // Efeito Especial: Bola de Fogo (Queimadura)
        alvo.adicionarEfeito(new Queimadura());
        return true;
    }
}