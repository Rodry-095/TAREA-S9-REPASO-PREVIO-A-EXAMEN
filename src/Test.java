import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        Cafeteria cafeteria = new Cafeteria("Smart Coffee");

        int opcion;
        do{
            System.out.println("\n=========CAFETERIA SMART COFFEE=========");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Mostrar clientes");
            System.out.println("3. Registrar pedido");
            System.out.println("4. Actualizar pedido");
            System.out.println("5. Eliminar pedido");
            System.out.println("6. Mostrar promedio de consumo");
            System.out.println("7. Mostrar mejor cliente");
            System.out.println("8. Buscar cliente por correo");
            System.out.println("9. Mostrar pedidos registrados");
            System.out.println("10. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = leer.nextInt();
            leer.nextLine();

            switch(opcion){
                case 1:

                    System.out.print("Ingrese el nombre: ");
                    String nombre = leer.nextLine();

                    System.out.print("Ingrese el correo: ");
                    String correo = leer.nextLine();

                    System.out.print("Ingrese la edad: ");
                    int edad = leer.nextInt();
                    leer.nextLine();

                    System.out.print("Ingrese el codigo del cliente: ");
                    String codigoCliente = leer.nextLine();

                    System.out.print("Ingrese la membresia (Gold/Silver/Premium): ");
                    String tipoMembresia = leer.nextLine();

                    Cliente cliente = new Cliente(nombre, correo, edad, codigoCliente, tipoMembresia);
                    cafeteria.agregarCliente(cliente);
                    break;

                case 2:
                    cafeteria.mostrarInfo();
                    break;

                case 3:
                    System.out.print("Ingrese el correo del cliente: ");
                    correo = leer.nextLine();
                    System.out.print("Ingrese el consumo: ");
                    double consumo = leer.nextDouble();
                    cafeteria.registrarPedido(correo, consumo);
                    break;

                case 4:

                    System.out.print("Ingrese el correo del cliente: ");
                    correo = leer.nextLine();
                    System.out.print("Ingrese el nuevo consumo: ");
                    double nuevoConsumo = leer.nextDouble();
                    cafeteria.actualizarPedido(correo, nuevoConsumo);
                    break;

                case 5:
                    System.out.print("Ingrese el correo del cliente: ");
                    correo = leer.nextLine();
                    cafeteria.eliminarPedido(correo);
                    break;

                case 6:
                    System.out.println("Promedio de consumo: " + cafeteria.promedioConsumo());
                    break;

                case 7:
                    System.out.println(cafeteria.mejorCliente());
                    break;

                case 8:

                    System.out.print("Ingrese el correo: ");
                    correo = leer.nextLine();
                    Cliente encontrado = cafeteria.buscarCliente(correo);
                    if(encontrado != null){
                        System.out.println(encontrado);
                    }else{
                        System.out.println("Cliente no encontrado.");
                    }
                    break;

                case 9:
                    cafeteria.mostrarPedidos();
                    break;

                case 10:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        }while(opcion != 10);
        leer.close();
    }
}