package financeiro;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class GerenciadorFinanceiro {
    private List<Transacao> transacoes = new ArrayList<>();
    private final String ARQUIVO_CSV = "extrato.csv";

    public GerenciadorFinanceiro() {
        carregarDoArquivo(); // 
    }

    public void adicionar(Transacao t) {
        transacoes.add(t);
        salvarNoArquivo();
    }

    public List<Transacao> listarTodas() {
        return transacoes;
    }

    public double calcularSaldo() {
        double saldo = 0;
        for (Transacao t : transacoes) {
            if (t.getTipo().equals("RECEITA")) {
                saldo += t.getValor();
            } else {
                saldo -= t.getValor();
            }
        }
        return saldo;
    }
    
    public void salvarNoArquivo() {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(ARQUIVO_CSV))) {
            writer.write("DATA;TIPO;CATEGORIA;DESCRICAO;VALOR"); 
            writer.newLine();
            for (Transacao t : transacoes) {
                writer.write(t.paraLinhaCsv());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    private void carregarDoArquivo() {
        Path caminho = Paths.get(ARQUIVO_CSV);
        if (!Files.exists(caminho)) return;

        try (BufferedReader reader = Files.newBufferedReader(caminho)) {
            String linha = reader.readLine();
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 5) {
                    LocalDate data = LocalDate.parse(partes[0]);
                    String tipo = partes[1];
                    String categoria = partes[2];
                    String descricao = partes[3];
                    double valor = Double.parseDouble(partes[4]);
                    transacoes.add(new Transacao(descricao, valor, tipo, categoria, data));
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar dados antigos: " + e.getMessage());
        }
    }
}

