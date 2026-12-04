public class PracticaModulo2 {
    private static String[] registros = {"EST-2026-90", "EST-20", "EST-2026-AA", "EST-2026-75"};
    private static int nota;

    public static void recorrerRegistros (){
        for (String registro: registros){
            try{
                nota = Integer.parseInt(registro.substring(9));
                System.out.println("Nota registrada: " + nota);
            }catch(StringIndexOutOfBoundsException e){
                System.out.println("Formato incompleto en: " + registro);
            }catch(NumberFormatException a){
                System.out.println("Nota no numerica en: " + registro);
            }finally {
                System.out.println("------------Registro Procesado----------------");
            }
        }
    }
}
