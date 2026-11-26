package financeiro;
import java.time.LocalDate;

public class Transacao {
    private String descricao;
    private double valor;
    private String tipo; 
    private String categoria;
    private LocalDate data;

    public Transacao(String descricao, double valor, String tipo, String categoria) {
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo.toUpperCase();
        this.categoria = categoria;
        this.data = LocalDate.now(); 
    }

    
    public Transacao(String descricao, double valor, String tipo, String categoria, LocalDate data) {
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo;
        this.categoria = categoria;
        this.data = data;
    }

    public String getDescricao() { return descricao; }
    public double getValor() { return valor; }
    public String getTipo() { return tipo; }
    public String getCategoria() { return categoria; }
    public LocalDate getData() { return data; }

    
    public String paraLinhaCsv() {
        return data + ";" + tipo + ";" + categoria + ";" + descricao + ";" + valor;
    }

    @Override
    public String toString() {
        String sinal = tipo.equals("RECEITA") ? "+" : "-";
        return String.format("[%s] %-12s | %-15s | %s R$ %.2f", 
                data, categoria, descricao, sinal, valor);
    }
}
