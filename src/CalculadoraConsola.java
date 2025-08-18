import java.util.Scanner;
public class CalculadoraConsola {
    public static void main(String[] args) {
        //Creamos un objeto Scanner para almacenar lo que el usuario ponga.
        Scanner numero = new Scanner(System.in);
        int op;

        do {


            //pedimos al usuario que tipo de operacion quiere hacer suma ,resta ,muti,div
            System.out.println("-------------Que tipo de operacion quieres hacer?-------------- ");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicacion");
            System.out.println("4. Division");
            System.out.println("otro numero. Salir");
             op = numero.nextInt();

            if (op > 0 && op < 5) {

                // pero estas dos opciones son para cuando usa una de las 4 operaciones , entonces debemos restringir para salir
                //Pedimos los numeros a almacenar
                System.out.println("Digite el primer numero: ");
                int a = numero.nextInt();
                System.out.println("Digite el segundo numero: ");
                int b = numero.nextInt();


                //manejamos las opciones segun los seleccionado por el usuario
                switch (op) {
                    case 1:
                        System.out.println("La suma es :" + (a + b));
                        break;
                    case 2:
                        System.out.println("La resta es :" + (a - b));
                        break;
                    case 3:
                        System.out.println("La multiplicacion es :" + (a * b));
                        break;
                    case 4:
                        if (b != 0) {
                            // para que b no sea cero
                            System.out.println("La division es :" + ((double) a / b));

                        } else {
                            System.out.println("El divisor no puede ser cero");
                        }
                        break;

                    default:
                        System.out.println("Opcion no reconocida.");

                }
            } else {
                System.out.println("Saliendo.............");
            }

        } while (op > 0 && op < 5);//para que repita cuando seleccione cualquiera de las 4 opciones
        numero.close();//avitamos fugas de recursos


    }

}