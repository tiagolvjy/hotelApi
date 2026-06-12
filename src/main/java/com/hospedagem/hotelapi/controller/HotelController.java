package com.hospedagem.hotelapi.controller;

import com.hospedagem.hotelapi.model.Hotel;
import com.hospedagem.hotelapi.service.HotelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hoteis")
public class HotelController {

    private final HotelService service;

    public HotelController(HotelService service) {
        this.service = service;
    }

    @GetMapping
    public List<Hotel> listar() {
        return service.listar();
    }

    @PostMapping
    public Hotel salvar(@RequestBody Hotel hotel) {
        return service.salvar(hotel);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
