package com.example.practica3;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        System.out.println("Cliente iniciado...");
        Scanner teclado = new Scanner(System.in);

        try {
            Socket socket = new Socket("localhost", 5000);

            InputStream entrada = socket.getInputStream();
            OutputStream salida = socket.getOutputStream();

            // Enviar saludo inicial
            String saludo = "Hola desde el cliente";
            salida.write(saludo.getBytes());

            // Leer menú
            byte[] buffer = new byte[1024];
            int bytesLeidos;
            String menu = "";

            while ((bytesLeidos = entrada.read(buffer)) != -1) {
                menu += new String(buffer, 0, bytesLeidos);
                if (menu.contains("6.")) {
                    break; // Leído el menú completo
                }
            }

            System.out.println(menu);

            // Elegir opción
            System.out.print("Ingrese el número de la opción que desea: ");
            String opcion = teclado.nextLine();
            salida.write(opcion.getBytes());

            // Leer mensaje para pedir datos
            buffer = new byte[1024];
            bytesLeidos = entrada.read(buffer);
            String mensajeDatos = new String(buffer, 0, bytesLeidos);
            System.out.println(mensajeDatos);

            // Pedir datos al usuario
            String datos = teclado.nextLine();
            salida.write(datos.getBytes());

            // Leer resultado
            buffer = new byte[1024];
            bytesLeidos = entrada.read(buffer);
            String resultado = new String(buffer, 0, bytesLeidos);
            System.out.println(resultado);

            socket.close();

        } catch (Exception e) {
            // Sin manejo de excepciones
        }

        System.out.println("Cliente finalizado.");
    }
}
