package ATV3;

import java.util.Scanner;

public class MainATV3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CarrosselAnuncios carrossel = new CarrosselAnuncios();

        int opcao;

        do {
            System.out.println("\n--- CARROSSEL DE ANÚNCIOS ---");
            System.out.println("1 - Exibir e avançar");
            System.out.println("2 - Adicionar anúncio");
            System.out.println("3 - Remover anúncio");
            System.out.println("4 - Listar ciclo completo");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    carrossel.exibirEAvancar();
                    break;

                case 2:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Empresa: ");
                    String empresa = sc.nextLine();

                    System.out.print("Descrição: ");
                    String desc = sc.nextLine();

                    carrossel.adicionar(new Anuncio(id, empresa, desc));
                    break;

                case 3:
                    System.out.print("ID para remover: ");
                    int rem = sc.nextInt();
                    sc.nextLine();

                    carrossel.remover(rem);
                    break;

                case 4:
                    carrossel.listar();
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}