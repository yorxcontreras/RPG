import java.util.Random;

public abstract class ArmaBase implements ArmaEstrategia {
    protected String nome;
    protected int danoBase;
    protected int custoMana;
    protected String requisitoAtributo; // Ex: "Forca", "Destreza", "Inteligencia"
    protected int requisitoValor;
    protected Random random = new Random();

    public ArmaBase(String nome, int danoBase, int custoMana, String requisitoAtributo, int requisitoValor) {
        this.nome = nome;
        this.danoBase = danoBase;
        this.custoMana = custoMana;
        this.requisitoAtributo = requisitoAtributo;
        this.requisitoValor = requisitoValor;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public boolean verificarRequisito(Personagem portador) {
        int atributoPersonagem = 0;
        
        // Simplesmente para obter o valor do atributo, se a classe for bem definida
        switch (requisitoAtributo) {
            case "Forca": atributoPersonagem = portador.getForca(); break;
            case "Destreza": atributoPersonagem = portador.getDestreza(); break;
            case "Inteligencia": atributoPersonagem = portador.getInteligencia(); break;
        }
        
        return atributoPersonagem >= requisitoValor;
    }
    
    protected int calcularDanoBase(Personagem atacante) {
        // Dano aleatório/Crítico (1.0x a 1.5x)
        double modificadorDano = 1.0 + (random.nextDouble() * 0.5); // 0.0 a 0.5
        int dano = (int) (this.danoBase * modificadorDano);
        
        if (modificadorDano >= 1.49) {
            System.out.println("    [CRÍTICO] Acerto crítico!");
        }
        
        return dano;
    }
}