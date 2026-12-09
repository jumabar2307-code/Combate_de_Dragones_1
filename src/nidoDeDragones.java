import java.util.Scanner;

public class nidoDeDragones {
    public static dragon dragon1 = null;
    public static dragon dragon2 = null;
    public static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Iniciando creacion de dragones...");
        dragon1 = new dragon("null", 15,0,0,0,0,"null","null");
        dragon2 = new dragon("null", 15,0,0,0,0,"null","null");
        creadorDeDragon1(dragon1);
        creadorDeDragon2(dragon2);
        System.out.println("Iniciando Simulador...");
        simuladorDeDragones();
    }

    public static void creadorDeDragon1(dragon dragon1) {
        System.out.println("Jugador 1");
        System.out.println("=========");
        System.out.println("Creando tu dragon...");

        //Nombre
        System.out.print("Introduce un nombre para tu dragon -> ");
        String nombre1 = entrada.nextLine();
        dragon1.setNombre(nombre1);

        //Tipo
        System.out.println("Elige un tipo");
        System.out.println( "(1) Fuego");
        System.out.println( "(2) Agua");
        System.out.println( "(3) Tierra");
        System.out.println( "(?) ??????");
        System.out.print("Introduce el numero -> ");

        String respuesta = entrada.nextLine();
        if (respuesta.equals("1")){
            dragon1.setTipo("Fuego");
            dragon1.setLlamaradas(5);
            dragon1.setDañoLlamarada(3);
        } else if (respuesta.equals("2")) {
            dragon1.setTipo("Agua");
            dragon1.setLlamaradas(3);
        } else if (respuesta.equals("3")){
            dragon1.setTipo("Tierra");
            dragon1.setLlamaradas(1);
        } else {
            dragon1.setTipo("Sombra");
            dragon1.setLlamaradas(3);
        }

        //Habitad
        System.out.println("Elige un Habitad");
        System.out.println( "(1) Volcan");
        System.out.println( "(2) Oceano");
        System.out.println( "(3) Montaña");
        System.out.println( "(?) ??????");
        System.out.print("Introduce el numero -> ");

        respuesta = entrada.nextLine();
        if (respuesta.equals("1")){
            dragon1.setHabitad("Volcan");
        } else if (respuesta.equals("2")) {
            dragon1.setHabitad("Oceano");
        } else if (respuesta.equals("3")){
            dragon1.setHabitad("Montaña");
        } else {
            dragon1.setHabitad("El_Vacio");
        }
        System.out.println(dragon1);

        return;
    }

    public static void creadorDeDragon2(dragon dragon2){
        System.out.println("Jugador 2");
        System.out.println("=========");
        System.out.println("Creando tu dragon...");

        //Nombre
        System.out.print("Introduce un nombre para tu dragon -> ");
        String nombre2 = entrada.nextLine();
        dragon2.setNombre(nombre2);

        //Tipo
        System.out.println("Elige un tipo");
        System.out.println( "(1) Fuego");
        System.out.println( "(2) Agua");
        System.out.println( "(3) Tierra");
        System.out.println( "(?) ??????");
        System.out.print("Introduce el numero -> ");

        String respuesta = entrada.nextLine();
        if (respuesta.equals("1")){
            dragon2.setTipo("Fuego");
            dragon2.setLlamaradas(5);
        } else if (respuesta.equals("2")) {
            dragon2.setTipo("Agua");
            dragon2.setVida(17);
            dragon2.setLlamaradas(4);
        } else if (respuesta.equals("3")){
            dragon2.setTipo("Tierra");
            dragon2.setVida(20);
        } else {
            dragon2.setTipo("Sombra");
            dragon2.setVida(10);
            dragon2.setLlamaradas(10);
        }

        //Habitad
        System.out.println("Elige un Habitad");
        System.out.println( "(1) Volcan");
        System.out.println( "(2) Oceano");
        System.out.println( "(3) Montaña");
        System.out.println( "(?) ??????");
        System.out.print("Introduce el numero -> ");

        respuesta = entrada.nextLine();
        if (respuesta.equals("1")){
            dragon2.setHabitad("Volcan");
        } else if (respuesta.equals("2")) {
            dragon2.setHabitad("Oceano");
        } else if (respuesta.equals("3")){
            dragon2.setHabitad("Montaña");
        } else {
            dragon2.setHabitad("El_Vacio");
        }
        System.out.println(dragon2);

        return;
    }

    private static void simuladorDeDragones() {

        System.out.println("...............");
        System.out.println(".(1) Combatir .");
        System.out.println(".(4) salir    .");
        System.out.println("...............");
        System.out.print("Introduce un numero -> ");
        int respuesta = entrada.nextInt();
        entrada.nextLine();
        while (respuesta != 4){
            if (dragon1.getVida()>0){
                jugador1();
            } else {
                System.out.println("//////////////////////////////////////////");
                System.out.println("Jugador 2 ha ganado el combate de dragones");
                System.out.println("//////////////////////////////////////////");
                return;
            }
            if (dragon2.getVida()>0){
                jugador2();
            } else {
                System.out.println("//////////////////////////////////////////");
                System.out.println("Jugador 1 ha ganado el combate de dragones");
                System.out.println("//////////////////////////////////////////");
                return;
            }
        }
    }

    private static void jugador1(){
        System.out.println("Turno del Jugador 1");
        System.out.println("===================");
        System.out.println("(1) Atacar");
        System.out.println("(2) Alimentar");
        System.out.println("(3) Llamarada (3 de daño)");
        System.out.print("    -----> ");
        int respuesta = entrada.nextInt();
        entrada.nextLine();
        if (respuesta == 1){
            dragon2.setVida(dragon2.getVida()-2); //Ataque
        } else if (respuesta ==2) {
            dragon1.setVida(dragon1.getVida()+1); //Comer
        } else if ((respuesta == 3) && dragon1.getLlamaradas()>0) {
            dragon2.setVida(dragon2.getVida()-3);
            dragon1.setLlamaradas(dragon1.getLlamaradas()-1); //Llamarada
        } else {
            System.out.println("No seleccionaste nada, pierdes el turno");
        }
        System.out.print(dragon1.getNombre() + "---> ");
        System.out.println("Vida="+dragon1.getVida() + "  Llamaradas="+ dragon1.getLlamaradas() );
        System.out.print(dragon2.getNombre() + "---> ");
        System.out.println("Vida="+dragon2.getVida() + "  Llamaradas="+ dragon2.getLlamaradas() );
    }

    private static void jugador2(){
        System.out.println("Turno del Jugador 2");
        System.out.println("===================");
        System.out.println("(1) Atacar");
        System.out.println("(2) Alimentar");
        System.out.println("(3) Llamarada (3 de daño)");
        System.out.print("    -----> ");
        int respuesta = entrada.nextInt();
        entrada.nextLine();
        if (respuesta == 1){
            dragon1.setVida(dragon1.getVida()-2); //Ataque
        } else if (respuesta ==2) {
            dragon2.setVida(dragon2.getVida()+1); //Comer
        } else if ((respuesta == 3) && dragon2.getLlamaradas()>0) {
            dragon1.setVida(dragon1.getVida()-3);
            dragon2.setLlamaradas(dragon2.getLlamaradas()-1); //Llamarada
        } else {
            System.out.println("No seleccionaste nada, pierdes el turno");
        }
        System.out.print(dragon1.getNombre() + "---> ");
        System.out.println("Vida="+dragon1.getVida() + "  Llamaradas="+ dragon1.getLlamaradas() );
        System.out.print(dragon2.getNombre() + "---> ");
        System.out.println("Vida="+dragon2.getVida() + "  Llamaradas="+ dragon2.getLlamaradas() );
    }
}
