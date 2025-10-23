package interfaces;

public abstract class Observador {

    public void actualizar(Observado newPublisher){
        System.out.println(newPublisher.obtenerUltimaNoticia());
    }
}
