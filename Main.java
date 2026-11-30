public class Main {
    public static void main(String[] args) {
        ConfiguracionApp moduloAcceso = ConfiguracionApp.getInstancia();
        ConfiguracionApp moduloReportes = ConfiguracionApp.getInstancia();
        System.out.println("Configuración central cargada una vez al iniciar:");
        System.out.println("Aplicación: " + moduloAcceso.consultar("aplicacion.nombre"));
        System.out.println("Idioma: " + moduloReportes.consultar("aplicacion.idioma"));
        System.out.println("Puerto: " + moduloAcceso.consultar("servidor.puerto"));
        System.out.println("Misma referencia: " + (moduloAcceso == moduloReportes));
    }
}
