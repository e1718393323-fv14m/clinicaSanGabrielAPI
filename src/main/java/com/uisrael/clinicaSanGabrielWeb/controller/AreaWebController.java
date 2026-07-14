package com.uisrael.clinicaSanGabrielWeb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.uisrael.clinicaSanGabrielWeb.model.dto.request.AreaRequestDTO;
import com.uisrael.clinicaSanGabrielWeb.services.AreaApiService;

@Controller
@RequestMapping("/areas")
public class AreaWebController {

    private final AreaApiService areaService;

    public AreaWebController(AreaApiService areaService) {
        this.areaService = areaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("areas", areaService.listar());
        return "areas/listar";
    }

    @GetMapping("/nueva")
    public String formularioNueva(Model model) {
        model.addAttribute("area", new AreaRequestDTO());
        model.addAttribute("edicion", false);
        return "areas/crear";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute AreaRequestDTO area) {
        areaService.crear(area);
        return "redirect:/areas";
    }

    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("area", areaService.obtener(id));
        model.addAttribute("edicion", true);
        model.addAttribute("areaId", id);
        return "areas/crear";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute AreaRequestDTO area) {
        areaService.actualizar(id, area);
        return "redirect:/areas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        areaService.eliminar(id);
        return "redirect:/areas";
    }
}
