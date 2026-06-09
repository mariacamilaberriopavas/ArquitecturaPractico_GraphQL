package com.grupo61.historias.dto;

import lombok.Data;

@Data
public class HistoriaClinicaInput {
    private PacienteInput paciente;
    private DoctorInput doctor;
    private String motivoConsulta;
    private String diagnostico;
    private String tratamiento;
    private String fecha;
}
