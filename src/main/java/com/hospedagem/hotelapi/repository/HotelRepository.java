package com.hospedagem.hotelapi.repository;

import com.hospedagem.hotelapi.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Long> {}
