/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package fr.paulr.temperaturesensor;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Utilisateur
 */


public class TemperatureSensor implements Vu{
    private List<Observer> observer = new ArrayList<>();
    private int temperature;
    
    public void setTemperature(int temperature) {
        this.temperature = temperature;
        notifierObservers();
    }

    @Override
    public void ajouterObserver(Observer o) {
        observer.add(o);    
    }
    
    @Override
    public void supprimerObserver(Observer o) {
        observer.remove(o);    
    }
    
    @Override
    public void notifierObservers() {
        for (Observer o : observer) {
        o.mettreAJour(temperature);        
    }}    
    

    
    public static void main(String[] args) {
        TemperatureSensor sensor = new TemperatureSensor();
        Observer ecran = new AfficherTemperature();
        Observer alarme = new AfficherAlarme();
        sensor.ajouterObserver(ecran);
        sensor.ajouterObserver(alarme);
        sensor.setTemperature(25);
        sensor.setTemperature(32);
    }
}
