interface Nota {
    String mostrar();
}

class NotaBasica implements Nota {
    public String mostrar() { return "Nota básica"; }
}

abstract class NotaDecorator implements Nota {
    protected Nota nota;
    public NotaDecorator(Nota nota) { this.nota = nota; }
}

class NotaImportante extends NotaDecorator {
    public NotaImportante(Nota nota) { super(nota); }
    public String mostrar() { return nota.mostrar() + " ⭐ Importante"; }
}

class NotaUrgente extends NotaDecorator {
    public NotaUrgente(Nota nota) { super(nota); }
    public String mostrar() { return nota.mostrar() + " ⏰ Urgente"; }
}

public class Decorator_Notas {
    public static void main(String[] args) {
        Nota nota = new NotaBasica();
        Nota notaImportante = new NotaImportante(nota);
        Nota notaUrgente = new NotaUrgente(notaImportante);

        System.out.println(nota.mostrar());
        System.out.println(notaImportante.mostrar());
        System.out.println(notaUrgente.mostrar());
    }
}