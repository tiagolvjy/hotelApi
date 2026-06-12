package com.hospedagem.hotelapi.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String endereco;
    private int estrelas;
    private double precoDiaria;
}
