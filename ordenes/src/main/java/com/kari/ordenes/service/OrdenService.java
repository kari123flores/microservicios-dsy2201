package com.kari.ordenes.service;

import com.kari.ordenes.model.OrdenCompra;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrdenService {

    private final List<OrdenCompra> ordenes = new ArrayList<>();

    public OrdenService() {
        ordenes.add(new OrdenCompra(1, "Ana", "Alimento para perro", 2, 18990, "PENDIENTE"));
        ordenes.add(new OrdenCompra(2, "Luis", "Arena sanitaria", 1, 8990, "PROCESADA"));
        ordenes.add(new OrdenCompra(3, "Carla", "Juguete para gato", 3, 4990, "ENVIADA"));
        ordenes.add(new OrdenCompra(4, "Pedro", "Correa", 1, 12990, "PENDIENTE"));
        ordenes.add(new OrdenCompra(5, "Sofía", "Shampoo para mascota", 2, 6990, "PROCESADA"));
        ordenes.add(new OrdenCompra(6, "Diego", "Cama para perro", 1, 24990, "ENVIADA"));
        ordenes.add(new OrdenCompra(7, "Valentina", "Snack para gato", 4, 2990, "PENDIENTE"));
        ordenes.add(new OrdenCompra(8, "Martín", "Cepillo", 1, 5990, "PROCESADA"));
    }

    public List<OrdenCompra> obtenerTodas() {
        return ordenes;
    }

    public OrdenCompra obtenerPorId(int id) {
        for (OrdenCompra orden : ordenes) {
            if (orden.getId() == id) {
                return orden;
            }
        }
        return null;
    }

    public String obtenerEstado(int id) {
        OrdenCompra orden = obtenerPorId(id);
        if (orden != null) {
            return orden.getEstado();
        }
        return null;
    }

    public String crearOrden(OrdenCompra orden) {
        if (orden.getCliente() == null || orden.getCliente().trim().isEmpty()) {
            return "El cliente es obligatorio";
        }
        if (orden.getProducto() == null || orden.getProducto().trim().isEmpty()) {
            return "El producto es obligatorio";
        }
        if (orden.getCantidad() <= 0) {
            return "La cantidad debe ser mayor a 0";
        }
        if (orden.getPrecioUnitario() <= 0) {
            return "El precio unitario debe ser mayor a 0";
        }

        orden.setId(ordenes.size() + 1);
        if (orden.getEstado() == null || orden.getEstado().trim().isEmpty()) {
            orden.setEstado("PENDIENTE");
        }

        ordenes.add(orden);
        return "Orden creada correctamente";
    }
}