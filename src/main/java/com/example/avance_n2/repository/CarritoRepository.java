package com.example.avance_n2.repository;

import com.example.avance_n2.models.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CarritoRepository
        extends JpaRepository<Carrito, Integer> {

    List<Carrito> findByUsuario_IdUsuario(Integer idUsuario);

    // Si por un doble clic quedaron dos carritos "Activo" para el mismo
    // usuario, una consulta que espera un solo resultado falla con error 500.
    // Por eso siempre tomamos el carrito activo más reciente.
    Optional<Carrito> findFirstByUsuario_IdUsuarioAndEstadoCarritoOrderByIdCarritoDesc(
        Integer idUsuario,
        Carrito.EstadoCarrito estadoCarrito
    );

    default Optional<Carrito> findByUsuario_IdUsuarioAndEstadoCarrito(
            Integer idUsuario,
            Carrito.EstadoCarrito estadoCarrito) {

        return findFirstByUsuario_IdUsuarioAndEstadoCarritoOrderByIdCarritoDesc(
            idUsuario, estadoCarrito);
    }
}
