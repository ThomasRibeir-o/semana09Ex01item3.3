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
    private String artist;
    private Double duration;
    private Double price;

    public Music(String tittle, String artist, Double duration, Double price) {
        this.tittle = tittle;
        this.artist = artist;
        this.duration = duration;
        this.price = price;
    }
    
    public Music() {
        this.tittle = "";
        this.artist = "";
        this.duration = 0.0;
        this.price = 0.0;
    }

    @Override
    public String toString() {
        return "Music{" + "tittle=" + tittle + ", artist=" + artist + ", duration=" + duration + ", price=" + price + '}';
    }

    public String getTittle() {
        return tittle;
    }

    public void setTittle(String tittle) {
        this.tittle = tittle;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public Double getDuration() {
        return duration;
    }

    public void setDuration(Double duration) {
        this.duration = duration;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
    
        
    
}
