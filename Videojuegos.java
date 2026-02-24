public class Videojuegos {
    String nombre;
    String genero;
    int anioSalida;
    String creador;
    static String tipo = "Videojuego";
    //constructores
    //constructor vacio 
    public Videojuegos(){

    }

    //constructor con parametros
    public Videojuegos(String nombre, String genero, int anioSalida, String creador){
        this.nombre  =nombre;
        this.genero = genero;
        this.anioSalida = anioSalida;
        this.creador = creador;
    }

    //Mostrar informacion
    public void mostrarInfo(){
        System.out.println("Titulo del Videojuego " + this.nombre);
        System.out.println("Genero " + this.genero);
        System.out.println("Año : " + this.anioSalida);
        System.out.println("Creador " + this.creador);
        System.out.println("Tipo " + this.tipo);
        System.out.println("ESTA ES LA INFORMACION DE LOS VIDEOJUEGOS TOP 20");

    }
}