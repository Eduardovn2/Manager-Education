package repository;

import model.Professor;
import java.util.ArrayList;
import java.util.List;

public class ProfessorRepository {
    private List<Professor> lista = new ArrayList<>();
    public void salvar(Professor p) { lista.add(p); }
    public List<Professor> listar() { return lista; }
    public Professor buscarPorRegistro(String r) {
        for (Professor p : lista) if (p.getRegistro().equals(r)) return p;
        return null;
    }
    public void remover(String r) { lista.removeIf(p -> p.getRegistro().equals(r)); }
}
