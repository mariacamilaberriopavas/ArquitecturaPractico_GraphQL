package com.grupo61.historias.repository;

import com.grupo61.historias.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    Optional<Doctor> findByCedulaProfesional(String cedulaProfesional);
}
