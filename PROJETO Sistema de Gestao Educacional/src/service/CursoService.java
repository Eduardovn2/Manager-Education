package service;

import model.Curso;
import repository.CursoRepository;
import java.util.List;

public class CursoService {
    private CursoRepository repo = new CursoRepository();

    public void cadastrar(Curso c) { repo.salvar(c); }
    public List<Curso> listar() { return repo.listar(); }
    public Curso buscar(String codigo) { return repo.buscarPorCodigo(codigo); }
    public void remover(String codigo) { repo.remover(codigo); }
}
