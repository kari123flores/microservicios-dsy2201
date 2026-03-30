package com.kari.ordenes.controller;

import com.kari.ordenes.model.OrdenCompra;
import com.kari.ordenes.service.OrdenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordenes")
public class OrdenController {

    @Autowired
    private OrdenService ordenService;

    @GetMapping
    public List<OrdenCompra> obtenerTodas() {
        return ordenService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public Object obtenerPorId(@PathVariable int id) {
        OrdenCompra orden = ordenService.obtenerPorId(id);
        if (orden == null) {
            return "Orden no encontrada";
        }
        return orden;
    }

    @GetMapping("/{id}/estado")
    public String obtenerEstado(@PathVariable int id) {
        String estado = ordenService.obtenerEstado(id);
        if (estado == null) {
            return "Orden no encontrada";
        }
        return estado;
    }

    @PostMapping
    public String crearOrden(@RequestBody OrdenCompra orden) {
        return ordenService.crearOrden(orden);
    }
}