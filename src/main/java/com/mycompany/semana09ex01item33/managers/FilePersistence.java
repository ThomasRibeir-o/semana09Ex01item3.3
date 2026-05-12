/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana09ex01item33.managers;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;////
import java.io.PrintWriter;
import java.util.Scanner;

/**
 *
 * @author thommy
 */
public class FilePersistence {
    
    
    public void saveToFile(String text, String filePath) throws IOException{
        FileWriter file = new FileWriter(filePath);
        PrintWriter saveFile = new PrintWriter(file);
        saveFile.print(text);
        file.close();
    }
    
    public String loadToFile(String filePath){
        String contentRead = "";
        
        File file = new File(filePath);
        Scanner scanner = new Scanner(file);
        
        scanner.useDelimiter("\\Z");
        while(scanner.hasNext()){
            contentRead += scanner.next();
        }
        return contentRead;
    }
    
}
