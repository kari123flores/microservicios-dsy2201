package com.kari.citas.service;

import com.kari.citas.model.CitaMedica;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CitaService {

    private final List<CitaMedica> citas = new ArrayList<>();

    public CitaService() {
        citas.add(new CitaMedica(1, "Ana López", "Dr. Pérez", "Medicina General", "2026-03-29", "09:00", "PROGRAMADA"));
        citas.add(new CitaMedica(2, "Luis Soto", "Dra. Ramírez", "Pediatría", "2026-03-29", "10:00", "PROGRAMADA"));
        citas.add(new CitaMedica(3, "Carla Díaz", "Dr. Pérez", "Medicina General", "2026-03-29", "11:00", "PROGRAMADA"));
        citas.add(new CitaMedica(4, "Pedro Rojas", "Dra. Torres", "Dermatología", "2026-03-30", "09:30", "PROGRAMADA"));
        citas.add(new CitaMedica(5, "Sofía Castro", "Dr. Morales", "Traumatología", "2026-03-30", "10:30", "PROGRAMADA"));
        citas.add(new CitaMedica(6, "Diego Vera", "Dra. Ramírez", "Pediatría", "2026-03-30", "12:00", "PROGRAMADA"));
        citas.add(new CitaMedica(7, "Valentina Fuentes", "Dr. Pérez", "Medicina General", "2026-03-31", "08:30", "PROGRAMADA"));
        citas.add(new CitaMedica(8, "Martín Silva", "Dra. Torres", "Dermatología", "2026-03-31", "11:30", "PROGRAMADA"));
    }

    public List<CitaMedica> obtenerTodas() {
        return citas;
    }

    public String crearCita(CitaMedica cita) {
        if (cita.getPaciente() == null || cita.getPaciente().trim().isEmpty()) {
            return "El nombre del paciente es obligatorio";
        }
        if (cita.getMedico() == null || cita.getMedico().trim().isEmpty()) {
            return "El médico es obligatorio";
        }
        if (cita.getEspecialidad() == null || cita.getEspecialidad().trim().isEmpty()) {
            return "La especialidad es obligatoria";
        }
        if (cita.getFecha() == null || cita.getFecha().trim().isEmpty()) {
            return "La fecha es obligatoria";
        }
        if (cita.getHora() == null || cita.getHora().trim().isEmpty()) {
            return "La hora es obligatoria";
        }

        for (CitaMedica c : citas) {
            if (c.getMedico().equalsIgnoreCase(cita.getMedico())
                    && c.getFecha().equals(cita.getFecha())
                    && c.getHora().equals(cita.getHora())
                    && c.getEstado().equalsIgnoreCase("PROGRAMADA")) {
                return "El horario no está disponible para ese médico";
            }
        }

        cita.setId(citas.size() + 1);
        cita.setEstado("PROGRAMADA");
        citas.add(cita);
        return "Cita creada correctamente";
    }

    public String cancelarCita(int id) {
        for (CitaMedica cita : citas) {
            if (cita.getId() == id) {
                cita.setEstado("CANCELADA");
                return "Cita cancelada correctamente";
            }
        }
        return "Cita no encontrada";
    }

    public String consultarDisponibilidad(String medico, String fecha) {
        int ocupadas = 0;

        for (CitaMedica cita : citas) {
            if (cita.getMedico().equalsIgnoreCase(medico)
                    && cita.getFecha().equals(fecha)
                    && cita.getEstado().equalsIgnoreCase("PROGRAMADA")) {
                ocupadas++;
            }
        }

        if (ocupadas == 0) {
            return "Hay disponibilidad completa para " + medico + " en la fecha " + fecha;
        }

        return "El médico " + medico + " tiene " + ocupadas + " horario(s) ocupado(s) en la fecha " + fecha;
    }
}