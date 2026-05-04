package com.veterinaria.api.servicio;

import com.veterinaria.api.modelo.Servicio;
import com.veterinaria.api.repositorio.ServicioRepositorio;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ServicioServicio {

    private final ServicioRepositorio servicioRepositorio;

    public ServicioServicio(ServicioRepositorio servicioRepositorio) {
        this.servicioRepositorio = servicioRepositorio;
    }

    public List<Servicio> obtenerTodos() {
        return servicioRepositorio.findAll();
    }

    public Optional<Servicio> obtenerPorId(Long id) {
        return servicioRepositorio.findById(id);
    }

    public Servicio guardar(Servicio servicio) {
        return servicioRepositorio.save(servicio);
    }

    public void eliminar(Long id) {
        servicioRepositorio.deleteById(id);
    }
}
