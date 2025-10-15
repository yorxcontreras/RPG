public class Atordoado extends StatusEffect {
    public Atordoado() {
        super(1, "Atordoado");
    }

    @Override
    public boolean efeitoPorTurno(Personagem alvo) {
        System.out.println("    [PERDE TURNO] " + alvo.getNome() + " está Atordoado e perdeu seu turno!");
        return true; // Sinaliza que o turno deve ser pulado
    }
}