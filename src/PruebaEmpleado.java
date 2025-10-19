import java.util.Scanner;

public class PruebaEmpleado {

    public static void main(String[] args) {
        /**programa principal(main)*/

        /**        EJERCICIO: 3.13 (La clase Empleado) Cree una clase llamada Empleado, que incluya tres variables de instancia:
         un primer nombre (tipo String), un apellido paterno (tipo String) y un salario mensual (double).
         Su clase debe tener un constructor que inicialice las tres variables de instancia.
         Proporcione un método establecer y un método obtener para cada variable de instancia
         Si el salario mensual no es positivo, no establezca su valor. Escriba una aplicación de prueba llamada PruebaEmpleado, que demuestre las capacidades de l
         a clase Empleado. Cree dos objetos Empleado y muestre el salario anual de cada objeto.
         Después, proporcione a cada Empleado un aumento del 10% y muestre el salario anual de cada Empleado otra vez.**/
        /**Declaracion objetos*/

        /**instancia de clases*/
        Empleado empleado1=new Empleado();
        Empleado empleado2=new Empleado();
        Scanner scanner=new Scanner(System.in);

        /**Preguntas necesarios*/
        System.out.print("INGRESE EL NOMBRE DEL EMPLEADO 1: ");
        empleado1.setNombre(scanner.nextLine());//inicializacion de nombre
        System.out.print("INGRESE EL APELLIDO DE:"+empleado1.getNombre()+"-> EMPLEADO 1: ");
        empleado1.setApellidoPaterno(scanner.nextLine());//inicializacion de apellido
        System.out.print("INGRESE EL SALARIO MENSUAL: ");
        empleado1.setSalarioMensual(scanner.nextDouble());//inicializacion de salario
        scanner.nextLine();
        /**LLAMAMOS A LOS metodoS para ver los datos del empleado, aumento salarial y salario anual(incluido aumento)s*/
        empleado1.PruebaEmpleado();
        System.out.println("----------------------");
        //se repite el ciclo al igual que el objeto 1
        System.out.print("INGRESE EL NOMBRE DEL EMPLEADO 2: ");
        empleado2.setNombre(scanner.nextLine());//inicializacion de nombre
        System.out.print("INGRESE EL APELLIDO DE:"+empleado2.getNombre()+"-> EMPLEADO 2: ");
        empleado2.setApellidoPaterno(scanner.nextLine());//inicializacion de apellido
        System.out.print("INGRESE EL SALARIO MENSUAL: ");
        empleado2.setSalarioMensual(scanner.nextDouble());//inicializacion de salario
        scanner.nextLine();
        empleado2.PruebaEmpleado();





        System.out.println("FIN DEL PROGRAMA");


    }
}