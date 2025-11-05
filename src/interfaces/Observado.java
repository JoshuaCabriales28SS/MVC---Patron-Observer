package interfaces;

import java.util.ArrayList;

public abstract class Observado {
    // Atributos
    private final ArrayList<Observador> subscribers = new ArrayList<>();
    private String latestNews = "";

    // Metodos propios
    public void agregarNoticia(String news) {
        StringBuilder strBld = new StringBuilder(this.latestNews);
        strBld.append("===========\n");
        strBld.append(news);
        this.latestNews = strBld.toString();
        notificar();
    }
    public String obtenerUltimasNoticias() {
        return this.latestNews;
    }

    // Metodos del observado
    public void adjuntar(Observador observador) {
        subscribers.add(observador);
    }
    public void desadjuntar(Observador observador) {
        subscribers.remove(observador);
    }
    public void notificar() {
        for(Observador o:subscribers) {
            o.actualizar(this);
        }
    }
}
