package com.kari.citas.controller;

import com.kari.citas.model.CitaMedica;
import com.kari.citas.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @GetMapping
    public List<CitaMedica> obtenerTodas() {
        return citaService.obtenerTodas();
    }

    @PostMapping
    public String crearCita(@RequestBody CitaMedica cita) {
        return citaService.crearCita(cita);
    }

    @PutMapping("/{id}/cancelar")
    public String cancelarCita(@PathVariable int id) {
        return citaService.cancelarCita(id);
    }

    @GetMapping("/disponibilidad")
    public String consultarDisponibilidad(@RequestParam String medico, @RequestParam String fecha) {
        return citaService.consultarDisponibilidad(medico, fecha);
    }
}