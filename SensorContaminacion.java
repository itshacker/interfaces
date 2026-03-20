public class SensorContaminacion extends DispositivoIoT implements Mantenible {
    private double nivelCO2;

    public SensorContaminacion(String id, String ubicacion, double nivelCO2) {
        super(id, ubicacion);
        this.nivelCO2 = nivelCO2;
    }

    @Override
    public void procesarDatos() {
        System.out.printf("Sensor CO2 [%s]: nivel actual %.2f ppm.\n", getId(), nivelCO2);
    }

    @Override
    public double calcularCosteMantenimiento() {
        return 50.0;
    }

    @Override
    public void realizarMantenimiento() {
        System.out.printf("Mantenimiento físico del sensor de contaminación %s. Coste: 50 €.\n", getId());
    }
}
