import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class PracticaModulo3 {
    public static void abrirListadoEstudiantes() throws FileNotFoundException {
        try {
            new Scanner(new File("estudiantes_epn.txt"));
        }catch(FileNotFoundException e){
            System.out.println("[Nivel 3] Error técnico: archivo no encontrado.");
            throw e;
        }
    }

    public static void cargarMatricula() throws FileNotFoundException{
        abrirListadoEstudiantes();
        System.out.println("Matricula cargada");
    }
}
