package com.quiet.empaques.controlador;

import com.quiet.empaques.modelo.DisenoEmpaque;
import com.quiet.empaques.repositorio.DisenoEmpaqueRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class DisenoEmpaqueController {

    @Autowired
    private DisenoEmpaqueRepository disenoEmpaqueRepository;

    @GetMapping("/")
    public String listarDisenos(Model model) {
        model.addAttribute("disenos", disenoEmpaqueRepository.findAll());
        return "index";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("disenoEmpaque", new DisenoEmpaque());
        model.addAttribute("titulo", "Registrar diseño de empaque Quiet");
        return "formulario";
    }

    @PostMapping("/guardar")
    public String guardarDiseno(@Valid @ModelAttribute("disenoEmpaque") DisenoEmpaque disenoEmpaque,
                                BindingResult result,
                                Model model) {
        if (result.hasErrors()) {
            if (disenoEmpaque.getId() == null) {
                model.addAttribute("titulo", "Registrar diseño de empaque Quiet");
            } else {
                model.addAttribute("titulo", "Editar diseño de empaque Quiet");
            }
            return "formulario";
        }

        disenoEmpaqueRepository.save(disenoEmpaque);
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        DisenoEmpaque disenoEmpaque = disenoEmpaqueRepository.findById(id).orElseThrow();
        model.addAttribute("disenoEmpaque", disenoEmpaque);
        model.addAttribute("titulo", "Editar diseño de empaque Quiet");
        return "formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarDiseno(@PathVariable Long id) {
        disenoEmpaqueRepository.deleteById(id);
        return "redirect:/";
    }
}