package dev.projet.demo.services;


import dev.projet.demo.model.Veiculos;
import org.springframework.stereotype.Service;
import dev.projet.demo.repository.VeiculosRepository;

import java.util.List;

@Service
public class VeiculosService {


    private final VeiculosRepository veiculosRepository;

    public VeiculosService(VeiculosRepository veiculosRepository) {
        this.veiculosRepository = veiculosRepository;
    }

    public List<Veiculos> getall() {return (List<Veiculos>) veiculosRepository.findAll();}
    public Veiculos save(Veiculos veiculos){return veiculosRepository.save(veiculos);}
    public void delete(Long id){veiculosRepository.deleteById(id);}

}
