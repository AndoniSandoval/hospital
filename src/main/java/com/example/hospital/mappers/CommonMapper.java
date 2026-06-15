package com.example.hospital.mappers;

public interface CommonMapper <RQ,RS,E>{
    E requestAEntidad(RQ request);
    RS entidadAResponse (E request);
}
