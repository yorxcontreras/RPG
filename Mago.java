import java.util.Arrays;

public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome, 
              5, 7, 18, 
              70, 150, 
              "Regeneração de Mana", 
              Arrays.asList(CajadoArcano.class, AdagaSombria.class));
        System.out.println(this.nome + " (Mago) criado. Passiva: " + this.habilidadePassiva + ".");
    }
    
    // A passiva é implementada no método processarEfeitos da classe Personagem.
}