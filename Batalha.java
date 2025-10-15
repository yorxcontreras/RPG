import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Batalha {
    private List<Personagem> grupo1;
    private List<Personagem> grupo2;
    private List<Personagem> todosPersonagens;
    private int turno;
    private Random random = new Random();

    public Batalha(List<Personagem> grupo1, List<Personagem> grupo2) {
        this.grupo1 = grupo1;
        this.grupo2 = grupo2;
        this.todosPersonagens = new ArrayList<>();
        this.todosPersonagens.addAll(grupo1);
        this.todosPersonagens.addAll(grupo2);
        this.turno = 0;
        System.out.println("\n--- INÍCIO DA BATALHA ---\n");
    }

    public void iniciarCombate() {
        while (!checarFimBatalha()) {
            if (gerenciarTurno()) {
                break; // Batalha terminou durante o turno
            }
        }
    }

    private boolean gerenciarTurno() {
        this.turno++;
        System.out.println("\n--- TURNO " + this.turno + " ---\n");
        
        // Ordem de turno: Todos os vivos, na ordem de inicialização
        List<Personagem> ordemTurno = new ArrayList<>();
        for (Personagem p : todosPersonagens) {
            if (p.estaVivo()) {
                ordemTurno.add(p);
            }
        }

        for (Personagem atacante : ordemTurno) {
            if (!atacante.estaVivo()) continue;

            System.out.println("\n[AÇÃO] É o turno de " + atacante.getNome() + " (" + atacante.getVida() + " HP, " + atacante.getMana() + " MP).");
            
            // 1. Processar Efeitos de Status (DoTs/CCs e Passivas de Mana)
            if (atacante.processarEfeitos()) {
                continue; // Pula o turno se estiver Atordoado
            }

            // 2. Definir Alvos e Atacar
            List<Personagem> inimigos;
            if (grupo1.contains(atacante)) {
                inimigos = getVivos(grupo2);
            } else {
                inimigos = getVivos(grupo1);
            }

            if (inimigos.isEmpty()) {
                continue; 
            }

            // Lógica de IA Simples: Escolhe um alvo aleatório
            Personagem alvoPrincipal = inimigos.get(random.nextInt(inimigos.size()));
            List<Personagem> alvos = new ArrayList<>();
            alvos.add(alvoPrincipal);
            
            // Se for ataque em área, passa todos os inimigos
            if (atacante.armaEquipada instanceof ArcoElfico) {
                alvos = inimigos; 
            }

            atacante.atacar(alvos);

            // 3. Checar Vitória/Derrota após cada ataque
            if (checarFimBatalha()) {
                return true;
            }
        }
        return false;
    }
    
    private List<Personagem> getVivos(List<Personagem> grupo) {
        List<Personagem> vivos = new ArrayList<>();
        for(Personagem p : grupo) {
            if (p.estaVivo()) {
                vivos.add(p);
            }
        }
        return vivos;
    }

    private boolean checarFimBatalha() {
        boolean g1Vivos = !getVivos(grupo1).isEmpty();
        boolean g2Vivos = !getVivos(grupo2).isEmpty();
        
        if (!g1Vivos) {
            System.out.println("\n*** BATALHA ENCERRADA: GRUPO 2 VENCEU! ***");
            return true;
        } else if (!g2Vivos) {
            System.out.println("\n*** BATALHA ENCERRADA: GRUPO 1 VENCEU! ***");
            return true;
        }
        
        return false;
    }
}