package com.veterinaria.api.configuracion;

import com.veterinaria.api.modelo.Servicio;
import com.veterinaria.api.repositorio.ServicioRepositorio;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class CargaDatos implements CommandLineRunner {

    private final ServicioRepositorio servicioRepositorio;

    public CargaDatos(ServicioRepositorio servicioRepositorio) {
        this.servicioRepositorio = servicioRepositorio;
    }

    @Override
    public void run(String... argumentos) {
        String[] nombres = {"esterilizacion", "corte uñas", "vacunacion"};
        String[] codigos = {"am001", "am045", "am300"};
        int[] costos = {350000, 100000, 250000};
        LocalDate fechaInicio = LocalDate.of(2026, 1, 2);

        Random aleatorio = new Random(42);
        List<Servicio> listaServicios = new ArrayList<>();

        for (int i = 0; i < 100; i++) {
            int indice = aleatorio.nextInt(3);
            String nombre = nombres[aleatorio.nextInt(3)];
            int costo = costos[aleatorio.nextInt(3)];
            String codigo = codigos[aleatorio.nextInt(3)];
            LocalDate fecha = fechaInicio.plusDays(aleatorio.nextInt(60));

            listaServicios.add(new Servicio(nombre, costo, codigo, fecha));
        }

        servicioRepositorio.saveAll(listaServicios);
    }
}
