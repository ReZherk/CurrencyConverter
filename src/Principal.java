import conversiones.*;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner lectura=new Scanner(System.in);

        System.out.println("................Sea bienvenido/a al conversor de Monedad.............");
        int opcion = 0;
        do {
            System.out.println("**************************************************************");
            System.out.println("Elige la opcion que desea:");
            System.out.println("1)Dolar=>>Peso argentino");
            System.out.println("2)Peso argentino=>>Dolar");
            System.out.println("3)Dolar=>>Real brasileño");
            System.out.println("4)Real brasileño=>>Dolar");
            System.out.println("5)Dolar=>>Peso colombiano");
            System.out.println("6)Peso colombiano =>>Dolar");
            System.out.println("7)Salir");
            System.out.println();
            opcion=lectura.nextInt();
            System.out.println();
            System.out.println("**************************************************************");


            switch (opcion) {
                case 1:
                    DolarApesoArgentino conversion1=new DolarApesoArgentino();
                    String currencyCode1 ="USD";
                    conversion1.Inicio(currencyCode1);
                    break;
                case 2:
                    PesoArgentinoAdolar conversion2=new PesoArgentinoAdolar();
                    String currencyCode2 ="ARS";
                    conversion2.Inicio(currencyCode2);
                    break;

                case 3:
                    DolarArealBrasileño conversion3 =new DolarArealBrasileño();
                    String currencyCode3 ="USD";
                    conversion3.Inicio(currencyCode3);
                    break;

                case 4:
                    RealBrasileñoAdolar conversion4 =new RealBrasileñoAdolar();
                    String currencyCode4 ="BRL";
                    conversion4.Inicio(currencyCode4);
                    break;
                case 5:
                    DolarApesoColombiano conversion5 =new DolarApesoColombiano();
                    String currencyCode5 ="USD";
                    conversion5.Inicio(currencyCode5);
                    break;

                case 6:
                    PesoColombianoAdolar conversion6 =new PesoColombianoAdolar();
                    String currencyCode6 ="COP";
                    conversion6.Inicio(currencyCode6);
                    break;

                case 7:
                    System.out.println("Saliendo del programa.......");
                    break;
            }
        } while (opcion != 7);
    }
}
