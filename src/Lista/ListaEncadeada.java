package Lista;

public class ListaEncadeada {
    No inicio;

    void  inserirNoInicio(int valor){
        if(inicio==null){
            inicio = new No(valor);
            return;
        }
        No novo = new No(valor);
        novo.prox = inicio;
        inicio = novo;
    }
    boolean remover(int valor) {
        if (inicio == null) {
            System.out.println("A lista está vazia!!");
            return false;
        }
        if (inicio.valor == valor){
            inicio = inicio.prox;
            return true;
        }
        No ant = inicio;
        No A = inicio.prox;

        while (A != null) {
            if (A.valor == valor) {
                ant.prox = A.prox;
                return true;
            }
            ant = A;
            A = A.prox;
        }
        return true;
    }
    void inverter(){
        if (inicio == null) {
            System.out.println("A lista está Vazia!!");
            return;
        }
        No ant = null, A = inicio;
        while (A != null) {
            No prox = A.prox;
            A.prox = ant;
            ant = A;
            A = prox;
        }
        inicio = ant;
    }
    void exibir(){
        No A = inicio;
        while (A != null) {
            System.out.print(A.valor + " ");
            A = A.prox;
        }
    }
}
