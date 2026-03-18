package ec.edu.espoch.vectoresejercicio;

import java.util.Scanner;

public class VectoresEjercicio {

    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        int[]ventas=new int[7];
        int valT=0;
        double promVent=0.0;
        int valM=0;
        int ventSP=0;
        for (int i = 0; i < ventas.length; i++) {
            ventas[i]=entrada.nextInt();
            valT=valT+ventas[i];
        
        }
        for (int i = 0; i < ventas.length; i++) {
            System.out.println("venta"+1+":"+ventas[i]);
            
        }
        for (int i = 0; i < ventas.length; i++) {
            if(ventas[i]>valM){
                valM=ventas[i];
            }
            if(ventas[i]>valT){
                ventSP++;
                }
        }
        promVent=valT/ventas.length;
        System.out.println("Valor total:"+valT);
        System.out.println("Promedio ventas:"+(valT/ventas.length));
        System.out.println("Valor maximo:" +valM);
        System.out.println("N.dias superior promedio:" +ventSP);
    }
}

