import java.util.List;

public class ArcoElfico extends ArmaBase {
    public ArcoElfico() {
        super("Arco Élfico", 12, 15, "Destreza", 8);
    }

    @Override
    public boolean atacar(Personagem atacante, List<Personagem> alvos) {
        if (!atacante.consumirMana(custoMana)) return false;

        System.out.println("    " + atacante.getNome() + " usa Chuva de Flechas do " + this.nome + " (Ataque em Área)!");
        int dano = calcularDanoBase(atacante);
        
        // Ataque em Área
        for (Personagem alvo : alvos) {
            int danoArea = (int) (dano * 0.8); 
            System.out.println("    - " + alvo.getNome() + " recebe " + danoArea + " de dano de área.");
            alvo.receberDano(danoArea, false);
        }
        return true;
    }
}