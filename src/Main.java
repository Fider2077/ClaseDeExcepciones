import java.io.FileNotFoundException;

public class Main {
    static void main(String[] args) {
        /*try{
            Calculadora.calcularPromedio(85,0);
        }catch(ArithmeticException e){
            System.out.println("No se puede realizar la división");
            System.out.println(e.getMessage());
        }
        System.out.println("Fin del programa");*/

        //PracticaModulo2.recorrerRegistros();

        /*try {
            PracticaModulo3.cargarMatricula();
        }catch (FileNotFoundException e){
            System.out.println("[Nivel 1] No se pudo completar la matrícula: " + e.getMessage());
            e.printStackTrace();
        }*/

        //Caso no funcional
        /*try {
            PracticaModulo4.registrarCalificacion("Mateo", 45.57);
        }catch (NotaInvalidaException e){
            System.out.println("Nota no valida con el mensaje: " + e.getMessage());
        }

        //Caso funcional
        try {
            PracticaModulo4.registrarCalificacion("Mateo", 15.54);
        }catch (NotaInvalidaException e){
            System.out.println("Nota no valida con el mensaje: " + e.getMessage());
        }*/

        PracticaModulo5.guardarNotas("notas_finales.txt");
        PracticaModulo5.procesarArchivoNotas("notas_finales.txt");
    }
}
