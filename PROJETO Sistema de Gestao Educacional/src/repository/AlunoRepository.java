package repository;

import model.Aluno;
import java.util.ArrayList;
import java.util.List;

public class AlunoRepository {
    private List<Aluno> lista = new ArrayList<>();

    public void salvar(Aluno a) { lista.add(a); }
    public List<Aluno> listar() { return lista; }
    public Aluno buscarPorMatricula(String m) {
        for (Aluno a : lista) if (a.getMatricula().equals(m)) return a;
        return null;
    }
    public void remover(String m) { lista.removeIf(a -> a.getMatricula().equals(m)); }
}
