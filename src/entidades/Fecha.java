package entidades;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Fecha {

    private LocalDate fecha;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Fecha(int dia, int mes, int anio) {
        this.fecha = LocalDate.of(anio, mes, dia);
    }

    public Fecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public static Fecha hoy() {
        return new Fecha(LocalDate.now());
    }

    // Suma o resta días (para agregar retrasos o adelantar tareas)
    public void modificarDias(int dias) {
        this.fecha = this.fecha.plusDays(dias);
    }

    public LocalDate getLocalDate() {
        return fecha;
    }

    @Override
    public String toString() {
        return fecha.format(FORMATO);
    }
}
