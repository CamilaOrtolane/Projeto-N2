public class No {

    private No esquerda;
    private No direita;

    // final pois aluno não muda
    private final Aluno aluno;

    // Aqui o nó só recebe o aluno e começa sem filhos
    public No(Aluno aluno) {
        this.aluno = aluno;
        this.esquerda = null;
        this.direita = null;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public No getEsquerda() {
        return esquerda;
    }

    public void setEsquerda(No esquerda) {
        this.esquerda = esquerda;
    }

    public No getDireita() {
        return direita;
    }

    public void setDireita(No direita) {
        this.direita = direita;
    }
}
