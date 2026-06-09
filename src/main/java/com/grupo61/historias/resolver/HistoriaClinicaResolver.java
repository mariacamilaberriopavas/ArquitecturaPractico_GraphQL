package com.grupo61.historias.resolver;

import com.grupo61.historias.dto.HistoriaClinicaInput;
import com.grupo61.historias.entity.HistoriaClinica;
import com.grupo61.historias.service.HistoriaClinicaService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HistoriaClinicaResolver {

    private final HistoriaClinicaService service;

    @QueryMapping
    public HistoriaClinica historiaClinicaPorCedula(@Argument String cedula) {
        return service.buscarPorCedula(cedula).orElse(null);
    }

    @QueryMapping
    public List<HistoriaClinica> todasLasHistorias() {
        return service.listarTodas();
    }

    @MutationMapping
    public HistoriaClinica registrarHistoriaClinica(@Argument HistoriaClinicaInput input) {
        return service.registrar(input);
    }
}
