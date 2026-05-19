import models.Product;
import models.Persona;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        // Product [] productos= {
        // new Product("Laptop",20),
        // new Product("Smartphone",25),
        // new Product("Tablet",10),
        // new Product("Monitor",5),
        // new Product("Keyboard",15),
        // };

        // BusquedaBinaria busquedaBinaria=new BusquedaBinaria();
        // busquedaBinaria.sortByName(productos);
        // for(int i=0;i<productos.length;i++){
        // System.out.println(productos[i]);
        // }
        // int res= busquedaBinaria.findByName(productos,"Laptop");
        // if (res>=0){
        // System.out.println("Entre en pos= " + res);
        // }else{
        // System.out.println("No se entcontro");
        // }

        Scanner teclado = new Scanner(System.in);

        System.out.println("Cuantas personas desea registrar");
        int numPersonas = teclado.nextInt();

        Persona[] personas = new Persona[numPersonas];

        for (int i = 0; i < numPersonas; i++) {
            System.out.println("Ingrese el nombre");
            String nombre = teclado.next();
            System.out.println("Ingrese la edad");
            int edad = teclado.nextInt();
            while (edad < 0) {
                System.out.println("La edad no puede ser negativa");
                System.out.println("Vuevla a ingresar su edad");
                edad = teclado.nextInt();
            }
            personas[i] = new Persona(nombre, edad);
        }

        System.out.println("Ingrese la edad que desea buscar");
        int edadBuscar=teclado.nextInt();

        BusquedaBinaria busquedaBinaria = new BusquedaBinaria();
        busquedaBinaria.sortByAge(personas);
        System.out.println("----------Ordenado-------");
        for(int i=0;i<personas.length;i++){
            System.out.println(personas[i]);
        }

        busquedaBinaria.findByAge(personas,edadBuscar );
    }

}
