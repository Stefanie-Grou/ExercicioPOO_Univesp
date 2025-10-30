package com.example.demo.menu;

public interface Menu {
    void votar(String nomeDoCandidato);

    void votarBranco();

    void votarNulo();

    void carregarListaDeCandidatos();

    void finalizar();
}
