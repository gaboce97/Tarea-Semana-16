/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareatexto;
import java.io.*; // Importa todas las clases del paquete java.io necesarias para manejo de archivos
/**
 *
 * @author ASUS ROG STRIX
 */
public class TareaTexto {

    public static void main(String[] args) {
        
          //Parte 1
        // escritura del archivo usando FileWriter y PrintWriter
        try{
            // Crea un objeto PrintWriter que escribe en un archivo usando FileWriter
            // Si el archivo no existe, se crea automáticamente
        PrintWriter escritor = new PrintWriter(new FileWriter("mis_notas.txt"));
        
         // Escribe varias líneas de texto en el archivo
        escritor.println("Muere lentamente quien se transforma en esclavo de los hábitos");
        escritor.println("quien no se arriesga, quien evita una pasión");
        escritor.println("quien no arriesga lo cierto, por lo incierto...");
        
        
        escritor.close();  // Cierra el archivo, se guardan los datos
         System.out.println("Archivo escrito correctamente."); // Muestra mensaje de confirmación en consola
         
         // Captura posibles errores de entrada/salida (por ejemplo, si no se puede crear el archivo)
         } catch (IOException e) {
         System.out.println("Error al escribir archivo: " + e.getMessage());
        }    
        
       //Parte 2
       // Lectura del archivo usando BufferedReader
       // se lee el contenido línea por línea y se muestra en consola precedido por la palabra "nota"
       
       try {
        BufferedReader lector = new BufferedReader(new FileReader("mis_notas.txt")); // Crea un BufferedReader para leer texto desde el archivo "mis_notas.txt"
         String linea;  // Variable para guardar cada línea leída del archivo
         
         // Bucle que se ejecuta mientras haya líneas por leer (readLine() devuelve null al final)
        while ((linea = lector.readLine()) != null) {
        System.out.println("Nota: " + linea); // Muestra cada línea precedida por la palabra "Nota:"
        }
        lector.close();  // Cierra el lector del archivo
        
        // Captura errores si ocurre algún problema al abrir o leer el archivo
        } catch (IOException e) {
         System.out.println("Error leyendo archivo: " + e.getMessage());
        }
    
         System.out.println("\nOperaciones completadas."); // Mensaje final que indica que todo el proceso ha terminado
        
        
    }
}
