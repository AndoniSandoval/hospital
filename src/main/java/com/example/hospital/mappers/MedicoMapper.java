package com.example.hospital.mappers;

import com.example.hospital.dto.medicos.MedicoRequest;
import com.example.hospital.dto.medicos.MedicoResponse;
import com.example.hospital.entities.Medico;

public class MedicoMapper implements CommonMapper<MedicoRequest, MedicoResponse, Medico>{

    @Override
    public Medico requestAEntidad (MedicoRequest request){
        if (request == null) return null;

        return Medico.builder()
                .nombre(request.nombre().trim())
                .apellidoPaterno(request.apellidoPaterno().trim())
                .apellidoMaterno(request.apellidoMaterno().trim())
                .email(request.email().trim())
                .telefono(request.telefono().trim())
                .build();
    }

    @Override
    public MedicoResponse entidadAResponse (Medico entidad){
        if (entidad == null) return null;

        return new MedicoResponse(
                entidad.getId(),
                String.join(" ",
                                entidad.getNombre(),
                                entidad.getApellidoPaterno(),
                                entidad.getApellidoMaterno()),
                entidad.getEdad(),
                entidad.getEmail(),
                entidad.getTelefono(),
                entidad.getCedulaProfesional(),
                entidad.getEspecialidad(),
                entidad.getDisponibilidad(),
                entidad.getEstadoRegistro()
        );
    }

}
