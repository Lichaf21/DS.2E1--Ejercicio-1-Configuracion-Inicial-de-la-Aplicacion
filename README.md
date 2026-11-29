[README.md](https://github.com/user-attachments/files/35581525/README.md)# DS.2E1--Ejercicio-1-Configuracion-Inicial-de-la-Aplicacion

[Uploading README.md…]# Configuración inicial de la aplicación

> **Java 17+** · Unidad 2 · Ejercicio 01 · Singleton

## Consigna resumida
Centraliza la carga única de parámetros clave-valor al iniciar una aplicación modular.

## Solución
ConfiguracionApp usa una instancia eager, carga las propiedades maestras una sola vez, ofrece consultas por clave y entrega copias defensivas cuando se necesita consultar la colección.

## Requisitos verificados
Se consultan nombre, idioma y puerto desde dos módulos, y se verifica que ambos obtienen la misma referencia.

## Archivos
- [Main.java](src/Main.java)
- [ConfiguracionApp.java](src/ConfiguracionApp.java)

## 🚀 Compilar y ejecutar

Requiere JDK 17 o posterior en el `PATH`. Desde PowerShell, en la raíz del proyecto:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$fuentes = (Get-ChildItem .\src -Filter *.java).FullName
javac -encoding UTF-8 -d out $fuentes
if ($LASTEXITCODE -eq 0) { java -Dfile.encoding=UTF-8 -cp out Main }
```

El código fuente vive en `src/`; la compilación genera sus clases en `out/`.

## 📷 Captura de la ejecución
![Captura de la ejecución](captura.png)

La imagen y `captura.txt` contienen la salida registrada al compilar y ejecutar este proyecto.
()


<img width="1280" height="270" alt="captura" src="https://github.com/user-attachments/assets/ad0911c4-3037-4103-94a9-4998aa76d368" />
