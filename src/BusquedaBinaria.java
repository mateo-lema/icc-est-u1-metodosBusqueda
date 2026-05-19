import models.Product;
import models.Persona;
public class BusquedaBinaria {
    public int findByName(Product [] products, String name){
        int bajo=0;
        int alto=products.length-1;
        while(bajo<=alto){
            int central=(bajo+alto)/2;
            if(products[central].getName().equals(name)){
                return central;
            }
            int comparacion=products[central].getName().compareTo(name);
            if(comparacion<0){
                bajo=central+1;
            }else{
                alto=central-1;
            }
        }
        //no encontro nada entonces devuelve -1
        //si devuelve nombre en vez de indice devuelve null
        return-1;
    }


    public void sortByName(Product[] products){
        for(int i=0;i<products.length;i++){
            boolean swap= false;
            for(int j=0;j<products.length-i-1;j++){
                if(products[j].getName().compareToIgnoreCase(products[j+1].getName())>0){
                    Product aux= products[j];
                    products[j]=products[j+1];
                    products[j+1]=aux;
                    swap=true;
                }
            }
            if(swap==false){
                break;
            }
        }

    }

    public int findByAge(Persona[] personas,int age){
        int bajo=0;
        int alto=personas.length-1;
        while(bajo<=alto){
            int central=(alto+bajo)/2;
            if(personas[central].getAge()==age){
                printBusquedaBinaria(personas, central, alto, bajo,"Encontrado");
                return central;
            }
            boolean comparacion=personas[central].getAge()<age;
            if(comparacion){
                printBusquedaBinaria(personas, central, alto, bajo,"Derecha");
                bajo=central+1;
                

            }else{
                  printBusquedaBinaria(personas, central, alto, bajo,"Izquierda");
                alto=central-1;
              
            }

        }
        return -1;
    }



    public void sortByAge(Persona [] personas){
        for(int i=0;i<personas.length;i++){
            boolean swap=false;
            for(int j=0;j<personas.length-i-1;j++){
                if(personas[j].getAge()>personas[j+1].getAge()){
                    Persona aux= personas[j];
                    personas[j]=personas[j+1];
                    personas[j+1]=aux;
                    swap=true;
                }
            }
            if(swap==false){
                break;
            }
        }
    }


    public void printBusquedaBinaria(Persona[]personas,int centro,int alto,int bajo,String direccion){
        
        for(int i=bajo;i<=alto;i++){
            System.out.print(personas[i].getAge()+"|");
        }
            System.out.println("\n Bajo= "+ bajo +" alto= " + alto+" centro= "+centro+" Valor Centro= "+personas[centro].getAge()+" --->"+direccion);   
    }

}
