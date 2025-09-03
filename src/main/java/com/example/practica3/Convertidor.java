package com.example.practica3;

public class Convertidor {

    // 1. Decimal a Binario con bits fijos (padding a la izquierda)
    public static String decimalABinario(String decimalStr, int bits) {
        int decimal = Integer.parseInt(decimalStr);
        String binario = Integer.toBinaryString(decimal);
        // Rellenar con ceros a la izquierda si hace falta
        return String.format("%" + bits + "s", binario).replace(' ', '0');
    }

    // 5. Binario a Hexadecimal con dígitos hexadecimales fijos (padding a la izquierda)
    public static String binarioAHexadecimal(String binarioStr, int digitosHex) {
        int decimal = Integer.parseInt(binarioStr, 2);
        String hex = Integer.toHexString(decimal).toUpperCase();
        // Rellenar con ceros a la izquierda si hace falta
        return String.format("%" + digitosHex + "s", hex).replace(' ', '0');
    }

    // Resto de funciones sin cambio

    // 2. Binario a Decimal
    public static String binarioADecimal(String binarioStr) {
        int decimal = Integer.parseInt(binarioStr, 2);
        return Integer.toString(decimal);
    }

    // 3. Decimal a Hexadecimal
    public static String decimalAHexadecimal(String decimalStr) {
        int decimal = Integer.parseInt(decimalStr);
        return Integer.toHexString(decimal).toUpperCase();
    }

    // 4. Hexadecimal a Decimal
    public static String hexadecimalADecimal(String hexStr) {
        int decimal = Integer.parseInt(hexStr, 16);
        return Integer.toString(decimal);
    }

    // 6. Hexadecimal a Binario
    public static String hexadecimalABinario(String hexStr) {
        int decimal = Integer.parseInt(hexStr, 16);
        return Integer.toBinaryString(decimal);
    }
}

