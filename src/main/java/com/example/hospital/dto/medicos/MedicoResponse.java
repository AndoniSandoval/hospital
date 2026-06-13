package com.example.hospital.dto.medicos;

public record MedicoResponse(
        Long id,
        String nombre,
        String apellidoPaterno,
        String apellidoMaterno,
        Integer edad,
        String email,
        String cedulaProfesional,
        String especialidad,
        String disponibilidad,
        String estadoRegistro
) {
}
