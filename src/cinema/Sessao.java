package cinema;

import java.time.LocalDateTime;

public class Sessao {
    private Filme filme;
    private Sala sala;
    private LocalDateTime horario;
    private int ingressosDisponiveis;

    public Sessao() {
    }

    public Sessao(Filme filme, Sala sala, LocalDateTime horario) {
        this.filme = filme;
        this.sala = sala;
        this.horario = horario;
        this.ingressosDisponiveis = sala.getCapacidade(); // Inicializa com a capacidade total da sala
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public void setHorario(LocalDateTime horario) {
        this.horario = horario;
    }

    public int getIngressosDisponiveis() {
        return ingressosDisponiveis;
    }

    public void setIngressosDisponiveis(int ingressosDisponiveis) {
        this.ingressosDisponiveis = ingressosDisponiveis;
    }

    public boolean isEncerrada() {
        return LocalDateTime.now().isAfter(horario);
    }

    public boolean venderIngresso() {
        if (ingressosDisponiveis > 0 && !isEncerrada()) {
            ingressosDisponiveis--;
            return true;
        }
        return false;
    }
}
