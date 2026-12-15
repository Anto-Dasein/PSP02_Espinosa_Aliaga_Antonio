
package psp02_espinosa_aliaga_antonio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

/** 
 * Gestor de accesso concurrente al fichero usando Semaphore
 * @author antod
 */

public class FicheroPaises {
    
    private static final int MAXIMO_LECTORES = 4;
    
    private final String rutaFichero;
    private final Semaphore semaforoFichero;
    private final Semaphore semaforoListaEspera;
    private final List<Semaphore> lectoresEsperando;
    
    
    
    public FicheroPaises(String rutaFichero) {
        this.rutaFichero = rutaFichero;
        this.semaforoFichero = new Semaphore(MAXIMO_LECTORES, true);
        this.semaforoListaEspera = new Semaphore(1, true);
        this.lectoresEsperando = new ArrayList<>();
    }
    
    /**
     * Consulta la capital de un país; si no existe, espera a que un escritor actualice el fichero.
     */
    
    public String leerCapital(String pais) {
        while (true) {
            Semaphore semaforoAviso = new Semaphore(0);
            try {
                semaforoFichero.acquire(1);
                try {
                    String capitalEncontrada = buscarEnFichero(pais);
                    if (capitalEncontrada != null) {
                        return capitalEncontrada;
                    }
                    System.out.println("No se ha encontrado la capital del país " + pais
                            + ", esperando a la actualización de un escritor");
                    semaforoListaEspera.acquire();
                    try {
                        lectoresEsperando.add(semaforoAviso);
                    } finally {
                        semaforoListaEspera.release();
                    }
                } finally {
                    semaforoFichero.release(1);
                }
                semaforoAviso.acquire();
            } catch (IOException excepcion) {
                System.err.println("Error al leer el fichero: " + excepcion.getMessage());
                return null;
            } catch (InterruptedException excepcion) {
                Thread.currentThread().interrupt();
                System.err.println("Hilo lector interrumpido: " + excepcion.getMessage());
                return null;
            }
        }
    }
    
    /**
     * Añade un país y su capital en acceso exclusivo si no existe previamente y despierta lectores en espera.
     */
    
    public void escribirPais(String pais, String capital) {
        try {
            semaforoFichero.acquire(MAXIMO_LECTORES);
            try {
                if (buscarEnFichero(pais) != null) {
                    System.out.println("El país " + pais + " ya existe en la Base de Datos");
                    return;
                }
                guardarEnFichero(pais, capital);
                System.out.println("Se ha añadido la capital " + capital
                        + " del país " + pais + " correctamente a la Base de Datos");
                despertarLectores();
            } finally {
                semaforoFichero.release(MAXIMO_LECTORES);
            }
        } catch (IOException excepcion) {
            System.err.println("Error al escribir en el fichero: " + excepcion.getMessage());
        } catch (InterruptedException excepcion) {
            Thread.currentThread().interrupt();
            System.err.println("Hilo escritor interrumpido: " + excepcion.getMessage());
        }
    }
    
    private String buscarEnFichero(String paisBuscado) throws IOException {
        try (BufferedReader lectorArchivo = new BufferedReader(new FileReader(rutaFichero))) {
            String linea;
            while ((linea = lectorArchivo.readLine()) != null) {
                String[] partes = linea.split(":", 2);
                if (partes.length == 2 && partes[0].trim().equalsIgnoreCase(paisBuscado.trim())) {
                    return partes[1].trim();
                }
            }
        }
        return null;
    }
    
    private void guardarEnFichero(String pais, String capital) throws IOException {
        try (BufferedWriter escritorArchivo = new BufferedWriter(new FileWriter(rutaFichero, true))) {
            escritorArchivo.newLine();
            escritorArchivo.write(pais + ":" + capital);
        }
    }
    
    private void despertarLectores() throws InterruptedException {
        semaforoListaEspera.acquire();
        try {
            for (Semaphore semaforoAviso : lectoresEsperando) {
                semaforoAviso.release();
            }
            lectoresEsperando.clear();
        } finally {
            semaforoListaEspera.release();
        }
    }
}