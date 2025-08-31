import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        RutinaController rt = new RutinaController();

        int opcion = 0;
        while(opcion != 5){
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Registrar miembro");
            System.out.println("2. Registrar entrenador");
            System.out.println("3. Agregar rutina");
            System.out.println("4. Ver estadisticas");
            System.out.println("5. Salir del programa");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("|||AGREGAR NUEVO MIEMBRO|||");
                    System.out.println("Ingrese su nombre");
                    String nombre = scanner.nextLine();
                    System.out.println("Ingrese su edad");
                    int edad = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Ingrese su peso");
                    double peso = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Ingrese su altura");
                    double altura = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Ingrese el tipo de membresia que desea");
                    System.out.println("Estandar||Premium||Deluxe");
                    String membresia = scanner.nextLine();
                    rt.registrarMiembro(nombre, edad, peso, altura, membresia);
                    System.out.println("Seleccione el numero de rutina que busca");
                    rt.mostrarRutinas();
                    int registro = scanner.nextInt();
                    scanner.nextLine();
                    rt.verificarCupos(registro);
                    break;

                case 2:
                    System.out.println("|||AGREGAR NUEVO ENTRENADOR|||");
                    System.out.println("Ingrese su nombre");
                    String nombreEntrenador = scanner.nextLine();
                    System.out.println("Ingrese el dia que dara clases");
                    String dia = scanner.nextLine();
                    System.out.println("Ingrese la hora que enseña");
                    String hora = scanner.nextLine();
                    System.out.println("Ingrese la rutina a enseñar");
                    String rutina = scanner.nextLine();
                    rt.registrarEntrenador(nombreEntrenador);
                break;

                case 3:
                    System.out.println("Ingrese el nombre de la rutina");
                    String crearRutina = scanner.nextLine();
                    System.out.println("Ingrese la cantidad de cupos disponibles");
                    int cupos = scanner.nextInt();
                    scanner.nextLine();
                    rt.crearRutina(crearRutina);
                    System.out.println("Rutina registrada correctamente");
                    break;

                case 4:
                    System.out.println("Total de miembros activos actualmente: " + rt.totalMiembros());
                    System.out.println("Total de rutinas activas actualmente: " + rt.totalRutinas());
                    String[] datos = rt.rutinas.get(rt.mayorCupo()).split("-");
                    System.out.println("Rutina con mas miembros: " + datos[0]);
                    break;
            }
        }
        scanner.close();
    }
}
