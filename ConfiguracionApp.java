import java.util.Properties;

public final class ConfiguracionApp {
    private static final ConfiguracionApp INSTANCIA = new ConfiguracionApp();
    private final Properties parametros = new Properties();

    private ConfiguracionApp() {
        cargarMaestro();
    }

    private void cargarMaestro() {
        parametros.setProperty("aplicacion.nombre", "Biblioteca Digital");
        parametros.setProperty("aplicacion.idioma", "es-AR");
        parametros.setProperty("servidor.puerto", "8080");
    }

    public static ConfiguracionApp getInstancia() { return INSTANCIA; }
    public String consultar(String clave) { return parametros.getProperty(clave); }
    public Properties obtenerCopia() {
        Properties copia = new Properties();
        copia.putAll(parametros);
        return copia;
    }
}
