package com.example.hospital.service.medicos;

import com.example.hospital.dto.medicos.MedicoRequest;
import com.example.hospital.dto.medicos.MedicoResponse;
import com.example.hospital.entities.Medico;
import com.example.hospital.mappers.MedicoMapper;
import com.example.hospital.repositories.MedicoRepository;
import com.example.hospital.utils.ServiceUtils;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional
@Slf4j
public class MedicoServiceImpl implements MedicoService {

    private final MedicoRepository medicoRepository;
    private final MedicoMapper medicoMapper;

    @Override
    public List<MedicoResponse> listar() {
        log.info("Listado de todos los medicos solicitado");

        return medicoRepository.findAll()
                .stream()
                .map(medicoMapper::entidadAResponse)
                .toList();
    }

    @Override
    public MedicoResponse obtenerPorId(Long id) {
        log.info("Obteniendo medico con el id: {}", id);
        return medicoMapper.entidadAResponse(obtenerMedico(id));
    }

    @Override
    public MedicoResponse registar(MedicoRequest request) {
        log.info("Registrando nuevo maestro...");

        validarDatosUnicos(request);

        Medico medico = medicoMapper.requestAEntidad(request);
        medicoRepository.save(medico);

        log.info("Nuevo medico {} registrado", medico.getNombre());
        return medicoMapper.entidadAResponse(medico);
    }

    @Override
    public MedicoResponse actualizar(MedicoRequest request, Long id) {
        log.info("Actualizando maestro...");

        Medico medico = obtenerMedico(id);

        validarCambiosEnDatosUnicos(request, id);

        medico.actualizar(request.nombre(), request.apellidoPaterno(), request.apellidoMaterno(), request.email(), request.telefono());
        log.info("Medico {} actualizado correctamente", medico.getNombre());
        return null;
    }

    @Override
    public void eliminar(Long id) {
        Medico medico = obtenerMedico(id);
        log.info("Eliminando medico {}...", medico.getNombre());
        if (medicoRepository.existsByMedicoId) //codigo pendiente


    }

    private Medico obtenerMedico (Long id) {
        return ServiceUtils.obtenerEntidadOException(medicoRepository,id,Medico.class);
    }
}
