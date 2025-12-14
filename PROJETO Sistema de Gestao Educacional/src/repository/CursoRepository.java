package repository;

import model.Curso;
import java.util.ArrayList;
import java.util.List;

public class CursoRepository {
    private List<Curso> lista = new ArrayList<>();
    public void salvar(Curso c) { lista.add(c); }
    public List<Curso> listar() { return lista; }
    public Curso buscarPorCodigo(String cod) {
        for (Curso c : lista) if (c.getCodigo().equals(cod)) return c;
        return null;
    }
    public void remover(String cod) { lista.removeIf(c -> c.getCodigo().equals(cod)); }
}
