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
 * Hilo lector que consulta la capital de un país en el fichero compartido.
 * 
 */

public class Lector extends Thread {
    
    private final FicheroPaises ficheroPaises;
    private final String pais;
    
    
    public Lector(FicheroPaises ficheroPaises, String pais) {
        this.ficheroPaises = ficheroPaises;
        this.pais = pais;
    }
    
    @Override
    public void run() {
        String capital = ficheroPaises.leerCapital(pais);
        if (capital != null) {
            System.out.println("La capital de " + pais + " es " + capital);
        }
    }
}
