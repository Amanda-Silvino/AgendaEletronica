package agenda;

import agenda.exceptions.ContatoExistenteException;
import java.io.*;
import java.nio.file.*;
import java.util.List;

public class AgendaCSV {
    private final AgendaManager manager;
    private final String arquivo;

    public AgendaCSV(String arquivo) {
        this.manager = new AgendaManager();
        this.arquivo = arquivo;
    }

    // Delegação dos métodos da interface
    public void adicionarContato(Contato c) throws ContatoExistenteException { manager.adicionarContato(c); }
    public Contato buscarContato(String nome) throws agenda.exceptions.ContatoNaoEncontradoException { return manager.buscarContato(nome); }
    public void removerContato(String nome) throws agenda.exceptions.ContatoNaoEncontradoException { manager.removerContato(nome); }
    public List<Contato> listarTodosContatos() { return manager.listarTodosContatos(); }
    public int tamanho() { return manager.tamanho(); }

    public void salvarContatosCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(arquivo))) {
            for (Contato c : manager.listarTodosContatos()) {
                pw.println(c.getNome() + ";" + c.getTelefone() + ";" + c.getEmail());
            }
            System.out.println("Agenda salva em " + arquivo);
        } catch (IOException e) {
            System.err.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public void carregarContatosCSV() {
        if (!Files.exists(Paths.get(arquivo))) {
            System.out.println("Arquivo não encontrado. Iniciando agenda vazia.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            int carregados = 0;
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty()) continue;
                String[] p = linha.split(";", 3);
                if (p.length == 3) {
                    try {
                        Contato c = new Contato(p[0], p[1], p[2]);
                        manager.adicionarContato(c);
                        carregados++;
                    } catch (Exception ignored) {}
                }
            }
            System.out.println("Carregados " + carregados + " contatos.");
        } catch (IOException e) {
            System.err.println("Erro ao carregar: " + e.getMessage());
        }
    }
}