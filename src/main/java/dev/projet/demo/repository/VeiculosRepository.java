package dev.projet.demo.repository;


import dev.projet.demo.model.Veiculos;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VeiculosRepository extends CrudRepository<Veiculos, Long> {
}
