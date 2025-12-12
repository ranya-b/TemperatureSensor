/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package fr.paulr.temperaturesensor;

/**
 *
 * @author rberkane
 */
public interface Vu {
    void ajouterObserver(Observer o);
    void supprimerObserver(Observer o);
    void notifierObservers();
}
