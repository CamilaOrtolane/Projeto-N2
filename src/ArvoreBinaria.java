public class ArvoreBinaria {

    // A raiz da árvore
    private No raiz;

    // Começar sem nada
    public ArvoreBinaria() {
        raiz = null;
    }

   
    // Aqui criei um método só para ver se a árvore está vazia.

    public boolean vazia() {
        return raiz == null;
    }

    
    // Esse método é para adicionar um novo aluno.
   
    public void adicionar(int id, String nome, String curso) {
        Aluno novoAluno = new Aluno(id, nome, curso);
        raiz = inserir(raiz, novoAluno);
    }

   
    // Esse é o método recursivo que realmente coloca o aluno no lugar certo. Ele decide se vai para a esquerda ou direita.
    
    private No inserir(No atual, Aluno dadosAluno) {

        if (atual == null) {
            return new No(dadosAluno);
        }

        int idAtual = atual.getAluno().getId();
        int idNovo = dadosAluno.getId();

        if (idNovo < idAtual) {
            atual.setEsquerda(inserir(atual.getEsquerda(), dadosAluno));

        } else if (idNovo > idAtual) {
            atual.setDireita(inserir(atual.getDireita(), dadosAluno));

        } else {

            System.out.println("A matrícula " + idNovo + " já está cadastrada.");
        }

        return atual;
    }

    
    // Método para exibir os alunos em ordem crescente de matrícula.
    
    public void mostrarEmOrdem() {
        mostrarEmOrdemRec(raiz);
        System.out.println();
    }
    
    
    // Aqui está a recursão, agora a lista sai ordenada.
    
    private void mostrarEmOrdemRec(No atual) {
        if (atual != null) {

            mostrarEmOrdemRec(atual.getEsquerda());
            Aluno a = atual.getAluno();

            System.out.println("Aluno encontrado:");
            System.out.println("Matrícula: " + a.getId());
            System.out.println("Nome: " + a.getNome());
            System.out.println("Curso: " + a.getCurso());

            mostrarEmOrdemRec(atual.getDireita());
        }
    }
    
    // Esse é o método para procurar uma matrícula.
    
    public boolean procurar(int id) {
        return procurarRec(raiz, id);
    }
    
    // Aqui ele busca de verdade. 

    private boolean procurarRec(No atual, int id) {

        if (atual == null) {
            System.out.println("Essa matrícula não foi encontrada.");
            return false;
        }

        int idAtual = atual.getAluno().getId();

        if (id == idAtual) {
            Aluno a = atual.getAluno();

            System.out.println("Aluno encontrado:");
            System.out.println("Matrícula: " + a.getId());
            System.out.println("Nome: " + a.getNome());
            System.out.println("Curso: " + a.getCurso());

            return true;
        }

        // Se for menor, busca na esquerda / se for maior, busca na direita
        if (id < idAtual) {
            return procurarRec(atual.getEsquerda(), id);
        } else {
            return procurarRec(atual.getDireita(), id);
        }
    }
}
