package ATV3;

public class CarrosselAnuncios {
    private NoCircular atual = null;

    // Exibir e avançar
    public void exibirEAvancar() {
        if (atual == null) {
            System.out.println("Nenhum anúncio cadastrado.");
            return;
        }

        System.out.println("\n📺 Exibindo:");
        System.out.println(atual.anuncio);

        atual = atual.proximo;
    }

    // Adicionar anúncio
    public void adicionar(Anuncio a) {
        NoCircular novo = new NoCircular(a);

        if (atual == null) {
            atual = novo;
            atual.proximo = atual; // circular com 1 elemento
            return;
        }

        NoCircular temp = atual;

        // vai até o último nó (que aponta para atual)
        while (temp.proximo != atual) {
            temp = temp.proximo;
        }

        temp.proximo = novo;
        novo.proximo = atual;
    }

    // Remover por ID
    public void remover(int id) {
        if (atual == null) {
            System.out.println("Lista vazia.");
            return;
        }

        NoCircular atualTemp = atual;
        NoCircular anterior = null;

        do {
            if (atualTemp.anuncio.id == id) {

                // caso único elemento
                if (atualTemp == atualTemp.proximo) {
                    atual = null;
                    System.out.println("Removido único anúncio.");
                    return;
                }

                // remover atual
                if (anterior != null) {
                    anterior.proximo = atualTemp.proximo;
                } else {
                    // removendo o "atual"
                    NoCircular temp = atual;
                    while (temp.proximo != atual) {
                        temp = temp.proximo;
                    }
                    temp.proximo = atual.proximo;
                    atual = atual.proximo;
                }

                System.out.println("Anúncio removido: ID " + id);
                return;
            }

            anterior = atualTemp;
            atualTemp = atualTemp.proximo;

        } while (atualTemp != atual);

        System.out.println("Anúncio não encontrado.");
    }

    // Listar ciclo completo
    public void listar() {
        if (atual == null) {
            System.out.println("Lista vazia.");
            return;
        }

        NoCircular temp = atual;

        do {
            System.out.println(temp.anuncio);
            temp = temp.proximo;
        } while (temp != atual);
    }
}