package com.example.hospital.entities;

import com.example.hospital.enums.Disponibilidad;
import com.example.hospital.enums.Especialidad;
import com.example.hospital.enums.EstadoRegistro;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Table(name = "MEDICOS")
public class Medico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_MEDICO")
    private Long id;

    @Column(name = "NOMBRE", length = 50, nullable = false)
    private String nombre;

    @Column(name = "APELLIDO_PATERNO", length = 50, nullable = false)
    private String apellidoPaterno;

    @Column(name = "APELLIDO_MATERNO", length = 50, nullable = false)
    private String apellidoMaterno;

    @Column(name = "EDAD", nullable = false) //declarar tamanio
    private  Integer edad;

    @Column(name = "EMAIL", length = 100, nullable = false)
    private  String email;

    @Column(name = "TELEFONO", length = 10, nullable = false)
    private String telefono;

    @Column(name = "CEDULA_PROFESIONAL",length = 12, nullable = false)
    private  String cedulaProfesional;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESPECIALIDAD", length = 30, nullable = false)
    private Especialidad especialidad;

    @Enumerated(EnumType.STRING)
    @Column(name = "DISPONIBILIDAD", length = 30, nullable = false)
    private Disponibilidad disponibilidad;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO_REGISTRO", length = 30, nullable = false)
    private EstadoRegistro estadoRegistro;
}
