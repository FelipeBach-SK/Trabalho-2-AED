package ATV2;

public class Playlist {
    private NoDuplo inicio;
    private NoDuplo fim;
    private NoDuplo atual;

    // Adicionar no final
    public void adicionar(Musica m) {
        NoDuplo novo = new NoDuplo(m);

        if (inicio == null) {
            inicio = fim = atual = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
    }

    // Próxima música
    public void proxima() {
        if (atual != null && atual.proximo != null) {
            atual = atual.proximo;
            tocar();
        } else {
            System.out.println("Fim da playlist.");
        }
    }

    // Música anterior
    public void anterior() {
        if (atual != null && atual.anterior != null) {
            atual = atual.anterior;
            tocar();
        } else {
            System.out.println("Início da playlist.");
        }
    }

    // Tocar música atual
    public void tocar() {
        if (atual != null) {
            System.out.println("\n▶️ Tocando:");
            System.out.println(atual.musica);
        } else {
            System.out.println("ATV2.Playlist vazia.");
        }
    }

    // Listar músicas
    public void listar() {
        NoDuplo temp = inicio;

        if (temp == null) {
            System.out.println("ATV2.Playlist vazia.");
            return;
        }

        while (temp != null) {
            System.out.println(temp.musica);
            temp = temp.proximo;
        }
    }

    // Remover por título
    public void remover(String titulo) {
        NoDuplo temp = inicio;

        while (temp != null) {
            if (temp.musica.titulo.equalsIgnoreCase(titulo)) {

                if (temp.anterior != null) {
                    temp.anterior.proximo = temp.proximo;
                } else {
                    inicio = temp.proximo;
                }

                if (temp.proximo != null) {
                    temp.proximo.anterior = temp.anterior;
                } else {
                    fim = temp.anterior;
                }

                System.out.println("Removido: " + titulo);
                return;
            }

            temp = temp.proximo;
        }

        System.out.println("Música não encontrada.");
    }

    // Ordenar por título
    public void ordenarPorTitulo() {
        if (inicio == null) return;

        for (NoDuplo i = inicio; i != null; i = i.proximo) {
            for (NoDuplo j = i.proximo; j != null; j = j.proximo) {
                if (i.musica.titulo.compareToIgnoreCase(j.musica.titulo) > 0) {
                    Musica temp = i.musica;
                    i.musica = j.musica;
                    j.musica = temp;
                }
            }
        }

        System.out.println("ATV2.Playlist ordenada por título.");
    }

    // Ordenar por artista
    public void ordenarPorArtista() {
        if (inicio == null) return;

        for (NoDuplo i = inicio; i != null; i = i.proximo) {
            for (NoDuplo j = i.proximo; j != null; j = j.proximo) {
                if (i.musica.artista.compareToIgnoreCase(j.musica.artista) > 0) {
                    Musica temp = i.musica;
                    i.musica = j.musica;
                    j.musica = temp;
                }
            }
        }

        System.out.println("ATV2.Playlist ordenada por artista.");
    }
}