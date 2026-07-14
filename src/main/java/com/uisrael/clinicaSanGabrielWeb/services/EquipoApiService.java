package com.uisrael.clinicaSanGabrielWeb.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.clinicaSanGabrielWeb.model.dto.request.EquipoRequestDTO;
import com.uisrael.clinicaSanGabrielWeb.model.dto.response.EquipoResponseDTO;

@Service
public class EquipoApiService {

    private final WebClient webClient;

    public EquipoApiService(WebClient webClient) {
        this.webClient = webClient;
    }

    public List<EquipoResponseDTO> listar() {
        return webClient.get()
                .uri("/equipos")
                .retrieve()
                .bodyToFlux(EquipoResponseDTO.class)
                .collectList()
                .block();
    }

    public List<EquipoResponseDTO> listarVencidos() {
        return webClient.get()
                .uri("/equipos/vencidos")
                .retrieve()
                .bodyToFlux(EquipoResponseDTO.class)
                .collectList()
                .block();
    }

    public EquipoResponseDTO obtener(Long id) {
        return webClient.get()
                .uri("/equipos/{id}", id)
                .retrieve()
                .bodyToMono(EquipoResponseDTO.class)
                .block();
    }

    public void crear(EquipoRequestDTO dto) {
        webClient.post()
                .uri("/equipos")
                .bodyValue(dto)
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    public void actualizar(Long id, EquipoRequestDTO dto) {
        webClient.put()
                .uri("/equipos/{id}", id)
                .bodyValue(dto)
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    public void eliminar(Long id) {
        webClient.delete()
                .uri("/equipos/{id}", id)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
