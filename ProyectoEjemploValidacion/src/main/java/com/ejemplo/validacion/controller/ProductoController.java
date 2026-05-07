package com.ejemplo.validacion.controller;

import com.ejemplo.validacion.model.Producto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/producto")
public class ProductoController {

    @GetMapping("/nuevo")
    public String mostrarFormulario(@ModelAttribute("producto") Producto producto) {
        return "producto/formulario";
    }

    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute("producto") @Valid Producto producto,
                                  BindingResult bindingResult,
                                  Model model) {

        if (bindingResult.hasErrors()) {
            return "producto/formulario";
        }

        model.addAttribute("mensaje", "¡Producto guardado exitosamente: " + producto.getNombre() + "!");
        return "producto/exito";
    }
}
