package com.alejandro.almacen.services.productos;


import com.alejandro.almacen.dto.productos.ProductoRequest;
import com.alejandro.almacen.dto.productos.ProductoResponse;
import com.alejandro.almacen.entities.Producto;
import com.alejandro.almacen.enums.Categoria;
import com.alejandro.almacen.exceptions.DatoInvalidoException;
import com.alejandro.almacen.exceptions.RecursoNoEncontradoException;
import com.alejandro.almacen.mappers.ProductoMapper;
import com.alejandro.almacen.repositories.ProductoRepository;
import com.alejandro.almacen.utils.StringCustomUtils;
import com.alejandro.almacen.utils.ValoresNumericosUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;


    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listar(String nombre, String categoria, BigDecimal precioMin, BigDecimal precioMax) {

        log.info("Listando todos los productos...");

        validarRangoPrecios(precioMin, precioMax);

        Categoria categoriaFiltro = StringCustomUtils.esNuloOVacio(categoria)
                ? null
                : Categoria.obtenerCategoriaPorDescripcion(categoria.trim());

        String nombreFiltro = StringCustomUtils.esNuloOVacio(nombre)
                ? null
                : nombre.trim();


        return productoRepository.listar(nombreFiltro, categoriaFiltro, precioMin, precioMax)
                .stream()
                .map(productoMapper::entidadAResponse)
                .toList();
    }

    private void validarRangoPrecios(BigDecimal precioMin, BigDecimal precioMax) {
        if (precioMin != null) {
            ValoresNumericosUtils.validarBigDecimalPositivo(
                    precioMin, "El precio mínimo debe ser positivo");
        }

        if (precioMax != null) {
            ValoresNumericosUtils.validarBigDecimalPositivo(
                    precioMax, "El precio máximo debe ser positivo");
        }

        if (precioMin != null && precioMax != null
                && precioMin.compareTo(precioMax) >= 0) {
            throw new DatoInvalidoException(
                    "El precio mínimo debe ser menor que el precio máximo");
        }
    }


    @Override
    @Transactional(readOnly = true)
    public ProductoResponse obtenerPorId(Long id) {
        return productoMapper.entidadAResponse(obtenerProductoOException(id));
    }


    @Override
    public ProductoResponse registrar(ProductoRequest request) {

        log.info("Registrando nuevo producto...");
        Producto producto = productoMapper.requestAEntidad(
                request,
                Categoria.obtenerCategoriaPorDescripcion(request.categoria().trim()));

        productoRepository.saveAndFlush(producto);

        log.info("Nuevo producto {} registrado", producto.getNombre());
        return productoMapper.entidadAResponse(producto);
    }

    @Override
    public ProductoResponse actualizar(ProductoRequest request, Long id) {
        Producto producto = obtenerProductoOException(id);
        log.info("Actualizando producto con id: {}", id);

        producto.actualizar(
                request.nombre().trim(),
                Categoria.obtenerCategoriaPorDescripcion(request.categoria().trim()),
                request.precio(),
                request.cantidad());
        productoRepository.saveAndFlush(producto);
        log.info("Producto con id: {}  actualizado", id);

        return productoMapper.entidadAResponse(producto);
    }

    @Override
    public void eliminar(Long id) {
        Producto producto = obtenerProductoOException(id);

        log.info("Eliminando producto con id: {}", id);

        productoRepository.delete(producto);
        productoRepository.flush();

        log.info("Producto con id {} eliminado", id);
    }




    private Producto obtenerProductoOException(Long id) {

        log.info("Buscando producto con id: {}", id);

        return productoRepository.findById(id).orElseThrow(
                () -> new RecursoNoEncontradoException(
                        "Producto no encontrado con id: " + id));

    }
}
