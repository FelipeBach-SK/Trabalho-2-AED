package ATV3;

public class NoCircular {
    Anuncio anuncio;
    NoCircular proximo;

    public NoCircular(Anuncio anuncio) {
        this.anuncio = anuncio;
    }
}