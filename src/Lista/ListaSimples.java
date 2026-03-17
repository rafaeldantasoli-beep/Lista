package Lista;

public class ListaSimples {
    int[] vetor;
    int tamanho;
    int qtdElementos;

    ListaSimples(int cap) {
        this.tamanho = cap;
        this.qtdElementos = 0;
        this.vetor = new int[this.tamanho];
    }

    void inserir(int elemento, int posicao){
        if(qtdElementos == tamanho){
            System.err.println("Capacidade máxima atingida!!");
            return;
        }
        if(posicao < 0 || posicao > qtdElementos){
            System.err.println("Posição invalida!!");
            return;
        }
        for(int i = qtdElementos -1; i >= posicao; i--){
            vetor[i+1] = vetor[i];
        }
        this.vetor[posicao] = elemento;
        this.qtdElementos++;

    }
    int remover(int posicao){
        if(posicao < 0 || posicao >= qtdElementos) {
            System.err.println("Posição invalida!!");
            return -1;
        }
        int elementoRemovido = vetor[posicao];
        for (int i = posicao; i < qtdElementos - 1; i++){
            vetor[i] = vetor[i+1];
        }
        this.qtdElementos--;
        return elementoRemovido;
    }
    int buscar(int elemento){
        for (int i = 0; i < qtdElementos; i++){
            if(vetor[i] == elemento){
               return i;
            }
        }
        return -1;
    }
    void exibir(){
        for(int i = 0; i < qtdElementos; i++){
            System.out.print(vetor[i] + " ");
        }
    }
}
