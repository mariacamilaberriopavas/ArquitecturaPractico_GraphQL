package com.grupo61.historias.dto;

import lombok.Data;

@Data
public class PacienteInput {
    private String nombre;
    private String apellido;
    private String cedula;
    private Integer edad;
    private String genero;
}
