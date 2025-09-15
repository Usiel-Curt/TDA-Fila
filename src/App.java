import java.util.Queue;
import java.util.ArrayDeque;

public class App {
    public static void main(String[] args) throws Exception {

        Queue<String> fila = new ArrayDeque<>();
        fila.offer("Documento1.pdf");
        fila.offer("Documento2.pdf");
        fila.offer("Documento3.pdf");
        System.out.println("Documentos en la fila:");
       
        for(String u: fila){
            System.out.println(u);
        }


        System.out.println("--------------------");
        System.out.println("Atendiendo a: " + fila.poll());
        System.out.println("Estan en la fila:");
        
        
        for(String m: fila){
            System.out.println(m);
        }



        System.out.println("-------------------------");

        fila.offer("DocumentoNuevo.pdf");
        System.out.println("Se ha agregado un documento a la fila:");
        
        for(String m: fila){
            System.out.println(m);
        }




    }
}
