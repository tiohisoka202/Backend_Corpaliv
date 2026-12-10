package com.corpaliv.contenidos.config;

import com.corpaliv.contenidos.model.ServicioInclusion;
import com.corpaliv.contenidos.repository.ServicioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(ServicioRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new ServicioInclusion("Taller de Estimulación Multisensorial", "Espacios adaptados para potenciar habilidades cognitivas y motoras.", "PROGRAMA", true));
                repo.save(new ServicioInclusion("Inclusión Laboral Asistida", "Acompañamiento en la inserción de puestos de trabajo accesibles.", "ALBA_LAB", true));
                repo.save(new ServicioInclusion("Capacitación Alba Lab", "Formación práctica en herramientas tecnológicas e innovación social.", "CAPACITACION", true));
                repo.save(new ServicioInclusion("Apoyo Familiar Integral", "Orientación y contención para las familias de los participantes.", "PROGRAMA", true));
            }
        };
    }
}