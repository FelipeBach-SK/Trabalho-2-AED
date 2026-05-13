package ATV1;

import java.util.Scanner;

public class MainATV1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        FilaPedidos fila = new FilaPedidos();
        PilhaCancelados pilha = new PilhaCancelados();

        int opcao;

        do {
            System.out.println("\n1 - Novo ATV1.Pedido");
            System.out.println("2 - Atender ATV1.Pedido");
            System.out.println("3 - Cancelar ATV1.Pedido");
            System.out.println("4 - Restaurar ATV1.Pedido");
            System.out.println("5 - Mostrar Pendentes");
            System.out.println("6 - Mostrar Cancelados");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Descricao: ");
                    String desc = sc.nextLine();

                    fila.enqueue(new Pedido(id, desc));
                    break;

                case 2:
                    Pedido atendido = fila.dequeue();
                    System.out.println(atendido != null
                            ? "Atendido: " + atendido
                            : "Nenhum pedido.");
                    break;

                case 3:
                    Pedido cancelado = fila.dequeue();

                    if (cancelado != null) {
                        pilha.push(cancelado);
                        System.out.println("Cancelado: " + cancelado);
                    } else {
                        System.out.println("Nenhum pedido.");
                    }
                    break;

                case 4:
                    Pedido restaurado = pilha.pop();

                    if (restaurado != null) {
                        fila.enqueue(restaurado);
                        System.out.println("Restaurado: " + restaurado);
                    } else {
                        System.out.println("Nenhum pedido cancelado.");
                    }
                    break;

                case 5:
                    fila.printQueue();
                    break;

                case 6:
                    pilha.printStack();
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}