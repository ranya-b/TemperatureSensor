/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.paulr.temperaturesensor;

/**
 *
 * @author rberkane
 */
public class AfficherTemperature implements Observer{
    private int temperature;

    @Override
    public void mettreAJour(int temperature){
        System.out.println("Température actuelle : " + temperature + "°C");
    }
            
}
