package com.example.course.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Builder
@Entity
@Table(name = "tb_user")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User implements Serializable {
    @Id//ta falando pro JPA qual desses campos são as chave primária no banco de dados
    @GeneratedValue(strategy = GenerationType.IDENTITY)//isso serve para falar para o banco de dados que, pela chave primária ser um tipo numérico, da par ser incrementado/somado
    private Long id;
    private String name;
    private String email;
    private String password;
    private String phone;
}
