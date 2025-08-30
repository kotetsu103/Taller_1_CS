abstract class Sensor {
    public abstract void leerDato();
}

class SensorTemperatura extends Sensor {
    public void leerDato() {
        System.out.println("Sensor de temperatura: 22°C");
    }
}

class SensorMovimiento extends Sensor {
    public void leerDato() {
        System.out.println("Sensor de movimiento: Detectado");
    }
}

class SensorHumedad extends Sensor {
    public void leerDato() {
        System.out.println("Sensor de humedad: 60%");
    }
}

class SensorFactory {
    public Sensor crearSensor(String tipo) {
        switch (tipo.toLowerCase()) {
            case "temperatura": return new SensorTemperatura();
            case "movimiento": return new SensorMovimiento();
            case "humedad": return new SensorHumedad();
            default: throw new IllegalArgumentException("Tipo de sensor no soportado");
        }
    }
}

public class Factory_Sensores {
    public static void main(String[] args) {
        SensorFactory factory = new SensorFactory();

        Sensor s1 = factory.crearSensor("temperatura");
        Sensor s2 = factory.crearSensor("movimiento");
        Sensor s3 = factory.crearSensor("humedad");

        s1.leerDato();
        s2.leerDato();
        s3.leerDato();
    }
}
