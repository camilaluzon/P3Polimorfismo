package abstractas.interfaz;

import abstractas.modelo.Empleado;
import abstractas.modelo.EmpleadoFijo;
import abstractas.modelo.EmpleadoHoras;

import java.util.ArrayList;
import java.util.List;

public class MainEmpleado {
    static void main() {
        List<Empleado> empleados = new ArrayList<Empleado>();
        //no se puede crear objtos de una clase abstracta
        //Empleado e = new Empleado();

        empleados.add(new EmpleadoFijo("Juan",1800));
        empleados.add(new EmpleadoHoras("Pedro",20,20));
        empleados.add(new EmpleadoHoras("Jose",40,15));
        empleados.add(new EmpleadoFijo("Carlota",2500));

        for(Empleado e: empleados) {
            System.out.println(e.obtenerResumen());
            System.out.println();
        }
    }
}
