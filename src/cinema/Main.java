package cinema;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // 1. Criar um Cinema
        System.out.println("----------------------------------------------");

        Cinema meuCinema = new Cinema("CineMax", "Rua da Estibinita, 326");
        System.out.println("Cinema: " + meuCinema.getNome() + " em " + meuCinema.getEndereco());

        System.out.println("----------------------------------------------");
        System.out.println("---------------------SESSOES-------------------");
        // 2. Criar Salas
        Sala sala1 = new Sala(1, 100);
        Sala sala2 = new Sala(2, 75);
        meuCinema.adicionarSala(sala1);
        meuCinema.adicionarSala(sala2);
        System.out.println("Salas Do Cinema: Sala " + sala1.getNumero() + " (Capacidade: " + sala1.getCapacidade() + ") e Sala " + sala2.getNumero() + " (Capacidade: " + sala2.getCapacidade() + ")");

        // 3. Criar Filmes
        Filme filme1 = new Filme("Vingadores", 120);
        Filme filme2 = new Filme("Hora de Aventura", 90);
        meuCinema.adicionarFilme(filme1);
        meuCinema.adicionarFilme(filme2);
        System.out.println("Filmes Disponíveis: " + filme1.getTitulo() + " (" + filme1.getDuracaoEmMinutos() + " min) e " + filme2.getTitulo() + " (" + filme2.getDuracaoEmMinutos() + " min)");

        // 4. Criar Sessões
        LocalDateTime horarioSessao1 = LocalDateTime.now().plusHours(2);
        Sessao sessao1 = new Sessao(filme1, sala1, horarioSessao1);
        meuCinema.adicionarSessao(sessao1);
        System.out.println("Sessão 1: " + sessao1.getFilme().getTitulo() + " na Sala " + sessao1.getSala().getNumero() + " às " + sessao1.getHorario() + ". Ingressos disponíveis: " + sessao1.getIngressosDisponiveis());

        LocalDateTime horarioSessao2 = LocalDateTime.now().plusHours(4);
        Sessao sessao2 = new Sessao(filme2, sala2, horarioSessao2);
        meuCinema.adicionarSessao(sessao2);
        System.out.println("Sessão 2: " + sessao2.getFilme().getTitulo() + " na Sala " + sessao2.getSala().getNumero() + " às " + sessao2.getHorario() + ". Ingressos disponíveis: " + sessao2.getIngressosDisponiveis());

        System.out.println("-----------------------------------------------");

        // 5. Criar Clientes e Funcionários
        Cliente cliente1 = new Cliente("Joanete", "106.258.321-54");
        Cliente cliente2 = new Cliente("Pedro Bento", "594.654.213-52");
        Funcionario funcionario1 = new Funcionario("Henrique", "MATE1150");
        System.out.println("Clientes: " + cliente1.getNome() + " e " + cliente2.getNome());
        System.out.println("Funcionário: " + funcionario1.getNome());

        // 6. Vender Ingressos
        System.out.println("\n--- Venda de Ingressos ---");
        if (sessao1.venderIngresso()) {
            Ingresso ingresso1 = new Ingresso(sessao1, cliente1, Ingresso.TipoIngresso.INTEIRA, 35.00);
            System.out.println("Ingresso vendido para " + cliente1.getNome() + " para a sessão de " + sessao1.getFilme().getTitulo() + ". Tipo: " + ingresso1.getTipo() + ". Preço: R$ " + ingresso1.getPreco());
        } else {
            System.out.println("Não foi possível vender ingresso para a sessão de " + sessao1.getFilme().getTitulo());
        }

        if (sessao1.venderIngresso()) {
            Ingresso ingresso2 = new Ingresso(sessao1, cliente2, Ingresso.TipoIngresso.MEIA_ENTRADA, 17.50);
            System.out.println("Ingresso vendido para " + cliente2.getNome() + " para a sessão de " + sessao1.getFilme().getTitulo() + ". Tipo: " + ingresso2.getTipo() + ". Preço: R$ " + ingresso2.getPreco());
        } else {
            System.out.println("Não foi possível vender ingresso para a sessão de " + sessao1.getFilme().getTitulo());
        }

        System.out.println("Ingressos restantes para a sessão de " + sessao1.getFilme().getTitulo() + ": " + sessao1.getIngressosDisponiveis());

    }
}

