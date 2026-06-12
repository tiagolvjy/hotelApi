package com.hospedagem.hotelapi.service;

import com.hospedagem.hotelapi.model.Restaurante;
import com.hospedagem.hotelapi.repository.RestauranteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestauranteService {
    private final RestauranteRepository repository;

    public RestauranteService(RestauranteRepository repository) {
        this.repository = repository;
    }

    public List<Restaurante> listar() {
        return repository.findAll();
    }

    public Restaurante salvar(Restaurante restaurante) {
        return repository.save(restaurante);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
