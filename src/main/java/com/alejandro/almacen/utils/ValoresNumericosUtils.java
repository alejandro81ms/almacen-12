package com.alejandro.almacen.utils;

import com.alejandro.almacen.exceptions.DatoInvalidoException;
import org.springframework.jdbc.core.DataClassRowMapper;

import java.math.BigDecimal;

public class ValoresNumericosUtils {

    public static <N extends Number> void validarNumeroRequerido(N numero, String mensaje){
        if (numero == null)
            throw new DatoInvalidoException(mensaje);
    }

    public static void validarEnteroPositivo(Integer numero, String mensaje){

        validarNumeroRequerido(numero, mensaje);

        if (numero <= 0)
            throw new DatoInvalidoException(mensaje);


    }



    public static void validarBigDecimalPositivo (BigDecimal numero, String mensaje){

        validarNumeroRequerido(numero, mensaje);

        if (numero.compareTo(BigDecimal.ZERO) <= 0)
            throw new DatoInvalidoException(mensaje);
    }


    public static int convertirAEntero(Long numero, String mensaje) {
        validarNumeroRequerido(numero, mensaje);

        try {
            return Math.toIntExact(numero);
        } catch (ArithmeticException e) {
            throw new DatoInvalidoException(mensaje);
        }
    }
}
