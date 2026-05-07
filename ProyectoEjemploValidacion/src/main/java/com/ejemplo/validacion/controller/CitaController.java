package com.ejemplo.validacion.controller;

import com.ejemplo.validacion.entity.Cita;
import com.ejemplo.validacion.repository.CitaRepository;
import com.ejemplo.validacion.repository.EspecialidadRepository;
import com.ejemplo.validacion.repository.MascotaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/citas")
public class CitaController {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private MascotaRepository mascotaRepository;

    @Autowired
    private EspecialidadRepository especialidadRepository;

    @GetMapping({"", "/"})
    public String listarCitas(Model model) {
        model.addAttribute("citas", citaRepository.findAll());
        return "citas/lista";
    }

    @GetMapping("/nuevo")
    public String nuevaCita(Model model, @ModelAttribute("cita") Cita cita) {
        model.addAttribute("listaMascotas", mascotaRepository.findAll());
        model.addAttribute("listaEspecialidades", especialidadRepository.findAll());
        return "citas/formulario";
    }

    @PostMapping("/guardar")
    public String guardarCita(Model model, 
                              @ModelAttribute("cita") @Valid Cita cita, 
                              BindingResult bindingResult) {
        
        if (bindingResult.hasErrors()) {
            // Si hay errores, debemos volver a pasar las listas para el <select> del formulario
            model.addAttribute("listaMascotas", mascotaRepository.findAll());
            model.addAttribute("listaEspecialidades", especialidadRepository.findAll());
            return "citas/formulario";
        }

        citaRepository.save(cita);
        return "redirect:/citas";
    }
}
