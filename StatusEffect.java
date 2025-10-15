public abstract class StatusEffect {
    protected int duracao;
    protected String nome;

    public StatusEffect(int duracao, String nome) {
        this.duracao = duracao;
        this.nome = nome;
    }

    public void aplicarEfeito(Personagem alvo) {
        System.out.println("    [EFEITO] " + alvo.getNome() + " foi afetado por " + this.nome + "!");
    }

    /**
     * Lógica executada a cada turno.
     * @param alvo O personagem afetado.
     * @return true se o turno do personagem deve ser pulado (ex: Atordoado).
     */
    public boolean efeitoPorTurno(Personagem alvo) {
        return false;
    }

    public void removerEfeito(Personagem alvo) {
        System.out.println("    [EFEITO] " + alvo.getNome() + " não está mais " + this.nome + "!");
    }

    public int getDuracao() {
        return duracao;
    }

    public void decrementarDuracao() {
        this.duracao--;
    }

    public String getNome() {
        return nome;
    }
}