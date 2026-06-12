package com.hospedagem.hotelapi.service;

import com.hospedagem.hotelapi.model.Hotel;
import com.hospedagem.hotelapi.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {
    private final HotelRepository repository;

    public HotelService(HotelRepository repository) {
        this.repository = repository;
    }

    public List<Hotel> listar() {
        return repository.findAll();
    }

    public Hotel salvar(Hotel hotel) {
        return repository.save(hotel);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
