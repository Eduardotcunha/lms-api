package com.projeto.lms.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Chave Primária Simples

    private String nome;

    @Column(unique = true, nullable = false)
    private String email; // Usado como username

    @Column(nullable = false)
    private String senha; // <-- NOVO CAMPO: Senha Criptografada

    @Column(nullable = false)
    private String roles; // <-- NOVO CAMPO: Ex: "ROLE_PROFESSOR,ROLE_ADMIN"
}