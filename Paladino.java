import java.util.Arrays;

public class Paladino extends Personagem {
    public Paladino(String nome) {
        super(nome, 
              12, 8, 12, // Atributos Híbridos
              110, 80, 
              "Aura de Proteção", // Nova Passiva
              Arrays.asList(EspadaLonga.class, CajadoArcano.class, ChicoteVenenoso.class));
        System.out.println(this.nome + " (Paladino) criado (Híbrido). Passiva: " + this.habilidadePassiva + ".");
    }
    
    // poderia adicionar uma lógica única aqui para a "Aura de Proteção"
}