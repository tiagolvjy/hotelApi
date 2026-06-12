package com.hospedagem.hotelapi.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Restaurante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String tipoCozinha;
    private String horarioFuncionamento;
    private boolean buffetDisponivel;
}
