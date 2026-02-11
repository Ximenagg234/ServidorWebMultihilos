import java.io.*;
import java.net.*;

public final class ServidorWeb {

    public static void main(String argv[]) throws Exception {

        int puerto = 6789;

        // Crea el socket del servidor
        ServerSocket socketServidor = new ServerSocket(puerto);

        System.out.println("Servidor escuchando en el puerto " + puerto);

        // Escucha indefinidamente
        while (true) {

            // Espera una conexión TCP
            Socket socketConexion = socketServidor.accept();

            // Construye el objeto para procesar la solicitud HTTP
            SolicitudHttp solicitud = new SolicitudHttp(socketConexion);

            // Crea un nuevo hilo
            Thread hilo = new Thread(solicitud);

            // Inicia el hilo
            hilo.start();
        }
    }
}
