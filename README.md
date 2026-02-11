# Servidor Web Multihilo en Java

Este proyecto implementa un servidor web básico utilizando Java y sockets TCP, capaz de atender múltiples solicitudes HTTP de forma concurrente. El servidor interpreta solicitudes HTTP/1.0 usando el método GET y sirve archivos estáticos como HTML e imágenes (JPG y GIF).

El servidor fue desarrollado sin el uso de frameworks o servidores externos (como Tomcat), con el objetivo de comprender el funcionamiento interno de un servidor web a bajo nivel.

---

## Características principales

- Servidor web que escucha conexiones TCP en un puerto configurable mayor a 1024.
- Operación continua mediante un bucle infinito.
- Manejo concurrente de solicitudes usando múltiples hilos (un hilo por cliente).
- Interpretación de solicitudes HTTP/1.0 usando el método GET.
- Extracción correcta del recurso solicitado desde la URL.
- Impresión en consola de la línea de solicitud y los encabezados HTTP recibidos.
- Respuestas HTTP válidas con línea de estado, encabezados y cuerpo, usando CRLF.
- Servicio de archivos HTML e imágenes (JPG y GIF).
- Manejo de recursos inexistentes mediante respuesta HTTP 404 y archivo de error.
- Cierre correcto de sockets y streams sin afectar la concurrencia.

---

## Estructura del proyecto

- `ServidorWeb.java`: Clase principal que inicializa el servidor y acepta conexiones.
- `SolicitudHttp.java`: Clase que maneja cada solicitud HTTP en un hilo independiente.
- Archivos estáticos (HTML, imágenes) ubicados en el directorio de recursos.

---

## Requisitos

- Java JDK 17 o superior
- Sistema operativo compatible con Java
- Navegador web (Chrome, Firefox, etc.)

---

## Ejecución del servidor

1. Compilar el proyecto:
   javac ServidorWeb.java SolicitudHttp.java

2. Ejecutar el servidor:
    java ServidorWeb

El servidor escuchará por defecto en el puerto configurado en el código (por ejemplo, 6789).

Desde un navegador web, acceder a:
http://localhost:6789/index.html


### Notas
El servidor está diseñado únicamente para fines académicos.
Solo se soporta el método HTTP GET.
El manejo de múltiples clientes se realiza mediante hilos independientes.

Autor: XImena Gomez Gomez A00403752
Proyecto desarrollado como parte de un ejercicio académico de la clase Compunet II para comprender el funcionamiento interno de un servidor web y el protocolo HTTP.