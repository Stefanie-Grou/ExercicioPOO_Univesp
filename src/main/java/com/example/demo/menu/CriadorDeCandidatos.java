package com.example.demo.menu;

import com.example.demo.dto.Candidato;

import java.util.ArrayList;
import java.util.List;

public class CriadorDeCandidatos {

    public static List<Candidato> criarCandidatos() {
    return List.of(
        new Candidato(10,"João Pimenta","Partido dos Amorosos", 0),
        new Candidato(20,"Maria Bela","Partido do Cangaço", 0),
        new Candidato(30, "Luiz Braquiossauro", "Partido dos Dinossauros", 0));
    }
}
