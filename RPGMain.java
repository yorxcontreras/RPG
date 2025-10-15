import java.util.Arrays;
import java.util.List;

public class RPGMain {
    public static void main(String[] args) {
        
        // 1. Criação dos Personagens
        Personagem guerreiroA = new Guerreiro("Aethelred");
        Personagem arqueiroB = new Arqueiro("Faelar");
        Personagem magoC = new Mago("Merlin");
        Personagem paladinoD = new Paladino("Tyrion"); // Personagem Híbrido

        // 2. Criação das Armas (Estratégias Concretas)
        ArmaEstrategia eLonga = new EspadaLonga();
        ArmaEstrategia aElfico = new ArcoElfico();
        ArmaEstrategia cArcano = new CajadoArcano();
        ArmaEstrategia mGuerra = new MachadoGuerra();
        ArmaEstrategia cVenenoso = new ChicoteVenenoso(); // Nova Arma

        // 3. Equipamento (Contexto recebendo a Estratégia)
        System.out.println("\n--- FASE DE EQUIPAMENTO ---");
        
        // Equipamento normal
        guerreiroA.equiparArma(eLonga);
        arqueiroB.equiparArma(aElfico);
        magoC.equiparArma(cArcano);
        paladinoD.equiparArma(cVenenoso);
        
        // Teste de Troca de Estratégia em Tempo de Execução
        guerreiroA.equiparArma(mGuerra); // Troca de Espada para Machado
        
        // Teste de Requisito NÃO atendido (Guerreiro tenta usar Cajado Arcano - Requisito de Inteligência 12)
        guerreiroA.equiparArma(cArcano); 

        // 4. Configuração da Batalha
        List<Personagem> grupo1 = Arrays.asList(guerreiroA, paladinoD);
        List<Personagem> grupo2 = Arrays.asList(arqueiroB, magoC);

        Batalha batalha = new Batalha(grupo1, grupo2);

        // 5. Iniciar Combate
        batalha.iniciarCombate();
    }
}