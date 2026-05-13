package ATV2;

import java.util.Scanner;

public class MainATV2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Playlist playlist = new Playlist();

        int opcao;

        do {
            System.out.println("1--- PLAYLIST ---");
            System.out.println("1 - Adicionar música");
            System.out.println("2 - Próxima música");
            System.out.println("3 - Música anterior");
            System.out.println("4 - Tocar atual");
            System.out.println("5 - Listar músicas");
            System.out.println("6 - Remover música");
            System.out.println("7 - Ordenar por título");
            System.out.println("8 - Ordenar por artista");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Artista: ");
                    String artista = sc.nextLine();

                    System.out.print("Álbum: ");
                    String album = sc.nextLine();

                    System.out.print("Duração (seg): ");
                    int duracao = sc.nextInt();
                    sc.nextLine();

                    playlist.adicionar(new Musica(titulo, artista, album, duracao));
                    break;

                case 2:
                    playlist.proxima();
                    break;

                case 3:
                    playlist.anterior();
                    break;

                case 4:
                    playlist.tocar();
                    break;

                case 5:
                    playlist.listar();
                    break;

                case 6:
                    System.out.print("Título para remover: ");
                    String t = sc.nextLine();
                    playlist.remover(t);
                    break;

                case 7:
                    playlist.ordenarPorTitulo();
                    break;

                case 8:
                    playlist.ordenarPorArtista();
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}