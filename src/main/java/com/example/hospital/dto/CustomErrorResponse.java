package com.example.hospital.dto;

public record CustomErrorResponse(
        int codigo,
        String mensaje
) {
}
