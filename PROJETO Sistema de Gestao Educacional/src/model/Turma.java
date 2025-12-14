package model;

import java.util.ArrayList;
import java.util.List;

// turma relaciona professor curso e alunos
public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> listaAlunos = new ArrayList<>();

    public Turma(String codigo, Professor professor, Curso curso) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
    }

    public String getCodigo() { return codigo; }
    public Professor getProfessor() { return professor; }
    public Curso getCurso() { return curso; }

    public void adicionarAluno(Aluno a) { listaAlunos.add(a); }
    public void removerAluno(Aluno a) { listaAlunos.remove(a); }

    public void associarAvaliacao(Aluno a, Avaliacao av) {
        if (listaAlunos.contains(a)) {
            a.adicionarAvaliacao(av);
        } else {
            System.out.println("aluno nao pertence a turma");
        }
    }

    public String resumoTurma() {
        return "turma: " + codigo
                + " | professor: " + (professor != null ? professor.getNome() : "nenhum")
                + " | curso: " + (curso != null ? curso.getNome() : "nenhum")
                + " | alunos: " + listaAlunos.size();
    }

    public List<Aluno> getAlunos() { return listaAlunos; }
}
