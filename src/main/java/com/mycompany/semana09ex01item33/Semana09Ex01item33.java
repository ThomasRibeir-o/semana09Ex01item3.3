/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana09ex01item33;

/**
 *
 * @author 14500391622
 */
public class Semana09Ex01item33 {

    public static void main(String[] args) {
        testeSerializacaoCSVMusica();
    }

    public static void testeSerializacaoCSVMusica() {
        // Criando o gerenciador de músicas
        MusicManager musicManager = new MusicManager();

        // Criando músicas
        Musica musica1 = new Musica("Menino da porteira", "Sergio Reis", 245, 1.15);
        Musica musica2 = new Musica("Amigo", "Milton Nascimento", 270, 0.99);

        // Adicionando músicas ao gerenciador
        musicManager.adicionarMusica(musica1);
        musicManager.adicionarMusica(musica2);

        // Salvando a lista de músicas no arquivo .csv através do gerenciador
        String caminhoDoArquivo = "musicas.csv";
        musicManager.salvarNoArquivo(caminhoDoArquivo);

        // Carregando a lista de músicas do arquivo .csv através do gerenciador
        musicManager.carregarDoArquivo(caminhoDoArquivo);

        // Supondo que o método toString do musicManager esteja implementado para mostrar as músicas
        System.out.println(musicManager.toString());
    }
}


