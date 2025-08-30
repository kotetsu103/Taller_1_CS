interface Notificacion {
    void enviar(String mensaje);
}

class NotificacionEmail implements Notificacion {
    public void enviar(String mensaje) {
        System.out.println("Enviando Email: " + mensaje);
    }
}

class WhatsAppAPI {
    public void sendMessage(String texto) {
        System.out.println("Enviando WhatsApp: " + texto);
    }
}

class WhatsAppAdapter implements Notificacion {
    private WhatsAppAPI api;

    public WhatsAppAdapter(WhatsAppAPI api) { this.api = api; }

    public void enviar(String mensaje) {
        api.sendMessage(mensaje);
    }
}

public class Adapter_Notificaciones {
    public static void main(String[] args) {
        Notificacion email = new NotificacionEmail();
        Notificacion whatsapp = new WhatsAppAdapter(new WhatsAppAPI());

        email.enviar("Hola desde Email!");
        whatsapp.enviar("Hola desde WhatsApp!");
    }
}
