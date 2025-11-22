package agenda;

import agenda.exceptions.*;
import java.util.*;
import java.util.stream.Collectors;

public class AgendaManager implements Agenda {
    private final Map<String, Contato> porEmail;
    private final Map<String, List<Contato>> porNome;

    public AgendaManager() {
        porEmail = new HashMap<>();
        porNome = new HashMap<>();
    }

    @Override
    public void adicionarContato(Contato contato) throws ContatoExistenteException {
        String email = contato.getEmail().toLowerCase();
        if (porEmail.containsKey(email))
            throw new ContatoExistenteException("Já existe contato com o e-mail: " + contato.getEmail());

        porEmail.put(email, contato);
        porNome.computeIfAbsent(contato.getNome().toLowerCase(), k -> new ArrayList<>()).add(contato);
    }

    @Override
    public Contato buscarContato(String nome) throws ContatoNaoEncontradoException {
        List<Contato> lista = porNome.getOrDefault(nome.trim().toLowerCase(), Collections.emptyList());
        if (lista.isEmpty())
            throw new ContatoNaoEncontradoException("Contato não encontrado: " + nome);
        if (lista.size() > 1)
            System.out.println("Aviso: múltiplos contatos com este nome. Retornando o primeiro.");
        return lista.get(0);
    }

    @Override
    public void removerContato(String nome) throws ContatoNaoEncontradoException {
        List<Contato> lista = porNome.get(nome.trim().toLowerCase());
        if (lista == null || lista.isEmpty())
            throw new ContatoNaoEncontradoException("Contato não encontrado: " + nome);

        Contato removido = lista.remove(0);
        porEmail.remove(removido.getEmail().toLowerCase());
        if (lista.isEmpty()) porNome.remove(nome.trim().toLowerCase());
    }

    @Override
    public List<Contato> listarTodosContatos() {
        return porEmail.values().stream()
                .sorted(Comparator.comparing(Contato::getNome, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<Contato> listarContatosOrdenados() {
        return listarTodosContatos();
    }

    public List<Contato> buscarPorDominioEmail(String dominio) {
        if (dominio == null || dominio.trim().isEmpty())
            throw new IllegalArgumentException("Domínio inválido");
        String dom = dominio.trim().toLowerCase();
        return porEmail.values().stream()
                .filter(c -> c.getEmail().toLowerCase().endsWith("@" + dom))
                .sorted(Comparator.comparing(Contato::getNome, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public int tamanho() { return porEmail.size(); }
    public boolean estaVazia() { return porEmail.isEmpty(); }
}