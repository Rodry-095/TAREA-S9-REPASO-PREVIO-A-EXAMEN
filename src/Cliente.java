public class Cliente extends Persona{
    private String codigoCliente;
    private String tipoMembresia;

    //Constructor vacio
    public Cliente(){
    }

    //Constructor con parametros
    public Cliente(String nombre, String correo, int edad, String codigoCliente, String tipoMembresia){
        super(nombre, correo, edad);
        this.codigoCliente = codigoCliente;
        setTipoMembresia(tipoMembresia);
    }

    //Getters y setters
    public String getCodigoCliente(){
        return codigoCliente;
    }

    public void setCodigoCliente(String codigoCliente){
        this.codigoCliente = codigoCliente;
    }

    public String getTipoMembresia(){
        return tipoMembresia;
    }

    //Aqui el setter va con validaciones
    public void setTipoMembresia(String tipoMembresia){
        if(tipoMembresia.equalsIgnoreCase("Gold")
        || tipoMembresia.equalsIgnoreCase("Silver")
        || tipoMembresia.equalsIgnoreCase("Premiun")){
            this.tipoMembresia = tipoMembresia;
        }else{
            System.out.println("Tipo de membresia no valida.");
        }
    }

    //Hacemos overrride de to String
    @Override
    public String toString(){
        return super.toString() + "Codigo: " + codigoCliente +
                                  "Tipo de membresia: " + tipoMembresia;
    }

    //Ahora vamos a poner un metodo que diga que son iguales los codigos
    @Override
    public boolean equals(Object object){
        if(this == object){
            return true;
        }
        if (object == null || getClass() != object.getClass()){
            return false;
        }
        Cliente otro = (Cliente) object;
        return codigoCliente.equals(otro.codigoCliente);
    }

    //Override para hashset
    @Override
    public int hashCode(){
        return codigoCliente.hashCode();
    }
}
