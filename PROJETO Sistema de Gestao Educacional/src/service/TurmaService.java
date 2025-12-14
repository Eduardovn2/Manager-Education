package service;

import model.*;
import repository.TurmaRepository;
import java.util.List;

public class TurmaService {
    private TurmaRepository repo = new TurmaRepository();

    public void cadastrar(Turma t) { repo.salvar(t); }
    public List<Turma> listar() { return repo.listar(); }
    public Turma buscar(String codigo) { return repo.buscarPorCodigo(codigo); }
    public void remover(String codigo) { repo.remover(codigo); }

    public void adicionarAluno(Turma t, Aluno a) { t.adicionarAluno(a); }
    public void associarAvaliacao(Turma t, Aluno a, Avaliacao av) { t.associarAvaliacao(a, av); }
}
