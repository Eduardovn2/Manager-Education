package model;

// curso base
public class Curso implements Relatorio {
    private String nome;
    private String codigo;
    private int cargaHoraria;

    public Curso(String nome, String codigo, int cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    public String getNome() { return nome; }
    public String getCodigo() { return codigo; }
    public int getCargaHoraria() { return cargaHoraria; }

    @Override
    public void gerarRelatorio() {
        System.out.println("relatorio curso");
        System.out.println("nome: " + nome);
        System.out.println("codigo: " + codigo);
        System.out.println("carga horaria: " + cargaHoraria);
    }

    // metodo que subclasses podem sobrescrever
    public String detalharCurso() {
        return "curso: " + nome + " | codigo: " + codigo + " | carga: " + cargaHoraria;
    }
}
