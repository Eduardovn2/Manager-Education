package model;

// avaliacao com encapsulamento
public class Avaliacao {
    private double nota;
    private String descricao;

    public Avaliacao(String descricao) {
        this.descricao = descricao;
    }

    public void atribuirNota(double valor) {
        if (valor < 0 || valor > 10) {
            System.out.println("nota invalida use 0 a 10");
            return;
        }
        this.nota = valor;
    }

    public double getNota() { return nota; }
    public String getDescricao() { return descricao; }
}
