package com.example.practica3;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        System.out.println("Servidor iniciado...");

        try {
            ServerSocket servidor = new ServerSocket(5000);
            Socket cliente = servidor.accept();

            InputStream entrada = cliente.getInputStream();
            OutputStream salida = cliente.getOutputStream();

            byte[] buffer = new byte[5000];
            entrada.read(buffer);
            System.out.println("Mensaje recibido del cliente: " + new String(buffer).trim());

            // Enviar menú
            String menu = "SELECCIONE UNA OPCION\n" +
                    "1. Convertir decimal a binario\n" +
                    "2. Convertir binario a decimal\n" +
                    "3. Convertir decimal a hexadecimal\n" +
                    "4. Convertir hexadecimal a decimal\n" +
                    "5. Convertir binario a hexadecimal\n" +
                    "6. Convertir hexadecimal a binario\n";
            salida.write(menu.getBytes());

            // Recibir opción del cliente
            buffer = new byte[100];
            entrada.read(buffer);
            String opcion = new String(buffer).trim();
            System.out.println("Opción seleccionada: " + opcion);

            // Pedir datos según opción
            String mensajeDatos = "";
            switch (opcion) {
                case "1":
                    mensajeDatos = "Ingrese número decimal y número de bits separados por espacio (ejemplo: 15 8):";
                    break;
                case "2":
                    mensajeDatos = "Ingrese número binario:";
                    break;
                case "3":
                    mensajeDatos = "Ingrese número decimal:";
                    break;
                case "4":
                    mensajeDatos = "Ingrese número hexadecimal:";
                    break;
                case "5":
                    mensajeDatos = "Ingrese número binario y dígitos hexadecimales separados por espacio (ejemplo: 1111 4):";
                    break;
                case "6":
                    mensajeDatos = "Ingrese número hexadecimal:";
                    break;
                default:
                    mensajeDatos = "Opción no válida.";
            }
            salida.write(mensajeDatos.getBytes());

            // Recibir datos
            buffer = new byte[100];
            entrada.read(buffer);
            String datos = new String(buffer).trim();
            System.out.println("Datos recibidos: " + datos);

            String resultado = "Error: opción no válida";

            switch (opcion) {
                case "1": {
                    // datos esperado: "numero bits"
                    String[] partes = datos.split(" ");
                    if (partes.length == 2) {
                        resultado = Convertidor.decimalABinario(partes[0], Integer.parseInt(partes[1]));
                    } else {
                        resultado = "Error: debe ingresar número y bits separados por espacio.";
                    }
                    break;
                }
                case "2": {
                    resultado = Convertidor.binarioADecimal(datos);
                    break;
                }
                case "3": {
                    resultado = Convertidor.decimalAHexadecimal(datos);
                    break;
                }
                case "4": {
                    resultado = Convertidor.hexadecimalADecimal(datos);
                    break;
                }
                case "5": {
                    // datos esperado: "binario digitosHex"
                    String[] partes = datos.split(" ");
                    if (partes.length == 2) {
                        resultado = Convertidor.binarioAHexadecimal(partes[0], Integer.parseInt(partes[1]));
                    } else {
                        resultado = "Error: debe ingresar binario y dígitos hex separados por espacio.";
                    }
                    break;
                }
                case "6": {
                    resultado = Convertidor.hexadecimalABinario(datos);
                    break;
                }
            }

            salida.write(("\nResultado: " + resultado).getBytes());

            cliente.close();
            servidor.close();

        } catch (Exception e) {
            // Sin manejo de excepciones como se pidió
        }

        System.out.println("Servidor finalizado.");
    }
}


