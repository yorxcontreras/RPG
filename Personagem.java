import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Personagem {
    
    // Atributos de Estado
    protected String nome;
    protected int forca;
    protected int destreza;
    protected int inteligencia;
    protected int vidaMax;
    protected int vida;
    protected int manaMax;
    protected int mana;
    protected boolean estaVivo;
    protected String habilidadePassiva;
    protected List<Class<? extends ArmaEstrategia>> armasPermitidas;
    protected List<StatusEffect> efeitosAtivos;
    
    // Referência à Estratégia (Arma)
    protected ArmaEstrategia armaEquipada;
    protected Random random = new Random();

    public Personagem(String nome, int forca, int destreza, int inteligencia, int vidaMax, int manaMax, String passiva, List<Class<? extends ArmaEstrategia>> armasPermitidas) {
        this.nome = nome;
        this.forca = forca;
        this.destreza = destreza;
        this.inteligencia = inteligencia;
        this.vidaMax = vidaMax;
        this.vida = vidaMax;
        this.manaMax = manaMax;
        this.mana = manaMax;
        this.habilidadePassiva = passiva;
        this.armasPermitidas = armasPermitidas;
        this.efeitosAtivos = new ArrayList<>();
        this.estaVivo = true;
    }

    // Método principal que DELEGA a ação para a estratégia (arma)
    public void atacar(List<Personagem> alvos) {
        if (!this.estaVivo) {
            System.out.println(this.nome + " está nocauteado e não pode atacar.");
            return;
        }
        
        // Verifica se está atordoado antes de atacar
        for (StatusEffect efeito : efeitosAtivos) {
            if (efeito instanceof Atordoado) {
                // A lógica de pular turno é feita em processarEfeitos, mas garantimos aqui que não ataca
                return;
            }
        }
        
        if (this.armaEquipada != null) {
            this.armaEquipada.atacar(this, alvos);
        } else {
            System.out.println("    " + this.nome + " não tem arma equipada e usa um soco, causando 5 de dano.");
            alvos.get(0).receberDano(5, estaVivo);
        }
    }
    
    // --- Lógica de Combate ---
    
    public void receberDano(int dano, boolean ignorarPassiva) {
        if (!this.estaVivo) return;

        int danoRecebido = dano;
        
        if (!ignorarPassiva) {
            // Habilidade Passiva (Esquiva)
            if (habilidadePassiva.equals("Esquiva") && random.nextDouble() < 0.25) {
                System.out.println("    [PASSIVA] " + this.nome + " usou Esquiva e evitou o ataque!");
                return;
            }
            // Habilidade Passiva (Pele Dura)
            if (habilidadePassiva.equals("Pele Dura")) {
                danoRecebido = (int) (dano * 0.8);
                System.out.println("    [PASSIVA] " + this.nome + " usou Pele Dura. Dano reduzido de " + dano + " para " + danoRecebido + ".");
            }
        }

        this.vida -= danoRecebido;
        if (this.vida <= 0) {
            this.vida = 0;
            this.estaVivo = false;
            System.out.println("    *** " + this.nome + " foi nocauteado! ***");
        } else {
            System.out.println("    " + this.nome + " recebeu " + danoRecebido + " de dano. Vida restante: " + this.vida);
        }
    }
    
    public boolean consumirMana(int custo) {
        if (this.mana >= custo) {
            this.mana -= custo;
            System.out.println("    - Mana utilizada: " + custo + ". Mana restante: " + this.mana);
            return true;
        } else {
            System.out.println("    - ERRO: " + this.nome + " não tem mana suficiente (" + this.mana + "/" + custo + ") para usar a " + this.armaEquipada.getNome() + "!");
            return false;
        }
    }
    
    // --- Lógica de Efeitos e Gerenciamento ---

    public boolean processarEfeitos() {
        // Habilidade Passiva (Regeneração de Mana) - Mago
        if (habilidadePassiva.equals("Regeneração de Mana")) {
            this.mana = Math.min(this.manaMax, this.mana + 10);
            System.out.println("    [PASSIVA] " + this.nome + " regenerou +10 mana. Mana atual: " + this.mana + ".");
        }
        
        List<StatusEffect> efeitosNovos = new ArrayList<>();
        boolean turnoPulado = false;
        
        for (int i = 0; i < efeitosAtivos.size(); i++) {
            StatusEffect efeito = efeitosAtivos.get(i);
            if (efeito.getDuracao() > 0) {
                // Aplica o efeito antes de reduzir a duração
                if (efeito.efeitoPorTurno(this)) {
                    turnoPulado = true;
                }
                
                efeito.decrementarDuracao();
                if (efeito.getDuracao() > 0) {
                    efeitosNovos.add(efeito);
                } else {
                    efeito.removerEfeito(this);
                }
            }
        }
        this.efeitosAtivos = efeitosNovos;
        return turnoPulado;
    }

    public void adicionarEfeito(StatusEffect novoEfeito) {
        for (StatusEffect efeito : efeitosAtivos) {
            if (efeito.getClass().equals(novoEfeito.getClass())) {
                efeito.duracao = novoEfeito.duracao; // Reseta a duração
                System.out.println("    [EFEITO] Duração de " + efeito.getNome() + " resetada em " + this.nome + ".");
                return;
            }
        }
        this.efeitosAtivos.add(novoEfeito);
        novoEfeito.aplicarEfeito(this);
    }

    public boolean equiparArma(ArmaEstrategia novaArma) {
        // Verifica se o tipo de arma é permitido
        boolean permitido = false;
        for (Class<? extends ArmaEstrategia> classeArma : armasPermitidas) {
            if (classeArma.isInstance(novaArma)) {
                permitido = true;
                break;
            }
        }
        if (!permitido) {
            System.out.println("[ERRO] " + this.nome + " não pode usar " + novaArma.getNome() + ".");
            return false;
        }
        
        // Verifica requisitos de atributo
        if (!novaArma.verificarRequisito(this)) {
            System.out.println("[ERRO] " + this.nome + " não atende aos requisitos de " + novaArma.getNome() + ".");
            return false;
        }
            
        this.armaEquipada = novaArma;
        System.out.println("[EQUIP] " + this.nome + " equipou " + novaArma.getNome() + ".");
        return true;
    }
    
    // --- Getters ---
    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public int getMana() { return mana; }
    public int getForca() { return forca; }
    public int getDestreza() { return destreza; }
    public int getInteligencia() { return inteligencia; }
    public boolean estaVivo() { return estaVivo; }
    public List<StatusEffect> getEfeitosAtivos() { return efeitosAtivos; }
}