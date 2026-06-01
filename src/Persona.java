public class Persona {
    //Atributos privados
    private String nombre;
    private String correo;
    private int edad;

    //Constructor vacio
    public Persona(){
    }

    //Constructor con parametros
    public Persona(String nombre, String correo, int edad){
        this.nombre = nombre;
        setCorreo(correo);
        setEdad(edad);
    }

    //Getters y setters
   public String getNombre(){
        return nombre;
   }

   public void setNombre(String nombre){
        this.nombre = nombre;
   }

   public String getCorreo(){
        return correo;
   }

   public void setCorreo(String correo){
        if(correo.contains("@")){
            this.correo = correo;
        }else{
            System.out.println("Correo no valido. ");
        }
   }

   public int edad(){
        return edad;
   }

   public void setEdad(int edad){
        if(edad >=18 && edad <=60){
            this.edad = edad;
        }else{
            System.out.println("Edad no valida.");
        }
   }

   //Override para el metodo to string
   @Override
    public String toString(){
        return "Nombre:" + nombre +
                "Correo:" + correo +
                "Edad: " + edad;
   }





}
