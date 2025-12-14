package service;

import model.Professor;
import repository.ProfessorRepository;
import java.util.List;

public class ProfessorService {
    private ProfessorRepository repo = new ProfessorRepository();

    public void cadastrar(Professor p) { repo.salvar(p); }
    public List<Professor> listar() { return repo.listar(); }
    public Professor buscar(String registro) { return repo.buscarPorRegistro(registro); }
    public void remover(String registro) { repo.remover(registro); }
}
