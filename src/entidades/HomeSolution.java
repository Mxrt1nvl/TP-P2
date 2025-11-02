package entidades;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HomeSolution implements IHomeSolution {

    private Map<Integer, Proyecto> proyectos;
    private Map<Integer, Empleado> empleados;


    //CONST
    public HomeSolution(){
        this.proyectos = new  HashMap<>();
        this.empleados = new  HashMap<>();
    }

     @Override
    public void registrarEmpleado(String nombre, double valor) throws IllegalArgumentException {
        if (nombre == null || nombre.isEmpty() || valor <= 0)
            throw new IllegalArgumentException("Datos de empleado inválidos");

        int legajo = empleados.size() + 1; 
        Empleado nuevo = new EmpleadoContratado(nombre, legajo, valor);
        empleados.put(legajo, nuevo);
    }

    @Override
    public void registrarEmpleado(String nombre, double valor, String categoria) throws IllegalArgumentException {
        if (nombre == null || nombre.isEmpty() || valor <= 0 || categoria == null || categoria.isEmpty())
            throw new IllegalArgumentException("Datos de empleado inválidos");

        int legajo = empleados.size() + 1; 
        Empleado nuevo = new EmpleadoPermanente(nombre, legajo, valor, categoria);
        empleados.put(legajo, nuevo);
    }

   
    @Override
    public void registrarProyecto(String[] titulos, String[] descripcion, double[] dias,
                                  String domicilio, String[] cliente, String inicio, String fin)
            throws IllegalArgumentException {

        if (cliente == null || cliente.length < 3)
            throw new IllegalArgumentException("Datos del cliente incompletos");

        int nroProyecto = proyectos.size() + 1;
        Fecha fInicio = Fecha.hoy();
        Fecha fFin = Fecha.hoy();

        Proyecto nuevo = new Proyecto(nroProyecto, cliente[0], domicilio, cliente[2], cliente[1], fInicio, fFin);

        for (int i = 0; i < titulos.length; i++) {
            nuevo.agregarTarea(titulos[i], descripcion[i], dias[i]);
        }

        proyectos.put(nroProyecto, nuevo);
    }


    @Override
    public void asignarResponsableEnTarea(Integer numero, String titulo) throws Exception {
        Proyecto p = getProyecto(numero);
        if (p.estaFinalizado())
            throw new Exception("El proyecto ya está finalizado");

        for (Empleado e : empleados.values()) {
            if (!e.estaOcupado()) {
                p.reasignarEmpleado(titulo, e);
                return;
            }
        }
        throw new Exception("No hay empleados disponibles para asignar");
    }

    @Override
    public void asignarResponsableMenosRetraso(Integer numero, String titulo) throws Exception {
        Proyecto p = getProyecto(numero);
        if (p.estaFinalizado())
            throw new Exception("El proyecto ya está finalizado");

        Empleado mejor = null;
        for (Empleado e : empleados.values()) {
            if (!e.estaOcupado()) {
                if (mejor == null || e.obtenerCantRetrasos() < mejor.obtenerCantRetrasos()) {
                    mejor = e;
                }
            }
        }
        if (mejor == null)
            throw new Exception("No hay empleados libres para asignar");

        p.reasignarEmpleado(titulo, mejor);
    }

    @Override
    public void registrarRetrasoEnTarea(Integer numero, String titulo, double cantidadDias)
            throws IllegalArgumentException {
        Proyecto p = getProyecto(numero);
        if (cantidadDias <= 0)
            throw new IllegalArgumentException("Días de retraso inválidos");
        p.registrarRetraso(titulo, cantidadDias);
    }

    @Override
    public void agregarTareaEnProyecto(Integer numero, String titulo, String descripcion, double dias)
            throws IllegalArgumentException {
        Proyecto p = getProyecto(numero);
        if (p.estaFinalizado())
            throw new IllegalArgumentException("El proyecto ya está finalizado");
        p.agregarTarea(titulo, descripcion, dias);
    }

    @Override
    public void finalizarTarea(Integer numero, String titulo) throws Exception {
        Proyecto p = getProyecto(numero);
        p.finalizarTarea(titulo);
    }

    @Override
    public void finalizarProyecto(Integer numero, String fin) throws IllegalArgumentException {
        Proyecto p = getProyecto(numero);
        p.cambiarFinalizado();
    }



    @Override
    public void reasignarEmpleadoEnProyecto(Integer numero, Integer legajo, String titulo) throws Exception {
        Proyecto p = getProyecto(numero);
        Empleado nuevo = getEmpleado(legajo);
        p.reasignarEmpleado(titulo, nuevo);
    }

    @Override
    public void reasignarEmpleadoConMenosRetraso(Integer numero, String titulo) throws Exception {
        Proyecto p = getProyecto(numero);

        Empleado mejor = null;
        for (Empleado e : empleados.values()) {
            if (!e.estaOcupado()) {
                if (mejor == null || e.obtenerCantRetrasos() < mejor.obtenerCantRetrasos()) {
                    mejor = e;
                }
            }
        }
        if (mejor == null)
            throw new Exception("No hay empleados disponibles");

        p.reasignarEmpleado(titulo, mejor);
    }

   

    @Override
    public double costoProyecto(Integer numero) {
        Proyecto p = getProyecto(numero);
        return p.calcularCostoTotal();
    }

    @Override
    public List<Tupla<Integer, String>> proyectosFinalizados() {
        List<Tupla<Integer, String>> lista = new ArrayList<>();
        for (Proyecto p : proyectos.values()) {
            if (p.estaFinalizado())
                lista.add(new Tupla<>(p.getNroProyecto(), p.getDireccion()));
        }
        return lista;
    }

    @Override
    public List<Tupla<Integer, String>> proyectosPendientes() {
        List<Tupla<Integer, String>> lista = new ArrayList<>();
        for (Proyecto p : proyectos.values()) {
            if (!p.estaFinalizado() && p.getTareas().isEmpty())
                lista.add(new Tupla<>(p.getNroProyecto(), p.getDireccion()));
        }
        return lista;
    }

    @Override
    public List<Tupla<Integer, String>> proyectosActivos() {
        List<Tupla<Integer, String>> lista = new ArrayList<>();
        for (Proyecto p : proyectos.values()) {
            if (!p.estaFinalizado() && !p.getTareas().isEmpty())
                lista.add(new Tupla<>(p.getNroProyecto(), p.getDireccion()));
        }
        return lista;
    }

    @Override
    public Object[] empleadosNoAsignados() {
        List<Integer> libres = new ArrayList<>();
        for (Empleado e : empleados.values()) {
            if (!e.estaOcupado())
                libres.add(e.getLegajo());
        }
        return libres.toArray();
    }

    @Override
    public boolean estaFinalizado(Integer numero) {
        return getProyecto(numero).estaFinalizado();
    }

    @Override
    public int consultarCantidadRetrasosEmpleado(Integer legajo) {
        Empleado e = getEmpleado(legajo);
        return e.obtenerCantRetrasos();
    }

    @Override
    public List<Tupla<Integer, String>> empleadosAsignadosAProyecto(Integer numero) {
        Proyecto p = getProyecto(numero);
        List<Tupla<Integer, String>> lista = new ArrayList<>();
        for (Empleado e : p.devolverHistorial()) {
            lista.add(new Tupla<>(e.getLegajo(), e.getNombre()));
        }
        return lista;
    }

    
    @Override
    public Object[] tareasProyectoNoAsignadas(Integer numero) {
        Proyecto p = getProyecto(numero);
        List<String> sinAsignar = new ArrayList<>();
        for (Tarea t : p.getTareas().values()) {
            if (t.getEmpleado() == null)
                sinAsignar.add(t.getTitulo());
        }
        return sinAsignar.toArray();
    }

    @Override
    public Object[] tareasDeUnProyecto(Integer numero) {
        Proyecto p = getProyecto(numero);
        List<String> lista = new ArrayList<>();
        for (Tarea t : p.getTareas().values()) {
            lista.add(t.getTitulo());
        }
        return lista.toArray();
    }

    @Override
    public String consultarDomicilioProyecto(Integer numero) {
        Proyecto p = getProyecto(numero);
        return p.getDireccion();
    }

    @Override
    public boolean tieneRestrasos(Integer legajo) {
        Empleado e = getEmpleado(legajo);
        return e.tuvoRetraso();
    }

    @Override
    public List<Tupla<Integer, String>> empleados() {
        List<Tupla<Integer, String>> lista = new ArrayList<>();
        for (Empleado e : empleados.values()) {
            lista.add(new Tupla<>(e.getLegajo(), e.getNombre()));
        }
        return lista;
    }

    @Override
    public String consultarProyecto(Integer numero) {
        Proyecto p = getProyecto(numero);
        return p.toString();
    }

    
    private Proyecto getProyecto(Integer numero) {
        Proyecto p = proyectos.get(numero);
        if (p == null)
            throw new IllegalArgumentException("Proyecto no encontrado: " + numero);
        return p;
    }

    private Empleado getEmpleado(Integer legajo) {
        Empleado e = empleados.get(legajo);
        if (e == null)
            throw new IllegalArgumentException("Empleado no encontrado: " + legajo);
        return e;
    }
}
