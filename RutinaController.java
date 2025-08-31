import java.util.ArrayList;

public class RutinaController{
    ArrayList<Miembros> miembro = new ArrayList<>();
    ArrayList<String> rutinas = new ArrayList<>();
    ArrayList<String> entrenadores = new ArrayList<>();
    ArrayList<Integer> cupos = new ArrayList<>();

    public String verificarCupos(int rutina){
        if (cupos.get(rutina-1)<20){
            cupos.set(rutina-1, cupos.get(rutina-1)+1);
            return "Miembro registrado";
        }
        else {
            return "No hay cupos disponibles";
        }
    }

    public void registrarMiembro(String nombre, int edad, double peso, double altura, String membresia){
        int id = miembro.size()+1;
        Miembros nuevoMiembro = new Miembros(id, nombre, edad, peso, altura, membresia);
        miembro.add(nuevoMiembro);
    }

    public void registrarEntrenador(String nombre){
    for (int i=0;i<entrenadores.size();i++){
        if (!nombre.toLowerCase().replaceAll(" ","").equals(entrenadores.get(i))) {
            entrenadores.add(nombre.toLowerCase().trim());
        }
    }
}

    public void crearRutina(String rutina){
        boolean creado = false;
        for(int i=0; i<rutinas.size(); i++){
            if(rutina.toLowerCase().replaceAll(" ","").equals(rutinas.get(i))){
                creado=true;
            }
        }
        if (creado==false){
            rutinas.add(rutina.toLowerCase().replaceAll(" ",""));
            cupos.add(0);
        }
    }

    public void mostrarMiembros(){
        for (Miembros m : miembro){
            System.out.println("ID: " + m.getID() + " Nombre: " + m.getNombre());
        }
    }

    public void mostrarRutinas(){
        for (int i = 0; i < rutinas.size(); i++){
            System.out.println((i+1) + ") " + rutinas.get(i));
        }
    }

    public void mostrarEntrenadores(){
        for (int i = 0; i < entrenadores.size(); i++){
            System.out.println((i+1) + ") " + entrenadores.get(i));
        }
    }

    public int mayorCupo(){
        int mayor=0; 
        int temp=0;
        for (int i=0; i<cupos.size();i++){
            if (cupos.get(i)>temp){
                temp = cupos.get(i);
                mayor=i;
            }
        }
        return mayor;
    }

    public int totalMiembros(){
        return miembro.size();
    }

    public int totalRutinas(){
        return rutinas.size();
    }
}