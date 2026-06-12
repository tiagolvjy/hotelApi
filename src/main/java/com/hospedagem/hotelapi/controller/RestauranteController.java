package com.hospedagem.hotelapi.controller;

import com.hospedagem.hotelapi.model.Restaurante;
import com.hospedagem.hotelapi.service.RestauranteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurantes")
public class RestauranteController {

    private final RestauranteService service;

    public RestauranteController(RestauranteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Restaurante> listar() {
        return service.listar();
    }

    @PostMapping
    public Restaurante salvar(@RequestBody Restaurante restaurante) {
        return service.salvar(restaurante);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
