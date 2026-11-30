package com.alejandro.almacen.utils;

import com.alejandro.almacen.exceptions.DatoInvalidoException;

public class StringCustomUtils {
    public static boolean esNuloOVacio(String texto) {
        return texto == null || texto.isBlank();
    }

    public static void validarNoVacio(String texto, String mensaje) {
        if (esNuloOVacio(texto)) {
            throw new DatoInvalidoException(mensaje);
        }
    }

    public static void validarTamanio(String texto, Integer min, Integer max, String mensaje) {
        validarNoVacio(texto, mensaje);

        if (texto.length() < min || texto.length() > max)
            throw new DatoInvalidoException(mensaje);
    }

    public static String normalizarTexto(String texto){
        return texto.toLowerCase()
                .replace("á", "a").replace("é", "e")
                .replace("í", "i").replace("ó", "o")
                .replace("ú", "u").replace("ü", "u")
                .replace("ñ", "n");
    }
}
