import java.util.Arrays;

public class Arqueiro extends Personagem {
    public Arqueiro(String nome) {
        super(nome, 
              8, 15, 7, 
              90, 80, 
              "Esquiva", 
              Arrays.asList(ArcoElfico.class, AdagaSombria.class, ChicoteVenenoso.class));
        System.out.println(this.nome + " (Arqueiro) criado. Passiva: " + this.habilidadePassiva + ".");
    }
}