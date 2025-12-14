package ui;

import model.*;
import service.*;
import java.util.Scanner;

// menu simples para operar o sistema
public class Menu {
    private Scanner sc = new Scanner(System.in);
    private AlunoService alunoService = new AlunoService();
    private ProfessorService professorService = new ProfessorService();
    private CursoService cursoService = new CursoService();
    private TurmaService turmaService = new TurmaService();

    public void iniciar() {
        int opc;
        do {
            System.out.println("\nmenu principal");
            System.out.println("1 cadastrar aluno");
            System.out.println("2 cadastrar professor");
            System.out.println("3 cadastrar curso");
            System.out.println("4 criar turma");
            System.out.println("5 matricular aluno em turma");
            System.out.println("6 registrar avaliacao");
            System.out.println("7 gerar relatorios");
            System.out.println("0 sair");
            opc = sc.nextInt();
            sc.nextLine();

            switch (opc) {
                case 1 -> cadastrarAluno();
                case 2 -> cadastrarProfessor();
                case 3 -> cadastrarCurso();
                case 4 -> criarTurma();
                case 5 -> matricularAluno();
                case 6 -> registrarAvaliacao();
                case 7 -> gerarRelatorios();
            }
        } while (opc != 0);
    }

    private void cadastrarAluno() {
        System.out.println("nome");
        String nome = sc.nextLine();
        System.out.println("matricula");
        String mat = sc.nextLine();
        System.out.println("curso");
        String curso = sc.nextLine();
        alunoService.cadastrar(new Aluno(nome, mat, curso));
        System.out.println("aluno cadastrado");
    }

    private void cadastrarProfessor() {
        System.out.println("nome");
        String nome = sc.nextLine();
        System.out.println("especialidade");
        String esp = sc.nextLine();
        System.out.println("registro");
        String reg = sc.nextLine();
        professorService.cadastrar(new Professor(nome, esp, reg));
        System.out.println("professor cadastrado");
    }

    private void cadastrarCurso() {
        System.out.println("nome");
        String nome = sc.nextLine();
        System.out.println("codigo");
        String cod = sc.nextLine();
        System.out.println("carga horaria");
        int carga = Integer.parseInt(sc.nextLine());
        cursoService.cadastrar(new Curso(nome, cod, carga));
        System.out.println("curso cadastrado");
    }

    private void criarTurma() {
        System.out.println("codigo turma");
        String codigo = sc.nextLine();
        System.out.println("registro professor");
        String reg = sc.nextLine();
        Professor p = professorService.buscar(reg);
        System.out.println("codigo curso");
        String cod = sc.nextLine();
        Curso c = cursoService.buscar(cod);
        Turma t = new Turma(codigo, p, c);
        turmaService.cadastrar(t);
        System.out.println("turma criada");
    }

    private void matricularAluno() {
        System.out.println("codigo turma");
        String cod = sc.nextLine();
        Turma t = turmaService.buscar(cod);
        System.out.println("matricula aluno");
        String mat = sc.nextLine();
        Aluno a = alunoService.buscar(mat);
        turmaService.adicionarAluno(t, a);
        System.out.println("aluno matriculado");
    }

    private void registrarAvaliacao() {
        System.out.println("codigo turma");
        String cod = sc.nextLine();
        Turma t = turmaService.buscar(cod);
        System.out.println("matricula aluno");
        String mat = sc.nextLine();
        Aluno a = alunoService.buscar(mat);
        System.out.println("descricao avaliacao");
        String desc = sc.nextLine();
        Avaliacao av = new Avaliacao(desc);
        System.out.println("nota");
        double nota = Double.parseDouble(sc.nextLine());
        av.atribuirNota(nota);
        turmaService.associarAvaliacao(t, a, av);
        System.out.println("avaliacao registrada");
    }

    private void gerarRelatorios() {
        System.out.println("relatorios disponiveis");
        System.out.println("1 alunos 2 professores 3 cursos 4 turmas");
        int opc = Integer.parseInt(sc.nextLine());
        if (opc == 1) {
            for (Aluno a : alunoService.listar()) a.gerarRelatorio();
        } else if (opc == 2) {
            for (Professor p : professorService.listar()) p.gerarRelatorio();
        } else if (opc == 3) {
            for (Curso c : cursoService.listar()) c.gerarRelatorio();
        } else if (opc == 4) {
            for (Turma t : turmaService.listar()) System.out.println(t.resumoTurma());
        }
    }
}
