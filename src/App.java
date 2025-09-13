import java.util.Queue;
import java.util.ArrayDeque;

public class App {
    public static void main(String[] args) throws Exception {
        //Simula una cola de impresión con documetos (Strings)

        //Agrega 3 documentos
        Queue<String> fila = new ArrayDeque<>();
        fila.offer("Documento1.pdf");
        fila.offer("Documento2.pdf");
        fila.offer("Documento3.pdf");
        System.out.println("----------------------");
        System.out.println("Documentos en la fila:");
        for(String f: fila){
            System.out.println(f);
        }

        // Atiende el primero
        System.out.println("--------------------");
        System.out.println("Atendiendo a: " + fila.poll());
        System.out.println("Quedan en la fila:");
        for(String f: fila){
            System.out.println(f);
        }
        System.out.println("-------------------------");

        //Agrega otro documento al final
        fila.offer("Documento4.pdf");
        System.out.println("Se ha agregado un documento a la fila:");
        for(String f: fila){
            System.out.println(f);
        }

    }
}
