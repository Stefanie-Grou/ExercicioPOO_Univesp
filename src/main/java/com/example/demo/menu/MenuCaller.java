package com.example.demo.menu;

import java.util.Scanner;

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
        //aqui, não se deve aceitar algo fora das opções do menu
        switch (option) {
            case 1:
                votar();
            case 2:
                votarBranco();
            case 3:
                votarNulo();
            case 4:
                carregarListaDeCandidatos();
            case 5:
                finalizar();
        }
    }

    private boolean validateUserOptionEntry(int option) {
        boolean isValidEntry = true;
        if (option < 1 || option > 5) {
            System.out.println("Esta opção é inválida. Escolha outra opção");
            isValidEntry = false;
        }
        return isValidEntry;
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

    }

    private String mensagemParaVotosNaoContaveis(String tipoDeVoto) {
        return String.format("""
                Confirma o voto %s?\\n
                Digite 1 para 'Sim'\\n
                Digite 2 para retornar\\n
                """, tipoDeVoto);
    }
}
