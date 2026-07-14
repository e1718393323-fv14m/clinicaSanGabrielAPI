package com.uisrael.clinicaSanGabrielWeb.model.dto.response;

import lombok.Data;

@Data
public class EquipoResponseDTO {
    private Long id;
    private String codigo;
    private String nombre;
    private String marca;
    private String modelo;
    private String numeroSerie;
    private String estado;
    private Integer frecuenciaMantenimientoDias;
    private String fechaProximoMantenimiento;
    private Long areaId;
    private String areaNombre;
    private boolean mantenimientoVencido;
}
