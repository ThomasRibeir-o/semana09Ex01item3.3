/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana09ex01item33.managers;

import com.mycompany.semana09ex01item33.classes.Music;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author thommy
 */
public class MusicCSVSerializer {
    
    
    public List<Music> fromCSV(String data){
        List<Music> musics = new ArrayList<>();
        String [] linhas = data.split("\n");
        
        for(int i = 1; i < linhas.length; i++){
            String[] pieces = linhas[i].split(";");
            if(pieces.length >= 4){
                Music music = new Music();
                music.setTittle(pieces[0]); 
                music.setArtist(pieces[1]);
                music.setDuration(Double.valueOf(pieces[2]));
                music.setPrice(Double.valueOf(pieces[3]));
                
                musics.add(music);
            }
        }
        return musics;
    }
    
    public String toCSV(List<Music> musics){
        String csv = "Tittle;Artist;Duration;Price";
        for(Music music: musics){
            csv += music.getTittle() + ";"
                 + music.getArtist() + ";"
                 + music.getDuration() + ";"
                 + music.getPrice() + ";\n";
        }
        return csv;
    }
    
}
