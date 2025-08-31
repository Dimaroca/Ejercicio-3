

public class Entrenador{
    private String nombre;
    private String dia;
    private String hora;
    private String rutina;

    public Entrenador(String nombre, String dia, String hora, String rutina){
        this.nombre=nombre;
        this.dia=dia;
        this.hora=hora;
        this.rutina=rutina;
    }

    public String getNombre(){
        return nombre;
    }

    public String getDia(){
        return dia;
    }

    public String getHora(){
        return hora;
    }

    public String getRutina(){
        return rutina;
    }
}