package ATV3;

public class Anuncio {
    int id;
    String empresa;
    String descricao;

    public Anuncio(int id, String empresa, String descricao) {
        this.id = id;
        this.empresa = empresa;
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Empresa: " + empresa +
                " | Descrição: " + descricao;
    }
}