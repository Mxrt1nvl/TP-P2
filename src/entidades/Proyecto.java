package entidades;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Proyecto {
    private int nroProyecto;
    private String cliente;
    private String direccion;
    private String telefono;
    private String email;
    private Fecha fechaInicio;
    private Fecha fechaEstimada;
    private Fecha fechaReal;
    private Map<String, Tarea> tareas;
    private boolean finalizado;
    private double costoFinal;
    private List<Empleado> historialEmpleado;

    public Proyecto(int nro,String cliente,String dir,String telefono,String email, Fecha ini, Fecha finEstimada){
        this.nroProyecto = nro;
        this.cliente = cliente;
        this.direccion = dir;
        this.telefono = telefono;
        this.email = email;
        this.fechaInicio = ini;
        this.fechaEstimada= finEstimada;
        this.tareas= new HashMap<>();
        this.finalizado = false;
        this.costoFinal = 0.0;
        this.historialEmpleado = new ArrayList<>();
    }

    public void agregarTarea(String titulo, String descripcion, double diasEstimados){
        if(finalizado)
            throw  new IllegalStateException("El proyecto ya esta finalizado");
        if(titulo == null || descripcion == null || diasEstimados <=0)
            throw new IllegalArgumentException("Datos de tarea invalidas");
        if(tareas.containsKey(titulo))
            throw new IllegalArgumentException("Ya existe una tarea con ese título");
        
        Tarea nueva = new Tarea(titulo,descripcion,diasEstimados);
        tareas.put(titulo, nueva);

        fechaEstimada.modificarDias((int) diasEstimados);
        fechaReal = new Fecha(fechaEstimada.getLocalDate());
    }

    public void reasignarEmpleado(String tituloTarea, Empleado nuevo){
        if(!tareas.containsKey(tituloTarea))
            throw  new  IllegalArgumentException ("No existe la tarea:  "+tituloTarea);
        
        Tarea t=tareas.get(tituloTarea);

        Empleado anterior = t.getEmpleado();

        if(anterior != null)
            historialEmpleado.add(anterior);
        
        t.cambiarResponsable(nuevo);
        historialEmpleado.add(nuevo);
    }

    public void registrarRetraso(String tituloTarea, double diasRetraso){
        if(!tareas.containsKey(tituloTarea))
            throw new IllegalArgumentException("No existe la tarea: "+ tituloTarea);
        if(diasRetraso <= 0)
            throw new IllegalArgumentException("Dias de retraso invalidos");

        Tarea t = tareas.get(tituloTarea);
        t.agregarRetrasoDias(diasRetraso);
        actualizarFechaRealFin();
    }

    public void actualizarFechaRealFin(){
        double totalRetrasos = 0;
        for(Tarea t : tareas.values()){
            totalRetrasos += t.getRetraso();
        }
        fechaReal.modificarDias((int) totalRetrasos);
    }

    public void finalizarTarea(String tituloTarea){
        Tarea t = tareas.get(tituloTarea);
        if(t == null)
            throw new  IllegalArgumentException("No existe la tarea: "+tituloTarea);
        
        
        t.marcarFinalizada();
        Empleado e = t.getEmpleado();
        if(e != null)
            historialEmpleado.add(e);
        
        boolean todasFinalizadas = true;
        for(Tarea tarea: tareas.values()){
            if(!tarea.estaFinalizada()){
                todasFinalizadas=false;
                break;
            }
        }
        if(todasFinalizadas){
            cambiarFinalizado();
        }
    }

    public void cambiarFinalizado(){
        this.finalizado=true;
        this.fechaReal=Fecha.hoy();
        this.costoFinal= calcularCostoTotal();
    }

    public boolean estaFinalizado(){
        return finalizado;
    }

    public double calcularCostoTotal(){
        double total = 0;
        boolean huboRetraso = false;

        for(Tarea t:tareas.values()){
            if(t.getRetraso() >0) huboRetraso = true;
            Empleado emp = t.getEmpleado();

            if(emp != null){
                double costo =emp.calcularPago(t.getDuracionDias(), t.devolverHorasTrabajadas(), t.getRetraso() == 0);
                total += costo;
            }
        }
        total *= (huboRetraso ? 1.25 : 1.35);

        for(Empleado e : historialEmpleado){
            if(e instanceof EmpleadoPermanente && !e.tuvoRetraso()){
                total +=total * 0.02;
            } 
        }
        return total;
        
    }

    public List<Empleado> devolverHistorial(){
        Set<Empleado> unicos = new HashSet<>(historialEmpleado);
        return  new ArrayList<>(unicos);
    }

    // ====== Getters ======
    public int getNroProyecto() { return nroProyecto; }
    public String getCliente() { return cliente; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public Fecha getFechaInicio() { return fechaInicio; }
    public Fecha getFechaEstimada() { return fechaEstimada; }
    public Fecha getFechaReal() { return fechaReal; }
    public boolean getFinalizado() { return finalizado; }
    public double getCostoFinal() { return costoFinal; }
    public Map<String, Tarea> getTareas() { return tareas; }
    public List<Empleado> getHistorialEmpleados() { return historialEmpleado; }

}
