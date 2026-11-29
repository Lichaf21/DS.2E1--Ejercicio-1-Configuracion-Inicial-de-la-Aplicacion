# DS.2E1--Ejercicio-1-Configuracion-Inicial-de-la-Aplicacion

#### **Explicación y Razonamiento de la Solución**

Para resolver este ejercicio de lectura de parámetros globales, se aplicó el patrón **Singleton** mediante inicialización temprana (*Eager Initialization*), garantizando que las propiedades de configuración se carguen una sola vez en memoria y permanezcan consistentes en todo el sistema.

* **Constructor Privado (** **ConfiguracionApp()** **):** Bloquea la instanciación externa con `new`, obligando a usar la vía controlada.
* **Instancia Estática Única (** **private static final INSTANCIA** **):** Crea e inicializa el objeto maestro de configuración al cargar la clase.
* **Punto de Acceso Global (** **getInstancia()** **):** Devuelve siempre la misma referencia compartida a cualquier componente que lo solicite.
* **Seguridad de Datos (** **consultar()** **y** **obtenerCopia()** **):** Permite consultar valores individuales por clave y ofrece una copia defensiva del objeto `Properties` para evitar que módulos externos alteren la configuración original.

<img width="1280" height="270" alt="captura" src="https://github.com/user-attachments/assets/ad0911c4-3037-4103-94a9-4998aa76d368" />
