public class Main {
    public static void main(String[] args) {
        PedirDatos pd = new PedirDatos();

        String tituloJuego = pd.pedirCadena("Escribe el titulo del juego:");
        String genero = pd.pedirCadena("Escribe el genero:");
        int anioSalida = pd.pedirEntero("escribe el año de salida:");
        String creador = pd.pedirCadena("Escribe el creador del videojuego:");

        Videojuegos gears = new Videojuegos(tituloJuego,genero,anioSalida,creador);
        gears.mostrarInfo();

        PedirDatos pd2  =new PedirDatos();
        String titulo2Juego = pd.pedirCadena("Escribe el titulo del segundo videojuego");
        String genero2 = pd.pedirCadena("Escribe el genero del segundo videojuego:");
        int anioSalida2 = pd.pedirEntero("Escribe el año de salida:");
        String creador2 = pd.pedirCadena("Escribe el creador del videojuego:");
        
        Videojuegos gears2 = new Videojuegos(titulo2Juego,genero2,anioSalida2,creador2);
        gears2.mostrarInfo();
    }
}
