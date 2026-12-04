import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.io.File;

public class PracticaModulo5 {
    public static void guardarNotas(String nombreArchivo){
        try (PrintWriter writer = new PrintWriter(nombreArchivo)){
        }catch (IOException e) {
        }
    }

    public static void procesarArchivoNotas(String nombreArchivo){
        try(Scanner sc = new Scanner(new File(nombreArchivo))){
            while (sc.hasNext()){
                String nombre = sc.next();
                double nota = sc.nextDouble();
                try{
                    PracticaModulo4.registrarCalificacion(nombre, nota);
                }catch (NotaInvalidaException e){
                }
            }
        }catch(FileNotFoundException a){

        }
    }
}
