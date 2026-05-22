package dev.projet.demo.controller;


import dev.projet.demo.model.Veiculos;
import org.springframework.web.bind.annotation.*;
import dev.projet.demo.services.VeiculosService;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
public class VeiculosController {

    private final VeiculosService veiculosService;
    public VeiculosController(VeiculosService veiculosService) {
        this.veiculosService = veiculosService;
    }

    @GetMapping
    public List<Veiculos> getall() {return veiculosService.getall();}

    @PostMapping
    public Veiculos save(@RequestBody Veiculos veiculos) {return veiculosService.save(veiculos);}

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {veiculosService.delete(id);}


}
