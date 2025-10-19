public class Empleado {
    /**(atributos de la clase)*/
    private String nombre;
    private String apellidoPaterno;
    private double salarioMensual;

    /**Constructor,reservamos espacio de memoria mediante constructor*/
    public Empleado() {
    }

    /**encapsulaminto,metodos para acceder a las variables */
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }

    /**METODOS DEL PROGRAMADOR*/

    public void validacionSalario(){
        if (this.salarioMensual<=0){
            this.salarioMensual=0;
        }
    }

    public double AumentoSalarial(){
        var valorAumento=salarioMensual*0.1;
        this.salarioMensual+=valorAumento;
        return this.salarioMensual;
    }


    public void PruebaEmpleado(){
        System.out.println("INFORMACION EMPLEADO: "+this.nombre);
        System.out.println("NOMBRE: "+this.nombre);
        System.out.println("APELLIDO PATERNO: "+this.apellidoPaterno);
        validacionSalario();
        System.out.println("SALARIO MENSUAL: "+this.salarioMensual);
        var aumentoEmpleado=AumentoSalarial();
        System.out.println("AUMENTO SALARIAL EMPLEADO("+this.nombre+") : "+aumentoEmpleado);
        System.out.println("SALARIO ANUAL EMPLEADO: "+aumentoEmpleado*12);
    }
}
