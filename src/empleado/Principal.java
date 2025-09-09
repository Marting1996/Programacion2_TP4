package empleado;

/**
 *
 * @author marti
 */
public class Principal {
    public static void main(String[] args) {
       
        //Empleados con construcctor completo
        Empleado e1 = new Empleado(101, "Martin", "Desarrollador", 85000);
        Empleado e2 = new Empleado(102, "Gisela", "Desarrollador", 90000);
        
        //Empleado con constructor parcial
        Empleado e3 = new Empleado(103, "Carlos");
        
        //Empleado con id automatico
        Empleado e4 = new Empleado("Maria", "Analist");
        
        
        e1.actualizarSalario(10);
        e2.actualizarSalarioMonto(5000);
        
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println(e4);
        
        System.out.println("Total de empleados creados: " + Empleado.mostrarTotalEmpleados());
    }
}
