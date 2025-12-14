package model;

// entidade professor
public class Professor implements Relatorio, Autenticavel {
    private String nome;
    private String especialidade;
    private String registro;

    private String login;
    private String senha;

    public Professor(String nome, String especialidade, String registro) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.registro = registro;
        this.login = "prof_" + registro;
        this.senha = "123";
    }

    public String getNome() { return nome; }
    public String getEspecialidade() { return especialidade; }
    public String getRegistro() { return registro; }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("relatorio professor");
        System.out.println("nome: " + nome);
        System.out.println("especialidade: " + especialidade);
        System.out.println("registro: " + registro);
    }
}
