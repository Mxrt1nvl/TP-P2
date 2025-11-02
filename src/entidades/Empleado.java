package entidades;

public abstract class Empleado {
private String nombre;
private int legajo;
private boolean ocupado;
private int cantidadRetrasos;


public Empleado(String nombre, int legajo){
    this.nombre = nombre;
    this.legajo= legajo;
    this.ocupado = false;
    this.cantidadRetrasos = 0;
}

public boolean estaOcupado(){
    return  ocupado;
}

public void cambiarOcupado(boolean estado){
    this.ocupado = estado;
}

public int obtenerCantRetrasos(){
    return  cantidadRetrasos;
}

public void sumarRetraso(){
    cantidadRetrasos++;
}

public boolean tuvoRetraso(){
    return  cantidadRetrasos > 0;
}

public abstract double calcularPago(double diasTrabajados, double horasTrabajadas, boolean sinRetrasos);

//GETTERS Y SETTERS

public String getNombre(){
    return  nombre;
}

public int getLegajo(){
    return  legajo;
}
public void setNombre(String nombre){
    this.nombre = nombre;
}
public void setLegajo(int legajo){
    this.legajo = legajo;
}

@Override
public String toString(){
    StringBuilder sb = new StringBuilder();
    sb.append("Empleado [")
       .append("Nombre: ").append(nombre)
       .append(", Legajo: ").append(legajo)
       .append(", Ocupado: ").append(ocupado)
       .append(", Cant. Retrasos: ").append(cantidadRetrasos)
       .append("]");
       return sb.toString();
}


}
