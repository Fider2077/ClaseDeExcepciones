public class PracticaModulo4 {
    public static void registrarCalificacion(String estudiante, double nota) throws NotaInvalidaException{
        if (nota < 0 || nota > 20){
            throw new NotaInvalidaException("El estudiante " + estudiante + " presenta la nota de " + nota + " la cual no es valida");
        }else {
            System.out.println("Calificación guardada: " + estudiante + " -> " + nota);
        }
    }
}
