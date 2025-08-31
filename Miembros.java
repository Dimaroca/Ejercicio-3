public class Miembros{
    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private double altura;
    private String membresia;

    public Miembros(int id, String nombre, int edad, double peso, double altura, String membresia){
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.altura = altura;
        this.membresia = membresia;
    }

    public int getID(){
        return id;
    }

    public String getNombre(){
        return nombre;
    }

    public int getEdad(){
        return edad;
    }

    public double getPeso(){
        return peso;
    }

    public double getAltura(){
        return altura;
    }

    public String getMembresia(){
        return membresia;
    }
}