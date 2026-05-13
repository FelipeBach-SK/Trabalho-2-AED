package ATV1;

public class FilaPedidos {
    private No inicio;
    private No fim;

    public void enqueue(Pedido pedido) {
        No novo = new No(pedido);

        if (inicio == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
    }

    public Pedido dequeue() {
        if (inicio == null) {
            return null;
        }

        Pedido pedido = inicio.pedido;
        inicio = inicio.proximo;

        if (inicio == null) {
            fim = null;
        }

        return pedido;
    }

    public void printQueue() {
        No atual = inicio;

        if (atual == null) {
            System.out.println("Fila vazia.");
            return;
        }

        while (atual != null) {
            System.out.println(atual.pedido);
            atual = atual.proximo;
        }
    }
}