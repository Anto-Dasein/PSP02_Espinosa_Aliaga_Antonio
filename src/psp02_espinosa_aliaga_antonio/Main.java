/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package psp02_espinosa_aliaga_antonio;

/**
 *
 * @author antod
 */
public class Main {

      
    public static void main(String[] args) {

        FicheroPaises ficheroPaises = new FicheroPaises("paises.txt");

        Lector lector1 = new Lector(ficheroPaises, "Italia");
        Lector lector2 = new Lector(ficheroPaises, "Francia");
        Lector lector3 = new Lector(ficheroPaises, "Portugal");
        Lector lector4 = new Lector(ficheroPaises, "Inglaterra");

        Escritor escritor1 = new Escritor(ficheroPaises, "Noruega", "Oslo");
        Escritor escritor2 = new Escritor(ficheroPaises, "Holanda", "Amsterdam");
        Escritor escritor3 = new Escritor(ficheroPaises, "Inglaterra", "Londres");

        lector1.start();
        lector2.start();
        lector3.start();
        lector4.start();

        escritor1.start();
        escritor2.start();
        escritor3.start();

    }

}
