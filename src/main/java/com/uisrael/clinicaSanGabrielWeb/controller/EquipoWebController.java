package com.uisrael.clinicaSanGabrielWeb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.uisrael.clinicaSanGabrielWeb.model.dto.request.EquipoRequestDTO;
import com.uisrael.clinicaSanGabrielWeb.services.AreaApiService;
import com.uisrael.clinicaSanGabrielWeb.services.EquipoApiService;

@Controller
@RequestMapping("/equipos")
public class EquipoWebController {

    private final EquipoApiService equipoService;
    private final AreaApiService areaService;

    public EquipoWebController(EquipoApiService equipoService, AreaApiService areaService) {
        this.equipoService = equipoService;
        this.areaService = areaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("equipos", equipoService.listar());
        return "equipos/listar";
    }

    @GetMapping("/vencidos")
    public String listarVencidos(Model model) {
        model.addAttribute("equipos", equipoService.listarVencidos());
        model.addAttribute("soloVencidos", true);
        return "equipos/listar";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("equipo", new EquipoRequestDTO());
        model.addAttribute("areas", areaService.listar());
        model.addAttribute("edicion", false);
        return "equipos/crear";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute EquipoRequestDTO equipo) {
        equipoService.crear(equipo);
        return "redirect:/equipos";
    }

    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("equipo", equipoService.obtener(id));
        model.addAttribute("areas", areaService.listar());
        model.addAttribute("edicion", true);
        model.addAttribute("equipoId", id);
        return "equipos/crear";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute EquipoRequestDTO equipo) {
        equipoService.actualizar(id, equipo);
        return "redirect:/equipos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        equipoService.eliminar(id);
        return "redirect:/equipos";
    }
}
