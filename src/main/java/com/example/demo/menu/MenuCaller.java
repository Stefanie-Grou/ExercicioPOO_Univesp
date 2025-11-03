package com.example.demo.menu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class MenuCaller implements Menu {

    private void printMenuOptions() {
        System.out.println("Digite a opção desejada do menu");
        System.out.println("1 - Votar");
        System.out.println("2 - Votar Branco");
        System.out.println("3 - Votar Nulo");
        System.out.println("4 - Exibir Candidatos");
        System.out.println("5 - Finalizar");
    }

    public void entryMenyOption() {
        printMenuOptions();
        Scanner sc = new Scanner(System.in);
        int option = sc.nextInt();
        if (validateUserOptionEntry(option)) return;
        switch (option) {
            case 1:
                votar();
                break;
            case 2:
                votarBranco();
                break;
            case 3:
                votarNulo();
                break;
            case 4:
                carregarListaDeCandidatos();
                break;
            case 5:
                finalizar();
        }
    }


    private boolean validateUserOptionEntry(int option) {
        return option < 1 || option > 5;
    }

    @Override
    public void votar(String nomeDoCandidato) {
        System.out.println("Você votou em: " + nomeDoCandidato);
    }

    @Override
    public void votarBranco() {
        String mensagem = mensagemParaVotosNaoContaveis("em branco");
        System.out.println(mensagem);
    }

    @Override
    public void votarNulo() {
        String mensagem = mensagemParaVotosNaoContaveis("nulo");
        System.out.println(mensagem);
    }

    @Override
    public void carregarListaDeCandidatos() {
        System.out.println("*** Lista de candidatos ***");
        System.out.println(CriadorDeCandidatos.criarCandidatos());
    }

    @Override
    public void finalizar() {
        System.out.println("*** Finalizado ***");
        System.exit(0);
    }

    private String mensagemParaVotosNaoContaveis(String tipoDeVoto) {
        return String.format("""
                Confirma o voto %s?
                Digite 1 para 'Sim'
                Digite 2 para retornar
                """, tipoDeVoto);
    }
}
