import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Cafeteria implements CrudPedido{
    private String nombreCafeteria;
    private HashSet<Cliente> clientes = new HashSet<>();
    private Map<String, Double> mapaPedidos = new HashMap<>();

    //Constructor de cafeteria
    public Cafeteria(String nombreCafeteria){
        this.nombreCafeteria = nombreCafeteria;
    }

    //Metodo para agregar cliente
    public void agregarCliente(Cliente cliente){
        if(clientes.add(cliente)){
            System.out.println("Cliente registrado correctamente.");
        }else{
            System.out.println("Error. Cliente duplicado.");
        }
    }

    //Metodo para mostrar a los clientes
    public void mostrarInfo(){
        if(clientes.isEmpty()){
            System.out.println("No hay clientes registrados.");
            return;
        }
        for (Cliente cliente:clientes){
            System.out.println(cliente);
            System.out.println("---------------------------------------");
        }
    }

    //Metodo para buscar al cliente por correo
    public Cliente buscarCliente(String correo){
        for(Cliente cliente:clientes){
            if(cliente.getCorreo().equalsIgnoreCase(correo)){
                return cliente;
            }
        }
        return null;
    }

    //Override para registrar pedido
    @Override
    public void registrarPedido(String correo, double consumo){
        Cliente cliente = buscarCliente(correo);

        if (cliente == null){
            System.out.println("El cliente no existe.");
            return;
        }

        if(consumo <= 0){
            System.out.println("El consumo tiene que ser mayor a 0.");
            return;
        }

        mapaPedidos.put(correo,consumo);
        System.out.println("Pedido registrado correctamente.");
    }

    @Override
    public void actualizarPedido(String correo, double nuevoConsumo){
        if(!mapaPedidos.containsKey(correo)){
            System.out.println("El pedido no existe.");
            return;
        }

        if(nuevoConsumo <= 0){
            System.out.println("El consumo tiene que ser mayor a 0.");
            return;
        }

        mapaPedidos.put(correo, nuevoConsumo);
        System.out.println("Pedido actualizado correctamente.");
    }

    @Override
    public void eliminarPedido(String correo){
        if(!mapaPedidos.containsKey(correo)){
            System.out.println("El pedido no existe.");
            return;
        }

        mapaPedidos.remove(correo);
        System.out.println("El pedido se ha eliminado correctamente.");
    }

    @Override
    public double promedioConsumo(){
        if(mapaPedidos.isEmpty()){
            System.out.println("No hay datos disponibles.");
            return 0;
        }

        double suma = 0;

        for(double consumo:mapaPedidos.values()){
            suma += consumo;
        }

        return suma/mapaPedidos.size();
    }

    @Override
    public String mejorCliente(){
        if(mapaPedidos.isEmpty()){
            return "No hay datos disponibles.";
        }

        String correoMejor="";
        double mayor = 0;

        for (Map.Entry<String, Double> pedido:mapaPedidos.entrySet()){
            if(pedido.getValue()>mayor){
                mayor=pedido.getValue();
                correoMejor=pedido.getKey();
            }
        }

        Cliente cliente = buscarCliente(correoMejor);

        if(cliente != null){
            return cliente.toString()+"\nConsumo: "+mayor;
        }

        return "No encontrado";
    }

    public void mostrarPedidos(){
        if(mapaPedidos.isEmpty()){
            System.out.println("No hay pedidos registrados.");
            return;
        }

        for(Map.Entry<String, Double> pedido:mapaPedidos.entrySet()){
            System.out.println("Correo: " + pedido.getKey()+ " | Consumo: " + pedido.getValue());
        }
    }
}
