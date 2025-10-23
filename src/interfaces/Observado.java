package interfaces;

import java.util.ArrayList;

public abstract  class Observado {

    private ArrayList<Observador> suscribers = new ArrayList<>();
    private String latestNews = "";

    public void adjuntar(Observador observer){
        suscribers.add(observer);
    }
    public void desadjuntar(Observador observer){
        suscribers.remove(observer);
    }
    public void notificar(){
        for (Observador o: suscribers) {
            o.actualizar(this);
        }
    }

    public void agregarNoticia(String noticia){
        StringBuilder strBld = new StringBuilder(this.latestNews);
        strBld.append("-----------\n");
        strBld.append(noticia); 
        this.latestNews = strBld.toString();
        notificar();
    }
    public String obtenerUltimaNoticia(){
        return this.latestNews;
    }

}