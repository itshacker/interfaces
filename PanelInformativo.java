public class PanelInformativo extends DispositivoIoT implements ControlableRemotamente {
    private String textoMostrado;

    public PanelInformativo(String id, String ubicacion, String textoMostrado) {
        super(id, ubicacion);
        this.textoMostrado = textoMostrado;
    }

    @Override
    public void procesarDatos() {
        System.out.printf("Panel informativo [%s]: mostrando '%s'.\n", getId(), textoMostrado);
    }

    @Override
    public boolean conectarWifi() {
        System.out.printf("Panel informativo %s conectado al Wi-Fi.\n", getId());
        return true;
    }

    @Override
    public void reiniciarDispositivo() {
        textoMostrado = "INICIALIZANDO...";
        System.out.printf("Panel informativo %s reiniciado remotamente.\n", getId());
    }
}

