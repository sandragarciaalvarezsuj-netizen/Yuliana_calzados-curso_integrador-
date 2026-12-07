package com.example.avance_n2.controllers;

import com.example.avance_n2.models.Carrito;
import com.example.avance_n2.models.DetalleCarrito;
import com.example.avance_n2.services.CarritoService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

/**
 * API REST del carrito de compras (agregar, quitar y listar productos del carrito del cliente).
 */
@RestController
@RequestMapping("/api/carrito/{idUsuario}")
public class CarritoApiController {

    private static final Logger LOG =
            LoggerFactory.getLogger(CarritoApiController.class);

    private final CarritoService carritoService;

    public CarritoApiController(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    // Consultar los productos del carrito
    @GetMapping
    public List<Map<String, Object>> listar(
            @PathVariable Integer idUsuario) {

        List<DetalleCarrito> detalles =
                carritoService.listarDetalles(idUsuario);

        List<Map<String, Object>> resultado = new ArrayList<>();

        for (DetalleCarrito detalle : detalles) {
            try {
                resultado.add(convertir(detalle));
            } catch (RuntimeException e) {
                // Un producto o variación borrada no debe romper todo el carrito.
                LOG.warn("Se omitió el detalle de carrito {} del usuario {}: {}",
                        detalle.getIdDetalleCarrito(), idUsuario, e.toString());
            }
        }

        return resultado;
    }

    private Map<String, Object> convertir(DetalleCarrito detalle) {

        Map<String, Object> datos = new LinkedHashMap<>();
        var variacion = detalle.getVariacion();
        var producto = variacion.getProducto();
        BigDecimal precio = producto.getPrecioVenta() != null
                ? producto.getPrecioVenta()
                : BigDecimal.ZERO;
        int cantidad = detalle.getCantidad() != null
                ? detalle.getCantidad()
                : 0;

        datos.put("idDetalle", detalle.getIdDetalleCarrito());
        datos.put("idVariacion", variacion.getIdVariacion());
        datos.put("idProducto", producto.getIdProducto());
        datos.put("modelo", producto.getModeloProd());
        datos.put("imagen", producto.getImagenProd());
        datos.put("precio", precio);
        datos.put("talla", variacion.getTalla());
        datos.put("color", variacion.getColorPv());
        datos.put("cantidad", cantidad);
        datos.put("subtotal", precio.multiply(BigDecimal.valueOf(cantidad)));

        return datos;
    }

    // Agregar un producto al carrito
    @PostMapping("/productos")
    public Map<String, Object> agregar(
            @PathVariable Integer idUsuario,
            @RequestBody SolicitudProducto solicitud) {

        Carrito carrito = carritoService.agregarProducto(
                idUsuario,
                solicitud.getIdProducto(),
                solicitud.getCantidad(),
                solicitud.getTalla(),
                solicitud.getColor()
        );

        return Map.of(
                "mensaje", "Producto agregado al carrito",
                "idCarrito", carrito.getIdCarrito()
        );
    }

    // Consultar el total del carrito
    @GetMapping("/total")
    public BigDecimal total(@PathVariable Integer idUsuario) {
        return carritoService.calcularTotal(idUsuario);
    }

    // Actualizar la cantidad de un producto
    @PutMapping("/productos/{idDetalle}")
    public Map<String, String> actualizar(
            @PathVariable Integer idUsuario,
            @PathVariable Integer idDetalle,
            @RequestParam Integer cantidad) {

        carritoService.actualizarCantidad(
                idUsuario, idDetalle, cantidad);

        return Map.of(
                "mensaje", "Cantidad actualizada correctamente");
    }

    // Eliminar un producto del carrito
    @DeleteMapping("/productos/{idDetalle}")
    public Map<String, String> eliminar(
            @PathVariable Integer idUsuario,
            @PathVariable Integer idDetalle) {

        carritoService.eliminarProducto(idUsuario, idDetalle);

        return Map.of(
                "mensaje", "Producto eliminado del carrito");
    }

    // Datos que recibe el backend al agregar un producto
    public static class SolicitudProducto {

        private Integer idProducto;
        private Integer cantidad;
        private String talla;
        private String color;

        public Integer getIdProducto() {
            return idProducto;
        }

        public void setIdProducto(Integer idProducto) {
            this.idProducto = idProducto;
        }

        public Integer getCantidad() {
            return cantidad;
        }

        public void setCantidad(Integer cantidad) {
            this.cantidad = cantidad;
        }

        public String getTalla() {
            return talla;
        }

        public void setTalla(String talla) {
            this.talla = talla;
        }

        public String getColor() {
            return color;
        }

        public void setColor(String color) {
            this.color = color;
        }
    }
}