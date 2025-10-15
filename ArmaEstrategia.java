import java.util.List;

public interface ArmaEstrategia {
    
    /**
     * Define o método principal de ataque para a arma.
     * @param atacante O personagem que está usando a arma.
     * @param alvos A lista de personagens que podem ser atingidos.
     * @return true se o ataque foi executado (custo de mana pago), false caso contrário.
     */
    boolean atacar(Personagem atacante, List<Personagem> alvos);
    
    /**
     * Obtém o nome da arma.
     */
    String getNome();
    
    /**
     * Verifica se o personagem atende aos requisitos para usar a arma.
     */
    boolean verificarRequisito(Personagem portador);
}