import java.util.Scanner; //aqui usamos el scanner para leer desde la entrada de teclado para que el usuario ingrese informacion
public class PedirDatos {
    //esta es una clase, el archivo me lo llevo para todos los ejercicios
     //crear objeto, pedir cadena, entero o flotante
    private final Scanner sc;
    //constante: nunca cambiara

    //constructor se ejecuta primero, hace referencia a la variable que tengo declarada
    public PedirDatos(){ //constructor vacio
        this.sc = new Scanner(System.in);
    }

    public PedirDatos(Scanner sc){
        this.sc = sc;
    }
    

    //metodo para textos o cadenas
    //funciones verlo como funciones 
    public String pedirCadena(String mensaje){

        //metodo publico y recibira como parametro string que me regresara cadena
        while(true){ //break dentro de un switch 
            //el mensaje que se mostrara, se va a almcenar en la variable cadenatemporal

            //entramos al ciclo y mostrara primero al mensaje
            //se almacena en cadenaTemporal lo que escriba el usuario, trim elimina los espacios

            System.out.println(mensaje+":");
            String cadenaTemporal = sc.nextLine().trim();
            if(!cadenaTemporal.isEmpty()){//si , no es vacio la cadena temporal vamos a devolver su valor
                return cadenaTemporal; 
                //vamos a devolver cadena, rompe el while, en caso de que la cadena no este vacia, y regresa la informacion a dondde fue llamado    
            //el signo haacia abajo es negacion, no esta vacio, isEmpty, si la cadena no estA vacia regresa lo que tenga
            //validacion que no meta numeros, delimitar el minimo y maximo
            }
            System.out.println("Error el campo no puede estar vacio y no puede seguir");
        }
    }

    //metodo para numeros enteros
    //devuelve entero pero recibe mensaje
    //"sobrecarga de metodos"
    public int pedirEntero(String mensaje){
        return pedirEntero(mensaje,1,Integer.MAX_VALUE);

        //va a llamar a otro pero le regresa mensaje y le asignara el valor1
        //me duelve el numero maximo y se lo pasa a esta funcion
        //cuando le ingrese edad en este metodo estara llamando
    }
    public int pedirEntero(String mensaje, int min, int max){
        //si le ingreso un minimo o maximo al tipo de dato int se cumplira esta funcion

        while(true){//con un true para que se este repitiendo
            System.out.println(mensaje+ ":"); //edad,
            //cuantos hijos,dia de la semana, meses, etc todo lo que sea entero
            try { //hace la magia; evita que se rompa mi programa, manejo de errores
                //se declara la variable temporal
                 
                                     //lo vas a pasar a entero, pero le tienes que quitar los espacios para que le quede el numero, y lo pasara a entero
                int numeroTemporal = Integer.parseInt(sc.nextLine().trim());
                //lo que yo escriba, primero lo toma como texto, lo toma como cadena pero parseint si tiene espacios lo va a eliminar 
                //al momento que yo escriba edad lo toma como una cadena y lo que hace es eliminar espacios, si no tiene al principio, busca el enter, lo identifca string lo convierte con parseInt a entero
                if (numeroTemporal >= min && numeroTemporal <= max) {

                    //validamos que se cumpla el minimo y el maximo
                    //si se ciumple
                    //regresa el valor que ingreso el usuario
                    return numeroTemporal;
                }
                System.out.println("Error el numero debe estar entre "+min+" y "+max);
            } catch (NumberFormatException e) {
                //si no se cumple sacara el mensaje entrada invalida
                System.out.println("Entrada invalida, por favor ingresa un numero entero"); 
            }
        }
    }

    //metodo para numeros decimales
    public double pedirDecimal(String mensaje) {
        return pedirDecimal(mensaje,0.01,Double.MAX_VALUE);
    }

    public double pedirDecimal(String mensaje, double min, double max){
        while (true) { //se ejecutara este dependiendo, manejamos el punto decimal
            System.out.println(mensaje+ ": ");
            try {
                double numeroTemporal = Double.parseDouble(sc.nextLine().trim().replace(",", ":"));
                //reemplazo la coma, busca que no tenga comas, quita los espacios y lo pasa(convierte) a flotante, primero busca eneter, eliminar espacios, busca que no tenga comas
                if (numeroTemporal >= min && numeroTemporal <= max) {
                    //validamos con el if
                    return numeroTemporal;
                }
                System.out.println("Error: el numero debe estar entre " + min + " y " + max);
            } catch(NumberFormatException e) {//en caso de que no se cumpla entra al try catch
                System.out.println("Entrada invalida. por favor ingresa un numero entero");
            }
        }
    }

    //para capturar un solo caracter
    public char pedirChar(String mensaje) {
        //crea un ciclo finito, el programa no saldra hasta que el usuario escriba algo correcto y se ejecute el return.
        while(true) {
            System.out.println(mensaje+ ":");
            try { //si algo falla al leer en la consola, el catch evita que el programa se cierre y muestra un mensaje de error
                String entrada = sc.nextLine().trim(); 
                //leemos lo que el usuario escribio como si fuera un texto normal y le quita espacios vacios a los lados con trim
                if(entrada.length() == 1){
                    //empezamos validacion , un char es un solo caracter, si escribe hola (largo 4) esta condicion es falsa y le pid eque repita
                    return entrada.charAt(0); //si el largo es 1, tomamos esa unica letra(la posicion 0) y la devuelve.
                }
                //si no tiene longitud 1, se lanza manualmente una excepsion o se muestra error
                System.out.println("Error: debes ingresar exactamente un caracter.");
            } catch (Exception e) {
                System.out.println("Ocurrio un error, intentarlo de nuevo.");
            }
        }
    }

        public boolean pedirBoolean(String mensaje) {
            while (true) {
             System.out.println(mensaje + " (S/N):");
             try {
            String entrada = sc.nextLine().trim().toLowerCase();
            
            // Si es afirmativo, regresamos true y rompemos el ciclo
            if (entrada.equals("s") || entrada.equals("si")) {
                return true;
            } 
            
            // Si es negativo, regresamos false y rompemos el ciclo
            if (entrada.equals("n") || entrada.equals("no")) {
                return false;
            }

            // Si llegó aquí es porque no escribió nada de lo anterior
            System.out.println("Error: Por favor responde con S o N.");
            
        } catch (Exception e) { 
            System.out.println("Error en la entrada.");
        }
    }
    }
}


