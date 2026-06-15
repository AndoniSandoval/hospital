package com.example.hospital.repositories;

import com.example.hospital.entities.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    boolean existsByEmailIgnoreCase(String email);
    boolean existsByTelefono(String telefono);
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
    boolean existsByTelefonoAndIdNot(String telefono, Long id);
}
