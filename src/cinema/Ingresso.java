package cinema;

public class Ingresso {
    public enum TipoIngresso {
    MEIA_ENTRADA,
    INTEIRA
}

    private Sessao sessao;
    private Cliente cliente;
    private TipoIngresso tipo;
    private double preco;

    public Ingresso() {
    }

    public Ingresso(Sessao sessao, Cliente cliente, TipoIngresso tipo, double preco) {
        this.sessao = sessao;
        this.cliente = cliente;
        this.tipo = tipo;
        this.preco = preco;
    }

    public Sessao getSessao() {
        return sessao;
    }

    public void setSessao(Sessao sessao) {
        this.sessao = sessao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public TipoIngresso getTipo() {
        return tipo;
    }

    public void setTipo(TipoIngresso tipo) {
        this.tipo = tipo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

}
