package entidades;


public class EmpleadoPermanente extends Empleado {
    private double valorDia;
    private String categoria;


      //Const.
    public EmpleadoPermanente(String nombre, int legajo , double valorDia,String categoria){
        super(nombre,legajo);
        this.valorDia=valorDia;
        this.categoria= categoria;
    }

    @Override
    public double calcularPago(double diasTrabajados, double horasTrabajadas, boolean  sinRetrasos){
        double pago= diasTrabajados*valorDia;
        if(sinRetrasos){
            pago+=pago*0.02;
        }
        return pago;
    }

    //GETTERS Y SETTERS

    public double getValorDia(){
        return  valorDia;
    }
    public void setValorDia(double valorDia){
        this.valorDia = valorDia;
    }
    public String getCategoria(){
        return  categoria;
    }
    public void setCategoria(String categoria){
        this.categoria = categoria;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Empleado Permanente [")
          .append("Nombre: ").append(getNombre())
          .append(", Legajo: ").append(getLegajo())
          .append(", Valor Día: ").append(getValorDia())
          .append(", Categoría: ").append(getCategoria())
          .append("]");
          return sb.toString();
    }

}
