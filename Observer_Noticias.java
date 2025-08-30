import java.util.*;

interface Observador {
    void actualizar(String noticia);
}

class Usuario implements Observador {
    private String nombre;
    public Usuario(String nombre) { this.nombre = nombre; }

    public void actualizar(String noticia) {
        System.out.println(nombre + " recibió: " + noticia);
    }
}

class Periodico {
    private List<Observador> subscriptores = new ArrayList<>();

    public void suscribir(Observador o) { subscriptores.add(o); }
    public void notificar(String noticia) {
        for (Observador o : subscriptores) {
            o.actualizar(noticia);
        }
    }
}

public class Observer_Noticias {
    public static void main(String[] args) {
        Periodico p = new Periodico();
        p.suscribir(new Usuario("Ana"));
        p.suscribir(new Usuario("Luis"));

        p.notificar("Nueva noticia publicada!");
    }
}