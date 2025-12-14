package service;

import model.Aluno;
import repository.AlunoRepository;
import java.util.List;

public class AlunoService {
    private AlunoRepository repo = new AlunoRepository();

    public void cadastrar(Aluno a) { repo.salvar(a); }
    public List<Aluno> listar() { return repo.listar(); }
    public Aluno buscar(String matricula) { return repo.buscarPorMatricula(matricula); }
    public void remover(String matricula) { repo.remover(matricula); }
}
