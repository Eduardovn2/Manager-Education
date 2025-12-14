package model;

import java.util.ArrayList;
import java.util.List;
import repository.*;

// entidade aluno
public class Aluno implements Relatorio, Autenticavel {
    private String nome;
    private String matricula;
    private String curso;
    private List<Avaliacao> avaliacoes = new ArrayList<>();

    // credenciais simples
    private String login;
    private String senha;

    public Aluno(String nome, String matricula, String curso) {
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
        this.login = "aluno_" + matricula;
        this.senha = "123";
    }

    public String getNome() { return nome; }
    public String getMatricula() { return matricula; }
    public String getCurso() { return curso; }

    public void adicionarAvaliacao(Avaliacao a) { avaliacoes.add(a); }
    public List<Avaliacao> getAvaliacoes() { return avaliacoes; }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("relatorio aluno");
        System.out.println("nome: " + nome);
        System.out.println("matricula: " + matricula);
        System.out.println("curso: " + curso);
        System.out.println("avaliacoes: " + avaliacoes.size());
    }
}
