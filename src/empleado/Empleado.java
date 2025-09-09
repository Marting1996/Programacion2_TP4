package empleado;

/**
 *
 * @author marti
 */
public class Empleado {
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    private static int totalEmpleados = 0 ;

    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;
    }
    
    //Constructor con valores por defecto
    public Empleado(int id, String nombre) {
        this(id, nombre, "Sin asignar", 0.0);
    }
    
    public Empleado(String nombre, String puesto) {
        this.id = ++totalEmpleados;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 50000.0;
    }
    
    //Salario por porcentaje
    public void actualizarSalario(double porcentaje) {
        if(porcentaje > 0) {
            this.salario += this.salario * (porcentaje / 100);
        }
    }
    
    //Salario por monto fijo
    public void actualizarSalarioMonto(double montoFijo) {
        if(montoFijo > 0) {
            this.salario += montoFijo;
        }
    }
    
    //Mostrar empleados
    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }

    @Override
    public String toString() {
        return "Empleado" + 
                "ID=" + id + 
                ", nombre=" + nombre + 
                ", puesto=" + puesto + 
                ", salario=" + salario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }   
    
}
