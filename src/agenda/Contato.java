/*
 * ALUNOS:
 * 1. AMANDA SILVINO DE MOURA SILVA
 * 2. CLEYTON ESLEY GOMES FERREIRA
 * 3. DÉBORA POLIANA DA SILVA
 * 4. KEYLLA PRICILA
 * 5. MIRELLA RABELLO BEZERRA
 */

package agenda;

import java.util.Objects;

public class Contato {
    private String nome;
    private String telefone;
    private String email;

    public Contato(String nome, String telefone, String email) {
        setNome(nome);
        setTelefone(telefone);
        setEmail(email);
    }

    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public String getEmail() { return email; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio.");
        this.nome = nome.trim();
    }

    public void setTelefone(String telefone) {
        if (telefone == null || telefone.trim().isEmpty())
            throw new IllegalArgumentException("O telefone não pode ser nulo ou vazio.");
        this.telefone = telefone.trim();
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty())
            throw new IllegalArgumentException("O e-mail não pode ser nulo ou vazio.");
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (!email.trim().matches(regex))
            throw new IllegalArgumentException("E-mail inválido: " + email);
        this.email = email.trim().toLowerCase();
    }

    @Override
    public String toString() {
        return String.format("Nome: %-30s | Telefone: %-15s | E-mail: %s", nome, telefone, email);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Contato)) return false;
        Contato outro = (Contato) o;
        return email.equalsIgnoreCase(outro.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email.toLowerCase());
    }
}