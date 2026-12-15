/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psp02_espinosa_aliaga_antonio;

/**
 *
 * @author antod
 * 
 * 
 * Hilo escritor que inserta un país y su capital en el fichero compartido.
 */

public class Escritor extends Thread {

    private final FicheroPaises ficheroPaises;
    private final String pais;
    private final String capital;

    public Escritor(FicheroPaises ficheroPaises, String pais, String capital) {
        this.ficheroPaises = ficheroPaises;
        this.pais = pais;
        this.capital = capital;
    }

    @Override
    public void run() {
        ficheroPaises.escribirPais(pais, capital);
    }
}
