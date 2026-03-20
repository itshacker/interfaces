public abstract class DispositivoIoT {
    private String id;
    private String ubicacion;
    private boolean encendido;

    public DispositivoIoT(String id, String ubicacion) {
        this.id = id;
        this.ubicacion = ubicacion;
        this.encendido = false;
    }

    public String getId() {
        return id;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public boolean isEncendido() {
        return encendido;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void encender() {
        encendido = true;
        System.out.println("Dispositivo " + id + " ENCENDIDO.");
    }

    public void apagar() {
        encendido = false;
        System.out.println("Dispositivo " + id + " APAGADO.");
    }

    public abstract void procesarDatos();
}
