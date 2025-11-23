public class Aluno {

    private int id;
    private String nome;
    private String curso;

    // Aqui eu só guardo os dados informados
    public Aluno(int id, String nome, String curso) {
        this.id = id;
        this.nome = nome;
        this.curso = curso;
    }

    // Get (não tem set porque não vai mudar o aluno no futuro)
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCurso() {
        return curso;
    }
}

