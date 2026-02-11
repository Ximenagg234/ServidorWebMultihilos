import java.io.*;
import java.net.*;
import java.util.*;
import java.nio.charset.StandardCharsets;

final class SolicitudHttp implements Runnable {

    final static String CRLF = "\r\n";
    Socket socket;

    public SolicitudHttp(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            proceseSolicitud();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private void proceseSolicitud() throws Exception {

        BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
        );

        BufferedOutputStream out = new BufferedOutputStream(
                socket.getOutputStream()
        );

        // Línea de solicitud
        String lineaSolicitud = in.readLine();
        System.out.println(lineaSolicitud);

        // Headers
        String linea;
        while ((linea = in.readLine()) != null && !linea.isEmpty()) {
        System.out.println(linea);
        }

        // Extrae archivo DESDE lineaSolicitud
        StringTokenizer partesLinea = new StringTokenizer(lineaSolicitud);
        String method = partesLinea.nextToken(); // GET
        String nombreArchivo = partesLinea.nextToken(); // /index.html
        nombreArchivo = "." + nombreArchivo;

        InputStream inputStream;
        File file;

        try {
            inputStream = ClassLoader.getSystemResourceAsStream(nombreArchivo.substring(2));
            file = new File(ClassLoader.getSystemResource(nombreArchivo.substring(2)).toURI());

            String lineaDeEstado = "HTTP/1.0 200 OK" + CRLF;
            String lineaHeader = "Content-Type: " + contentType(nombreArchivo) + CRLF;
            lineaHeader += "Content-Length: " + file.length() + CRLF;
            lineaHeader += "Connection: close" + CRLF;
            lineaHeader += CRLF;

            enviarString(lineaDeEstado, out);
            enviarString(lineaHeader, out);
            enviarBytes(inputStream, out);

        } catch (Exception e) {

            String lineaDeEstado = "HTTP/1.0 404 Not Found" + CRLF;
            String lineaHeader = "Content-Type: text/html" + CRLF;
            lineaHeader += "Connection: close" + CRLF + CRLF;

            InputStream errorStream =
                    ClassLoader.getSystemResourceAsStream("404.html");

            enviarString(lineaDeEstado, out);
            enviarString(lineaHeader, out);
            enviarBytes(errorStream, out);
        }

        out.flush();
        in.close();
        out.close();
        socket.close();
    }

    private static void enviarString(String line, OutputStream os) throws Exception {
        os.write(line.getBytes(StandardCharsets.UTF_8));
    }

    private static void enviarBytes(InputStream fis, OutputStream os) throws Exception {
        byte[] buffer = new byte[1024];
        int bytes;
        while ((bytes = fis.read(buffer)) != -1) {
            os.write(buffer, 0, bytes);
        }
    }

    private static String contentType(String nombreArchivo) {
        if (nombreArchivo.endsWith(".htm") || nombreArchivo.endsWith(".html")) {
            return "text/html";
        }
        if (nombreArchivo.endsWith(".jpg")) {
            return "image/jpeg";
        }
        if (nombreArchivo.endsWith(".gif")) {
            return "image/gif";
        }
        return "application/octet-stream";
    }
}
