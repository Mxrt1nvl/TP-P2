package entidades;

public class EmpleadoContratado extends Empleado {

    private double valorHora;

    //Const.
    public EmpleadoContratado (String nombre, int legajo,double valorHora){
        super(nombre, legajo);
        this.valorHora=valorHora;
    }


    @Override
    public double calcularPago(double diasTrabajados, double horasTrabajadas, boolean sinRetrasos){
       return  horasTrabajadas*valorHora;
        
    }

    //GETTERS Y SETTERS

    public double  getvalorHora(){
        return  valorHora;
    }
    public void setValorHora(double  valorHora){
        this.valorHora = valorHora;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Empleado Contratado [")
          .append("Nombre: ").append(getNombre())
          .append(", Legajo: ").append(getLegajo())
          .append(", Valor Hora: ").append(valorHora)
          .append("]");
          return sb.toString();
    }
}
