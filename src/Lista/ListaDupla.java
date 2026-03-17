package Lista;

public class ListaDupla {
    No inicio;
    No fim;
    void inserirFim(int valor){
        No novo = new No(valor);
        if (fim == null){
            inicio = fim = novo;
            return;
        }
        fim.prox = novo;
        novo.ant = fim;
        fim = novo;
    }
    int removerInicio(){
        if (inicio == null){
            System.err.println("lista vazia!!");
            return -1;
        }
        int valorRem = inicio.valor;

        if (inicio == fim){
            inicio = fim = null;
            return valorRem;
        }
        inicio = inicio.prox;
        inicio.ant = null;
        return valorRem;
    }
    int buscar(int valor){
        No A = inicio;
        int pos = 0;

        while (A != null){
            if (A.valor == valor){
                return pos;
            }
            A = A.prox;
            pos++;
        }
        return -1;
    }
    void exibirInverso(){
        No A = fim;

        while (A != null){
            System.out.println(A.valor + "  ");
            A = A.ant;
        }
        System.out.println();
    }
}
