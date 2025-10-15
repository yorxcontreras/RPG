import java.util.Arrays;

public class Guerreiro extends Personagem {
    public Guerreiro(String nome) {
        super(nome, 
              15, 8, 5, 
              120, 50, 
              "Pele Dura", 
              Arrays.asList(EspadaLonga.class, MachadoGuerra.class, ChicoteVenenoso.class));
        System.out.println(this.nome + " (Guerreiro) criado. Passiva: " + this.habilidadePassiva + ".");
    }
}