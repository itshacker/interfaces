public class SemaforoInteligente extends DispositivoIoT implements Mantenible, ControlableRemotamente {
    private String estadoActual;

    public SemaforoInteligente(String id, String ubicacion, String estadoActual) {
        super(id, ubicacion);
        this.estadoActual = estadoActual;
    }

    @Override
    public void procesarDatos() {
        System.out.printf("Semaforo [%s] en %s: supervisando flujo de tráfico.\n", getId(), estadoActual);
    }

    @Override
    public double calcularCosteMantenimiento() {
        return 150.0;
    }

    @Override
    public void realizarMantenimiento() {
        System.out.printf("Mantenimiento físico del semáforo %s. Coste: 150 €.\n", getId());
    }

    @Override
    public boolean conectarWifi() {
        System.out.printf("Semaforo %s conectado al Wi-Fi.\n", getId());
        return true;
    }

    @Override
    public void reiniciarDispositivo() {
        System.out.printf("Semaforo %s reiniciado remotamente.\n", getId());
    }
}
