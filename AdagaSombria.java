import java.util.List;

public class AdagaSombria extends ArmaBase {
    public AdagaSombria() {
        super("Adaga Sombria", 10, 10, "Destreza", 12);
    }

    @Override
    public boolean atacar(Personagem atacante, List<Personagem> alvos) {
        if (!atacante.consumirMana(custoMana)) return false;

        Personagem alvo = alvos.get(0);
        int dano = calcularDanoBase(atacante);
        
        // Efeito Especial: Ataque Furtivo (Dano triplo se Atordoado)
        boolean furtivo = false;
        for (StatusEffect efeito : alvo.getEfeitosAtivos()) {
            if (efeito instanceof Atordoado) {
                dano *= 3;
                furtivo = true;
                System.out.println("    [FURTIVO] Dano triplo ativado pois o alvo estava atordoado!");
                break;
            }
        }
            
        System.out.println("    " + atacante.getNome() + " ataca " + alvo.getNome() + " com a " + this.nome + ", causando " + dano + " de dano.");
        alvo.receberDano(dano,false);
        return true;
    }
}