/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.paulr.temperaturesensor;

/**
 *
 * @author rberkane
 */
public class AfficherAlarme implements Observer{
    @Override
    public void mettreAJour(int temperature){
        if (temperature > 30){
        System.out.println("Alerte : température trop élevée !");
    }
}
}
