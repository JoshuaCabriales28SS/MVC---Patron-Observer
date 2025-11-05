package interfaces;

public abstract class Observador {
    // Metodos
    public void actualizar(Observado observado) {
        System.out.println(observado.obtenerUltimasNoticias());
    }
}
