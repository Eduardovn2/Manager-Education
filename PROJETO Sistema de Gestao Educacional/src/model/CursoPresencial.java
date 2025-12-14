package model;

// curso presencial
public class CursoPresencial extends Curso {
    private String sala;

    public CursoPresencial(String nome, String codigo, int cargaHoraria, String sala) {
        super(nome, codigo, cargaHoraria);
        this.sala = sala;
    }

    @Override
    public String detalharCurso() {
        return super.detalharCurso() + " | tipo: presencial | sala: " + sala;
    }
}
