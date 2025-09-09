import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        
        /*//Inicializacion
        List<String> subjects = new ArrayList<>();
        subjects.add("Math");
        subjects.add("English");
        subjects.add("Scinece");
        subjects.add("Math");

        //Recorrer elementos de la lista
        for(String subject : subjects){
            System.out.println(subject);
        }

        System.out.println(subjects.get(3));
        //subjects.remove(3);
        System.out.println("Lista despues de eliminarun elemento: "+ subjects);
        subjects.remove("Math");
        System.out.println("-------------------------");
        System.out.println("Nueva lista: " + subjects);

 */
        /* //Sets
        Set<String> subjectsSet  =new HashSet<>();
        subjectsSet.add("Math");
        subjectsSet.add("English");
        subjectsSet.add("Science");
        subjectsSet.add("Math");
       
        for (String subject : subjectsSet){
            System.out.println(subject);
        }
        subjectsSet.remove("Scince");
        System.out.println("Set: "+ subjectsSet);

        subjectsSet.remove("Science");
        System.out.println("Set: "+ subjectsSet);
        */
        /*  //QUEUE
        Queue<String> fila = new ArrayDeque<>();
        fila.offer("Cliente 1");
        fila.offer("Cliente 2");
        fila.offer("Cliente 3");

        System.out.println(fila.poll());
        //recorrido
        for(String f: fila){
            System.out.println(f);
        }

        System.out.println("------------------------");
        System.out.println("Atendiendo a "+fila.poll());
        fila.poll();
        fila.offer("Nuevo Cliente");
        for(String f : fila){
            System.out.println(f);
        }*/
         /* 
        Deque<String> libros = new ArrayDeque<>();
        libros.push("Libro1");
        libros.push("Libro2");
        libros.push("Libro3");
        for(String  libro : libros){
            System.out.println(libro);

        }
        libros.pop();
        System.out.println(libros);
        System.out.println("------------------------------");
        libros.push("NuevoLibro");
        System.out.println(libros.pop());
        System.out.println(libros);
         */

         /*Map<String, String > agenda = new HashMap<>();
         agenda.put("Eliel","777"); 
         agenda.put("Brandon","555");
         agenda.put("Eliel","888");

         for(Map.Entry<String,String> e : agenda.entrySet()){
            System.out.println(e.getKey()+ " "+ e.getValue());
            
         }
         System.out.println(agenda); */

         Map<Integer, String > agenda = new HashMap<>();
         agenda.put(1,"777"); 
         agenda.put(2,"555");
         agenda.put(1,"888");

         
         for(Map.Entry<Integer,String> e : agenda.entrySet()){
            System.out.println(e.getKey()+ " "+ e.getValue());
            
         }
         System.out.println(agenda);
         agenda.remove(1);
    }
        

}