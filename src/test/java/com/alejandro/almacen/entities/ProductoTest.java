package com.alejandro.almacen.entities;

import com.alejandro.almacen.exceptions.DatoInvalidoException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ProductoTest {


    @Test
    void aumentarCantidad_debeIncrementarStock_cuandoCantidadEsPositiva() {
        // Arrange
        Producto producto = Producto.builder().cantidad(10).build();

        // Act
        producto.aumentarCantidad(5);

        // Assert
        assertThat(producto.getCantidad()).isEqualTo(15);
    }

    @Test
    void aumentarCantidad_debeLanzarExcepcion_cuandoCantidadEsNegativa() {
        // Arrange
        Producto producto = Producto.builder().cantidad(10).build();

        // Act + Assert
        assertThatThrownBy(() -> producto.aumentarCantidad(-3))
                .isInstanceOf(DatoInvalidoException.class)
                .hasMessage("La cantidad debe ser positiva");
    }


    @Test
    void descontarCantidad_debeReducirStock_cuandoHaySuficiente() {
        // Arrange
        Producto producto = Producto.builder().cantidad(10).build();

        // Act
        producto.descontarCantidad(4);

        // Assert
        assertThat(producto.getCantidad()).isEqualTo(6);
    }

    @Test
    void descontarCantidad_debeLanzarExcepcion_cuandoNoHaySuficienteStock() {
        // Arrange
        Producto producto = Producto.builder().cantidad(3).build();

        // Act + Assert
        assertThatThrownBy(() -> producto.descontarCantidad(10))
                .isInstanceOf(DatoInvalidoException.class)
                .hasMessage("La cantidad debe ser menor o igual a la cantidad actual");


    }



}
