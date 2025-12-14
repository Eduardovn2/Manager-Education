package repository;

import model.Turma;
import java.util.ArrayList;
import java.util.List;

public class TurmaRepository {
    private List<Turma> lista = new ArrayList<>();
    public void salvar(Turma t) { lista.add(t); }
    public List<Turma> listar() { return lista; }
    public Turma buscarPorCodigo(String c) {
        for (Turma t : lista) if (t.getCodigo().equals(c)) return t;
        return null;
    }
    public void remover(String c) { lista.removeIf(t -> t.getCodigo().equals(c)); }
}
