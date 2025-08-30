import java.util.Arrays;

interface EstrategiaOrdenamiento {
    void ordenar(int[] datos);
}

class Burbuja implements EstrategiaOrdenamiento {
    public void ordenar(int[] datos) {
        for (int i = 0; i < datos.length-1; i++) {
            for (int j = 0; j < datos.length-i-1; j++) {
                if (datos[j] > datos[j+1]) {
                    int temp = datos[j];
                    datos[j] = datos[j+1];
                    datos[j+1] = temp;
                }
            }
        }
    }
}

class Rapido implements EstrategiaOrdenamiento {
    public void ordenar(int[] datos) {
        Arrays.sort(datos);
    }
}

class Ordenador {
    private EstrategiaOrdenamiento estrategia;
    public void setEstrategia(EstrategiaOrdenamiento estrategia) { this.estrategia = estrategia; }
    public void ordenar(int[] datos) { estrategia.ordenar(datos); }
}

public class Strategy_Ordenamiento {
    public static void main(String[] args) {
        int[] datos = {5, 3, 8, 1};
        Ordenador ordenador = new Ordenador();

        ordenador.setEstrategia(new Burbuja());
        ordenador.ordenar(datos);
        System.out.println("Burbuja: " + Arrays.toString(datos));

        datos = new int[]{5,3,8,1};
        ordenador.setEstrategia(new Rapido());
        ordenador.ordenar(datos);
        System.out.println("Rápido: " + Arrays.toString(datos));
    }
}