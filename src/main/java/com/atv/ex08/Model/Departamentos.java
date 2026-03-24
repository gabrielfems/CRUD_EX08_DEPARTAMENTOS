package com.atv.ex08.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="tb_departamento")
@Getter
@Setter
public class Departamentos {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="nomes")
    private String nome;

    @Column(name="localizacoes")
    private String localizacao;
}
