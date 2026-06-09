package com.grupo61.historias.service;

import com.grupo61.historias.dto.HistoriaClinicaInput;
import com.grupo61.historias.entity.Doctor;
import com.grupo61.historias.entity.HistoriaClinica;
import com.grupo61.historias.entity.Paciente;
import com.grupo61.historias.repository.DoctorRepository;
import com.grupo61.historias.repository.HistoriaClinicaRepository;
import com.grupo61.historias.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HistoriaClinicaService {

    private final HistoriaClinicaRepository historiaClinicaRepository;
    private final PacienteRepository pacienteRepository;
    private final DoctorRepository doctorRepository;

    public Optional<HistoriaClinica> buscarPorCedula(String cedula) {
        return historiaClinicaRepository.findByPaciente_Cedula(cedula);
    }

    public List<HistoriaClinica> listarTodas() {
        return historiaClinicaRepository.findAll();
    }

    @Transactional
    public HistoriaClinica registrar(HistoriaClinicaInput input) {
        // Reutilizar paciente si ya existe, si no crear uno nuevo
        Paciente paciente = pacienteRepository
                .findByCedula(input.getPaciente().getCedula())
                .orElseGet(() -> Paciente.builder()
                        .nombre(input.getPaciente().getNombre())
                        .apellido(input.getPaciente().getApellido())
                        .cedula(input.getPaciente().getCedula())
                        .edad(input.getPaciente().getEdad())
                        .genero(input.getPaciente().getGenero())
                        .build());
        paciente = pacienteRepository.save(paciente);

        // Reutilizar doctor si ya existe, si no crear uno nuevo
        Doctor doctor = doctorRepository
                .findByCedulaProfesional(input.getDoctor().getCedulaProfesional())
                .orElseGet(() -> Doctor.builder()
                        .nombre(input.getDoctor().getNombre())
                        .cedulaProfesional(input.getDoctor().getCedulaProfesional())
                        .especialidad(input.getDoctor().getEspecialidad())
                        .build());
        doctor = doctorRepository.save(doctor);

        HistoriaClinica historia = HistoriaClinica.builder()
                .paciente(paciente)
                .doctor(doctor)
                .motivoConsulta(input.getMotivoConsulta())
                .diagnostico(input.getDiagnostico())
                .tratamiento(input.getTratamiento())
                .fecha(LocalDate.parse(input.getFecha()))
                .build();

        return historiaClinicaRepository.save(historia);
    }
}
