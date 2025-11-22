package app;

import java.util.Scanner;
import java.util.regex.Pattern;

import modulos.Cliente;
import modulos.Entrega;
import modulos.Pedido;
import modulos.Producto;

public class OxygenAppMini {

    private static final Pattern EMAIL_RE = Pattern.compile("^\\S+@\\S+\\.\\S+$");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cliente c = new Cliente();
        Producto p = new Producto();
        Pedido pedido = new Pedido();
        Entrega entrega = new Entrega();

        int opc;
        do {
            System.out.println("\n=== OXYGEN ===");
            System.out.println("1) Clientes");
            System.out.println("2) Productos");
            System.out.println("3) Pedidos");
            System.out.println("4) Entregas");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            opc = leerEntero(sc);

            try {
                switch (opc) {
                    case 1 -> menuClientes(sc, c);
                    case 2 -> menuProductos(sc, p);
                    case 3 -> menuPedidos(sc, pedido);
                    case 4 -> menuEntregas(sc, entrega);
                    case 0 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción inválida.");
                }
            } catch (Exception ex) {
                System.out.println("❌ Error: " + ex.getMessage());
            }
        } while (opc != 0);

        sc.close();
    }

    private static void menuClientes(Scanner sc, Cliente c) throws Exception {
        int opc;
        do {
            System.out.println("\n--- CLIENTES ---");
            System.out.println("1) Nuevo cliente");
            System.out.println("2) Actualizar cliente");
            System.out.println("3) Eliminar cliente");
            System.out.println("4) Buscar por RUC");
            System.out.println("5) Listar todos");
            System.out.println("0) Volver");
            System.out.print("Opción: ");
            opc = leerEntero(sc);

            switch (opc) {
                case 1 -> crearCliente(sc, c);
                case 2 -> actualizarCliente(sc, c);
                case 3 -> eliminarCliente(sc, c);
                case 4 -> buscarCliente(sc, c);
                case 5 -> c.listar();
                case 0 -> {}
                default -> System.out.println("Opción inválida.");
            }
        } while (opc != 0);
    }

    private static void crearCliente(Scanner sc, Cliente c) throws Exception {
        String ruc = prompt(sc, "RUC: ");
        String razon = prompt(sc, "Razón Social: ");
        String dir = prompt(sc, "Dirección: ");
        String tel = prompt(sc, "Teléfono: ");
        String correo = prompt(sc, "Correo: ");
        
        c.insertar(ruc, razon, dir, tel, correo);
        System.out.println("Cliente registrado con éxito.");
    }

    private static void actualizarCliente(Scanner sc, Cliente c) throws Exception {
        String ruc = prompt(sc, "RUC del cliente a actualizar: ");
        String razon = prompt(sc, "Nueva razón social: ");
        String dir = prompt(sc, "Nueva dirección: ");
        String tel = prompt(sc, "Nuevo teléfono: ");
        String correo = prompt(sc, "Nuevo correo: ");
        
        c.actualizar(ruc, razon, dir, tel, correo);
        System.out.println("Cliente actualizado con éxito.");
    }

    private static void eliminarCliente(Scanner sc, Cliente c) throws Exception {
        String ruc = prompt(sc, "RUC del cliente a eliminar: ");
        c.eliminar(ruc);
        System.out.println("Cliente eliminado con éxito.");
    }

    private static void buscarCliente(Scanner sc, Cliente c) throws Exception {
        String ruc = prompt(sc, "RUC del cliente a buscar: ");
        c.buscarPorRuc(ruc);
    }

    private static void menuProductos(Scanner sc, Producto p) throws Exception {
        int opc;
        do {
            System.out.println("\n--- PRODUCTOS ---");
            System.out.println("1) Nuevo producto");
            System.out.println("2) Actualizar producto");
            System.out.println("3) Eliminar producto");
            System.out.println("4) Buscar por código");
            System.out.println("5) Listar todos");
            System.out.println("0) Volver");
            System.out.print("Opción: ");
            opc = leerEntero(sc);

            switch (opc) {
                case 1 -> crearProducto(sc, p);
                case 2 -> actualizarProducto(sc, p);
                case 3 -> eliminarProducto(sc, p);
                case 4 -> buscarProducto(sc, p);
                case 5 -> p.listar();
                case 0 -> {}
                default -> System.out.println("Opción inválida.");
            }
        } while (opc != 0);
    }

    private static void crearProducto(Scanner sc, Producto p) throws Exception {
        String cod = prompt(sc, "Código: ");
        String unidad = prompt(sc, "Unidad: ");
        String desc = prompt(sc, "Descripción: ");
        double precio = promptPrecio(sc, "Precio unitario: ");
        
        p.insertar(cod, unidad, desc, precio);
        System.out.println("Producto registrado con éxito.");
    }

    private static void actualizarProducto(Scanner sc, Producto p) throws Exception {
        String cod = prompt(sc, "Código del producto a actualizar: ");
        String unidad = prompt(sc, "Nueva unidad: ");
        String desc = prompt(sc, "Nueva descripción: ");
        double precio = promptPrecio(sc, "Nuevo precio: ");
        
        p.actualizar(cod, unidad, desc, precio);
        System.out.println("Producto actualizado con éxito.");
    }

    private static void eliminarProducto(Scanner sc, Producto p) throws Exception {
        String cod = prompt(sc, "Código del producto a eliminar: ");
        p.eliminar(cod);
        System.out.println("Producto eliminado con éxito.");
    }

    private static void buscarProducto(Scanner sc, Producto p) throws Exception {
        String cod = prompt(sc, "Código del producto a buscar: ");
        p.buscarPorCodigo(cod);
    }

    private static void menuPedidos(Scanner sc, Pedido pedido) throws Exception {
        int opc;
        do {
            System.out.println("\n--- PEDIDOS ---");
            System.out.println("1) Nuevo pedido");
            System.out.println("2) Agregar detalle a pedido");
            System.out.println("3) Calcular total de pedido");
            System.out.println("4) Listar pedidos");
            System.out.println("0) Volver");
            System.out.print("Opción: ");
            opc = leerEntero(sc);

            switch (opc) {
                case 1 -> crearPedido(sc, pedido);
                case 2 -> agregarDetallePedido(sc, pedido);
                case 3 -> calcularTotalPedido(sc, pedido);
                case 4 -> pedido.listarPedidos();
                case 0 -> {}
                default -> System.out.println("Opción inválida.");
            }
        } while (opc != 0);
    }

    private static void crearPedido(Scanner sc, Pedido pedido) throws Exception {
        String numeroDocumento = prompt(sc, "Número de documento: ");
        String ruc = prompt(sc, "RUC del cliente: ");
        String fechaEmision = prompt(sc, "Fecha de emisión (YYYY-MM-DD): ");
        String moneda = prompt(sc, "Moneda: ");
        
        pedido.insertar(numeroDocumento, ruc, fechaEmision, moneda);
        System.out.println("Pedido registrado con éxito.");
    }

    private static void agregarDetallePedido(Scanner sc, Pedido pedido) throws Exception {
        String numeroDocumento = prompt(sc, "Número de documento de pedido: ");
        String codigoProducto = prompt(sc, "Código de producto: ");
        int cantidad = leerEntero(sc);
        
        pedido.agregarDetalle(numeroDocumento, codigoProducto, cantidad);
        System.out.println("Detalle agregado a la orden con éxito.");
    }

    private static void calcularTotalPedido(Scanner sc, Pedido pedido) throws Exception {
        String numeroDocumento = prompt(sc, "Número de documento de pedido: ");
        double total = pedido.calcularTotal(numeroDocumento);
        System.out.println("Total del pedido: " + total);
    }

    private static void menuEntregas(Scanner sc, Entrega entrega) throws Exception {
        int opc;
        do {
            System.out.println("\n--- ENTREGAS ---");
            System.out.println("1) Nueva entrega");
            System.out.println("2) Agregar detalle a entrega");
            System.out.println("3) Listar entregas");
            System.out.println("4) Buscar entrega por número");
            System.out.println("0) Volver");
            System.out.print("Opción: ");
            opc = leerEntero(sc);

            switch (opc) {
                case 1 -> crearEntrega(sc, entrega);
                case 2 -> agregarDetalleEntrega(sc, entrega);
                case 3 -> entrega.listarEntregas();
                case 4 -> buscarEntrega(sc, entrega);
                case 0 -> {}
                default -> System.out.println("Opción inválida.");
            }
        } while (opc != 0);
    }

    private static void crearEntrega(Scanner sc, Entrega entrega) throws Exception {
        String numeroEntrega = prompt(sc, "Número de entrega: ");
        String numeroDocumento = prompt(sc, "Número de documento de pedido: ");
        String fecha = prompt(sc, "Fecha de entrega (YYYY-MM-DD): ");
        String tipoPago = prompt(sc, "Tipo de pago: ");
        String nombreReceptor = prompt(sc, "Nombre del receptor: ");
        String firma = prompt(sc, "Firma del receptor (opcional): ");
        
        entrega.insertar(numeroEntrega, numeroDocumento, fecha, tipoPago, nombreReceptor, firma);
        System.out.println("Entrega registrada con éxito.");
    }

    private static void agregarDetalleEntrega(Scanner sc, Entrega entrega) throws Exception {
        String numeroEntrega = prompt(sc, "Número de entrega: ");
        String codigoProducto = prompt(sc, "Código de producto: ");
        int cantidad = leerEntero(sc);
        
        entrega.agregarDetalle(numeroEntrega, codigoProducto, cantidad);
        System.out.println("Detalle agregado a la entrega con éxito.");
    }

    private static void buscarEntrega(Scanner sc, Entrega entrega) throws Exception {
        String numeroEntrega = prompt(sc, "Número de entrega: ");
        entrega.buscarPorNumeroEntrega(numeroEntrega);
    }

    private static int leerEntero(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static String prompt(Scanner sc, String label) {
        System.out.print(label);
        return sc.nextLine().trim();
    }

    private static double promptPrecio(Scanner sc, String label) {
        while (true) {
            try {
                System.out.print(label);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠ Precio inválido. Intenta nuevamente.");
            }
        }
    }
}

