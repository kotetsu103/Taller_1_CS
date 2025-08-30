class Configuracion {
    private static Configuracion instancia;
    private String idioma = "ES";

    private Configuracion() {}

    public static Configuracion getInstancia() {
        if (instancia == null) {
            instancia = new Configuracion();
        }
        return instancia;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
}

public class Singleton_Config {
    public static void main(String[] args) {
        Configuracion c1 = Configuracion.getInstancia();
        Configuracion c2 = Configuracion.getInstancia();

        c1.setIdioma("EN");

        System.out.println("Idioma de c1: " + c1.getIdioma());
        System.out.println("Idioma de c2: " + c2.getIdioma());
    }
}
