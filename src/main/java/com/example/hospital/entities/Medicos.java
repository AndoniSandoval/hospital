package com.example.hospital.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Table(name = "MEDICOS")
public class Medicos {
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

    @Column(name = "TELEFONO",length = 20, nullable = false)
    private  String telefono;

    @Column(name = "CEDULA_PROFESIONAL",length = 12, nullable = false)
    private  String cedulaProfesional;

    @Column(name = "ESPECIALIDAD",length = 30, nullable = false)
    private  String especialidad;

    @Column(name = "DISPONIBILIDAD",length = 30, nullable = false)
    private  String disponibilidad;

    @Column(name = "ESTADO_REGISTRO",length = 30, nullable = false)
    private  String estadoRegistro;

}
