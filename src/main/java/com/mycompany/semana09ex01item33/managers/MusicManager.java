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
 * @author 14500391622
 */
public class MusicManager {
    private List<Music> musics;

    public MusicManager() {
        this.musics = new ArrayList<>();
    }
    
    public void add(Music music){
        musics.add(music);
    }
    
    public boolean remove(Music music){
        return musics.remove(music);
    }
    
    public void remove(int index){
        musics.remove(index);
    }
    
    public boolean removeByTittle(String tittle){
        for(Music m: musics){
            if(m.getTittle().equals(tittle)){
                return musics.remove(m);
            }
        }
        return false;
    }
    
    public Music Search(Music music){
        for(Music m: musics){
            if(m.equals(music)){
                return music;
            }
        }
        return null;
    }
    
    public Music Search(String tittle){
        for(Music m: musics){
            if(m.getTittle().equals(tittle)){
                return m;
            }
        }
        return null;
    }
    
    public void saveFile(String pathFile){
        MusicCSVSerializer cSVSerializer = new MusicCSVSerializer();
        String csvData = cSVSerializer.toCSV(this.musics);
        
        FilePersistence filePersistence = new FilePersistence();
        filePersistence.saveToFile(csvData, pathFile);
        
        System.out.println("Produtos salvos com sucesso em " + pathFile);
    }
    
    public void loadFromFile(String pathFile){
        FilePersistence filePersistence = new FilePersistence();
        String csvData = filePersistence.loadToFile(pathFile);
        
        MusicCSVSerializer cSVSerializer = new MusicCSVSerializer();
        this.musics = cSVSerializer.fromCSV(csvData);
        
        System.out.println("Produtos carregados com sucesso em " + pathFile);
    } 
    
}
