package com.uisrael.clinicaSanGabrielWeb.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.clinicaSanGabrielWeb.model.dto.request.AreaRequestDTO;
import com.uisrael.clinicaSanGabrielWeb.model.dto.response.AreaResponseDTO;

@Service
public class AreaApiService {

    private final WebClient webClient;

    public AreaApiService(WebClient webClient) {
        this.webClient = webClient;
    }

    public List<AreaResponseDTO> listar() {
        return webClient.get()
                .uri("/areas")
                .retrieve()
                .bodyToFlux(AreaResponseDTO.class)
                .collectList()
                .block();
    }

    public AreaResponseDTO obtener(Long id) {
        return webClient.get()
                .uri("/areas/{id}", id)
                .retrieve()
                .bodyToMono(AreaResponseDTO.class)
                .block();
    }

    public void crear(AreaRequestDTO dto) {
        webClient.post()
                .uri("/areas")
                .bodyValue(dto)
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    public void actualizar(Long id, AreaRequestDTO dto) {
        webClient.put()
                .uri("/areas/{id}", id)
                .bodyValue(dto)
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    public void eliminar(Long id) {
        webClient.delete()
                .uri("/areas/{id}", id)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
