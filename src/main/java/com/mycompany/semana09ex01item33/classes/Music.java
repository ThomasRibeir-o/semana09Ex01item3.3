/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana09ex01item33.classes;

/**
 *
 * @author 14500391622
 */
public class Music {
    private String tittle;
    private Double duration;
    private String artist;

    public Music(String tittle, double duration, String artist) {
        this.tittle = tittle;
        this.duration = duration;
        this.artist = artist;
    }
    
    public Music() {
        this.tittle = "";
        this.duration = 0.0;
        this.artist = "";
    }

    @Override
    public String toString() {
        return "Music{" + "tittle=" + tittle + ", duration=" + duration + ", artist=" + artist + '}';
    }
    
    public String getTittle() {
        return tittle;
    }

    public void setTittle(String tittle) {
        this.tittle = tittle;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }
    
    public String getArtist(){
        return artist;
    }
    
    public void setArtist(String artist){
        this.artist = artist;
    }
    
    
}
