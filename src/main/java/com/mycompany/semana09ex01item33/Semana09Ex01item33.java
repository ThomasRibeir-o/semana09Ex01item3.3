/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana09ex01item33;

import com.mycompany.semana09ex01item33.classes.Music;
import com.mycompany.semana09ex01item33.managers.MusicManager;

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
        Music musica1 = new Music("Menino da porteira", "Sergio Reis", 245.0, 1.15);
        Music musica2 = new Music("Amigo", "Milton Nascimento", 270.0, 0.99);

        // Adicionando músicas ao gerenciador
        musicManager.add(musica1);
        musicManager.add(musica2);

        // Salvando a lista de músicas no arquivo .csv através do gerenciador
        String caminhoDoArquivo = "musicas.csv";
        musicManager.saveFile(caminhoDoArquivo);

        // Carregando a lista de músicas do arquivo .csv através do gerenciador
        musicManager.loadFromFile(caminhoDoArquivo);

        // Supondo que o método toString do musicManager esteja implementado para mostrar as músicas
        System.out.println(musicManager.toString());
    }
}


