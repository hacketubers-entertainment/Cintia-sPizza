import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static double subtotal = 0.0;

    public static void main(String[] args) {
        mostrarMenu();
        String nombreCliente = registrarCliente();

        String tipoPedido = tipoPedido();

        int cantidadPizza = cantidadPizzas();

        String[][] pizzas = pedirPizzas(cantidadPizza);
        double subtotalPizzas = SubtotalPizzas(pizzas);

        int cantidadBebidas = cantidadBebidas();
        String[][] bebidas = pedirBebidas(cantidadBebidas);
        double subtotalBebidas = calcularSubtotalBebidas(bebidas);

        int[] fecha = fecha();
        String diaSemana = diaSemana();

        int cantidadComplementos = cantidadComplementos();
        String[][] complementos = pedirComplementos(cantidadComplementos);
        double subtotalComplementos = calcularSubtotalComplementos(complementos);

        double factorDescuento = calcularDescuento(diaSemana);
        double descuento = subtotalPizzas * (1 - factorDescuento);
        subtotal = (subtotalPizzas * factorDescuento) + subtotalBebidas + subtotalComplementos;
        double total = calcularTotal();

        String metodoPago = elegirMetodoPago();
        double pago = realizarPago(total, metodoPago);

        mostrarTicket(
                nombreCliente,
                tipoPedido,
                pizzas,
                cantidadPizza,
                cantidadBebidas,
                bebidas,
                cantidadComplementos,
                complementos,
                fecha,
                diaSemana,
                subtotalBebidas,
                total,
                descuento,
                metodoPago,
                pago);

        sc.close();
    }

    static void mostrarMenu() {
        print("===================================================");
        print("                 CINTIAS'S PIZZA              ");
        print("===================================================");
        opcionesPrincipales();
    }

    static void opcionesPrincipales() {
        print("Selecciona una opcion: ");
        print("[R] Registrar pedido");
        print("[H] Historial de pedidos");
        print("[P] Promociones y descuentos");
        String opcion = sc.nextLine();
        switch (opcion.toUpperCase()) {
            case "H":
                mostrarListaPedidos();
                break;
            case "P":
                mostrarPromociones();
                break;
            default:
                break;
        }
    }

    static void mostrarListaPedidos() {
        int i = 1;
        String archivo = "ordenes.csv";
        print("Selecciona una opcion: ");
        while (i <= calcNumLineas(archivo)) {
            String lineaActual = select(i, archivo);
            String[] partes = dividirString(lineaActual);
            try {
                print(
                        "[" + partes[0] + "]" +
                                " cliente: " + partes[1] +
                                " | fecha: " + partes[6] + " " + partes[3] + "/" + partes[4] + "/" + partes[5] +
                                " | total: " + partes[7]);
            } catch (ArrayIndexOutOfBoundsException e) {
            }
            i++;
        }
        opcionesPrincipales();
    }

    static void mostrarPromociones() {
        print("===================================================");
        print("              PROMOCIONES Y DESCUENTOS           ");
        print("===================================================");
        print(promocion("Lunes"));
        print(promocion("Miercoles"));
        print(promocion("Sabado"));
        print("===================================================");
        opcionesPrincipales();
    }

    static String registrarCliente() {
        String nombreCliente = "";
        while (nombreCliente.length() < 3) {
            print("Ingresa el nombre del cliente: ");
            nombreCliente = sc.nextLine();
        }
        return nombreCliente;
    }

    static String tipoPedido() {
        String tipoPedido = "";
        boolean invalido = false;
        do {
            print("Selecciona tu tipo de pedido: ");
            print("[L]: Para llevar ");
            print("[C]: Para comer aquí ");
            tipoPedido = sc.nextLine();
            switch (tipoPedido.toUpperCase()) {
                case "L":
                    return tipoPedido = "Para llevar";
                case "C":
                    return tipoPedido = "Para comer aqui";
                default:
                    print("Seleccione una opcion valida");
                    invalido = true;
            }
        } while (invalido);
        return "tipoPedido";
    }

    static int solicitarCantidadPizzas() {
        print("Cuantas pizzas quieres");
        int cantidad = sc.nextInt();
        sc.nextLine();
        return cantidad;
    }

    static int cantidadPizzas() {
        int cantidad = solicitarCantidadPizzas();

        while (cantidad < 1) {
            print("Error: Selecione una cantidad valida");
            cantidad = sc.nextInt();
            sc.nextLine();
        }
        return cantidad;
    }

    static double SubtotalPizzas(String[][] pizzas) {
        double total = 0.0;

        for (int i = 0; i < pizzas.length; i++) {
            total += convertirDouble(pizzas[i][3]);
        }
        return total;
    }

    static String[][] pedirPizzas(int cantidad) {
        String[][] pizzas = new String[cantidad][4];

        for (int i = 0; i < cantidad; i++) {
            print("--- Pizza " + (i + 1) + " de " + cantidad + " ---");

            pizzas[i][0] = elegirPizza();
            pizzas[i][1] = tamanioPizza();
            pizzas[i][2] = especialidad();
            double precio = obtenerPreciotamanio(pizzas[i][1]) + obtenerPrecioEspecialidad(pizzas[i][2]);
            pizzas[i][3] = String.valueOf(precio);
        }
        return pizzas;
    }

    static double calcularSubtotalPizzas(String[][] pizzas) {
        double total = 0.0;

        for (int i = 0; i < pizzas.length; i++) {
            total += convertirDouble(pizzas[i][4]);
        }
        return total;
    }

    static void mostrarDetallePizzas(String[][] pizzas) {
        for (int i = 0; i < pizzas.length; i++) {
            System.out.printf("     %-28s$%.2f%n", pizzas[i][0] + " " + pizzas[i][1], convertirDouble(pizzas[i][3]));
            print("       + " + pizzas[i][2]);
        }
    }

    static void mostrarMenuPizzas() {
        print("Elije el numero de la pizza: ");
        print("1. Pizza de queso");
        print("2. Pizza de pepperoni");
        print("3. Pizza Hawaiana");
        print("4. Pizza Mexicana");
    }

    static String obtenerNombrePizza(int opcion) {
        switch (opcion) {
            case 1:
                return "Pizza de queso";
            case 2:
                return "Pizza de pepperoni";
            case 3:
                return "Pizza Hawaiana";
            case 4:
                return "Pizza Mexicana";
            default:
                return "";
        }
    }

    static String elegirPizza() {
        while (true) {
            mostrarMenuPizzas();
            int opcion = sc.nextInt();
            sc.nextLine();
            String nombrePizza = obtenerNombrePizza(opcion);
            if (nombrePizza.equals("") == false) {
                return nombrePizza;
            }
            print("Opcion invalida, intenta de nuevo");
        }
    }

    static void mostrarMenuTamanios() {
        print("Que medida de pizza, selecciona el numero");
        print("1. Familiar ($300)");
        print("2. Grande ($250)");
        print("3. Mediano ($200)");
        print("4. Chico ($150)");
    }

    static String obtenerNombreTamanio(int opcion) {
        switch (opcion) {
            case 1:
                return "familiar";
            case 2:
                return "grande";
            case 3:
                return "mediano";
            case 4:
                return "chico";
            default:
                return "";
        }
    }

    static String tamanioPizza() {
        while (true) {
            mostrarMenuTamanios();
            int opcion = sc.nextInt();
            sc.nextLine();
            String tamaniopizza = obtenerNombreTamanio(opcion);
            if (tamaniopizza.equals("") == false) {
                return tamaniopizza;
            }
            print("Opcion invalida, intenta de nuevo");
        }
    }

    static double obtenerPreciotamanio(String tamaniopizza) {
        switch (tamaniopizza) {
            case "familiar":
                return 300.0;
            case "grande":
                return 250.0;
            case "mediano":
                return 200.0;
            case "chico":
                return 150.0;
            default:
                return 0.0;
        }
    }

    static void mostrarMenuEspecialidades() {
        print("Selecciona la especialidad: ");
        print("1. Orilla rellena de queso ($30)");
        print("2. Extra queso ($25)");
        print("3. Sin especialidad ($0)");
    }

    static String obtenerNombreEspecialidad(int opcion) {
        switch (opcion) {
            case 1:
                return "Orilla rellena de queso";
            case 2:
                return "Extra queso";
            case 3:
                return "Sin especialidad";
            default:
                return "";
        }
    }

    static String especialidad() {
        while (true) {
            mostrarMenuEspecialidades();
            int opcion = sc.nextInt();
            sc.nextLine();
            String esp = obtenerNombreEspecialidad(opcion);
            if (esp.equals("") == false) {
                return esp;
            }
            print("Opcion invalida, intenta de nuevo");
        }
    }

    static double obtenerPrecioEspecialidad(String esp) {
        switch (esp) {
            case "Orilla rellena de queso":
                return 30.0;
            case "Extra queso":
                return 25.0;
            default:
                return 0.0;
        }
    }

    

    static void mostrarSubmenuDiaSemana() {
        print("Dia de la semana: ");
        print("[1]: Lunes");
        print("[2]: Martes");
        print("[3]: Miercoles");
        print("[4]: Jueves");
        print("[5]: Viernes");
        print("[6]: Sabado");
        print("[7]: Domingo");
        print("Ingrese el dia de la semana de 1-7");
    }

    static int[] fecha() {
        int[] fecha = { 0, 0, 0 };
        for (int i = 0; i < 3; i++) {
            switch (i) {
                case 0:
                    print("Escribe el numero de dia DD/: ");
                    fecha[i] = sc.nextInt();
                    break;
                case 1:
                    print("Escribe el numero de mes " + fecha[0] + "/MM/: ");
                    fecha[i] = sc.nextInt();
                    break;
                case 2:
                    print("Escribe el año " + fecha[0] + "/" + fecha[1] + "/AAAA: ");
                    fecha[i] = sc.nextInt();
                    break;
                default:
                    break;
            }
        }
        return fecha;
    }

    static String diaSemana() {
        String diaSemana = "";
        int opcion;
        boolean invalido = true;
        do {
            mostrarSubmenuDiaSemana();
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    return diaSemana = "Lunes";
                case 2:
                    return diaSemana = "Martes";
                case 3:
                    return diaSemana = "Miercoles";
                case 4:
                    return diaSemana = "Jueves";
                case 5:
                    return diaSemana = "Viernes";
                case 6:
                    return diaSemana = "Sabado";
                case 7:
                    return diaSemana = "Domingo";
                default:
                    print("Dia invalido. Ingrese nuevamente");
                    break;
            }
        } while (invalido);
        return diaSemana;
    }

    // =====================================================
    // ============== BEBIDAS ==============================

    static String[][] pedirBebidas(int cantidad) {
        String[][] bebidas = new String[cantidad][3];

        for (int i = 0; i < cantidad; i++) {
            print("--- Bebida " + (i + 1) + " de " + cantidad + " ---");

            bebidas[i][0] = saborBebida();
            bebidas[i][1] = tamanioBebida();
            bebidas[i][2] = String.valueOf(obtenerPrecioBebida(bebidas[i][1]));
        }
        return bebidas;
    }

    static void mostrarDetalleBebidas(String[][] bebidas) {

        for (int i = 0; i < bebidas.length; i++) {
            System.out.print("          ");
            String descripcion = "";

            for (int j = 0; j < bebidas[i].length; j++) {
                if (j == 2) {
                    System.out.printf("%-24s$%.2f%n", descripcion, convertirDouble(bebidas[i][j]));
                } else {
                    descripcion += bebidas[i][j] + "  ";
                }
            }
        }
    }

    static double calcularSubtotalBebidas(String[][] bebidas) {
        double total = 0.0;

        for (int i = 0; i < bebidas.length; i++) {
            total += convertirDouble(bebidas[i][2]);
        }
        return total;
    }

    // ============== FUNCIÓN DIVIDIDA ==============

    // SOLICITA y CAPTURA la cantidad
    static int solicitarCantidadBebidas() {
        print("¿Cuantas BEBIDAS va a querer?");
        int cantidad = sc.nextInt();
        sc.nextLine();
        return cantidad;
    }

    // WHILE
    static int cantidadBebidas() {
        int cantidad = solicitarCantidadBebidas();

        while (cantidad < 0) {
            System.out.println("Error: Selecione una cantidad valida");
            cantidad = sc.nextInt();
            sc.nextLine();
        }
        return cantidad;
    }

    static void mostrarMenuBebida() {
        print("Selecciona el sabor de su bebida: ");
        print("[C]: Coca-Cola");
        print("[P]: Pepsi");
        print("[M]: Mundet");
        print("[S]: Squirt");
        print("Opcion: ");
    }

    // SWITCH
    static String obtenerSaborBebida(String opcion) {
        switch (opcion.toUpperCase()) {
            case "C":
                return "Coca-Cola";
            case "P":
                return "Pepsi";
            case "M":
                return "Mundet";
            case "S":
                return "Squirt";
            default:
                return null;
        }
    }

    // WHILE
    static String saborBebida() {
        while (true) {
            mostrarMenuBebida();

            String opcion = sc.nextLine();
            String sabor = obtenerSaborBebida(opcion);

            if (sabor != null) {
                return sabor;
            }
        }
    }

    static void mostrarMenuBebidas() {
        print("Selecciona el tamaño de su bebida: ");
        print("[C]: Chico ----> $16");
        print("[M]: Mediano ----> $20");
        print("[G]: Grande ----> $25");
        print("Opcion: ");
    }

    // SWITCH
    static String tamanioBebida() {
        do {
            mostrarMenuBebidas();
            String tamanioBebida = sc.nextLine();
            switch (tamanioBebida.toUpperCase()) {
                case "C":
                    return "Chico";
                case "M":
                    return "Mediano";
                case "G":
                    return "Grande";
                default:
                    print("Seleccionaste una opcion invalida. Intentalo de nuevo: ");
            }
        } while (true);
    }

    static double obtenerPrecioBebida(String tamanio) {
        switch (tamanio) {
            case "Chico":
                return 16.0;
            case "Mediano":
                return 20.0;
            case "Grande":
                return 25.0;
            default:
                return 0.0;
        }
    }

    // =====================================================
    // ============== FIN BEBIDAS =========================

    // =====================================================
    // ============== COMPLEMENTOS =========================

    // SOLICITA y CAPTURA el complemento
    static void mostrarSubMenuComplemento() {
        print("Selecciona algun complemento: ");
        print("[S]: Salsas ----> $20");
        print("[P]: Pan con ajo ----> $50");
        print("[F]: Papas a la francesa ----> $75");
        print("Opcion: ");
    }

    // SWITCH
    static String obtenerComplemento() {
        do {
            mostrarSubMenuComplemento();
            String elegirComplemento = sc.nextLine();
            switch (elegirComplemento.toUpperCase()) {
                case "S":
                    return "Salsas";
                case "P":
                    return "Pan con ajo";
                case "F":
                    return "Papas a la francesa";
                default:
                    print("Seleccionaste una opcion invalida. Intentalo de nuevo: ");
            }
        } while (true);
    }

    static double obtenerPrecioComplemento(String complemento) {
        switch (complemento) {
            case "Salsas":
                return 20.0;
            case "Pan con ajo":
                return 50.0;
            case "Papas a la francesa":
                return 75.0;
            default:
                return 0.0;
        }
    }

    static int solicitarCantidadComplementos() {
        print("¿Cuantos COMPLEMENTOS va a querer?");
        int cantidad = sc.nextInt();
        sc.nextLine();
        return cantidad;
    }

    static String[][] pedirComplementos(int cantidad) {
        String[][] complemento = new String[cantidad][2];

        for (int i = 0; i < cantidad; i++) {
            print("--- Complemento " + (i + 1) + " de " + cantidad + " ---");

            complemento[i][0] = obtenerComplemento();
            complemento[i][1] = String.valueOf(obtenerPrecioComplemento(complemento[i][0]));
        }

        return complemento;
    }

    static int cantidadComplementos() {
        int cantidad = solicitarCantidadComplementos();

        while (cantidad < 0) {
            System.out.println("Error: Selecione una cantidad valida");
            cantidad = sc.nextInt();
            sc.nextLine();
        }
        return cantidad;
    }

    static double calcularSubtotalComplementos(String[][] complementos) {
        double total = 0.0;

        for (int i = 0; i < complementos.length; i++) {
            total += convertirDouble(complementos[i][1]);
        }
        return total;
    }

    static void mostrarDetalleComplementos(String[][] complementos) {

        for (int i = 0; i < complementos.length; i++) {
            System.out.print("          ");

            for (int j = 0; j < complementos[i].length; j++) {
                if (j == 1) {
                    System.out.printf("$%.2f%n", convertirDouble(complementos[i][j]));
                } else {
                    System.out.printf("%-24s", complementos[i][j]);
                }
            }
        }
    }

    static void mostrarComplementos(int cantidad, String[][] complementos) {
        if (cantidad > 0) {
            print("" + cantidad + "    " + "  Complemento(s)");
            mostrarDetalleComplementos(complementos);
        }
    }

    static String elegirMetodoPago() {
        while (true) {
            mostrarMetodoPago();
            String metodoDePago = sc.nextLine();

            switch (metodoDePago.toUpperCase()) {
                case "E":
                    return "Efectivo";
                case "T":
                    return "Tarjeta";
                default:
                    print("Seleccionaste un metodo de pago invalido. Intentalo de nuevo ");
            }
        }
    }

    static void mostrarMetodoPago() {
        print("Metodo de pago:");
        print("[E]: Efectivo");
        print("[T]: Tarjeta");
        print("Opcion: ");
    }

    static double calcularDescuento(String diaSemana) {
        double descuento = 1.0;
        switch (diaSemana) {
            case "Lunes":
                descuento = 0.7;
                break;
            case "Miercoles":
                descuento = 0.5;
                break;
            case "Sabado":
            case "Domingo":
                descuento = 0.9;
                break;
            default:
                break;
        }
        return descuento;
    }

    static String promocion(String dia) {
        String promocion = "";
        switch (dia) {
            case "Lunes":
                promocion = "Combo Lunes: 30% de Descuento en Pizzas";
                break;
            case "Miercoles":
                promocion = "Combo Miercoles: 50% de Descuento en Pizzas";
                break;
            case "Sabado":
            case "Domingo":
                promocion = "Combo Sabado y Domingo: 10% de Descuento en Pizzas";
                break;
            default:
                promocion = "Sin promocion aplicada";
                break;
        }
        return promocion;
    }

    static double calcularTotal() {
        double iva = subtotal * 0.16;
        return subtotal + iva;
    }

    static double realizarPago(double total, String metodoPago) {
        double pago = 0.0;
        if (metodoPago.equals("Tarjeta"))
            return pago;

        do {
            print("El cliente paga con: ");
            pago = sc.nextDouble();
            if (pago < total) {
                print("El pago no es suficiente!");
            }
        } while (pago < total);

        return pago;
    }

    static double calcularCambio(double total, double pago) {
        return pago - total;
    }

    static void mostrarPago(String metodoDePago, double pago, double total) {
        if (metodoDePago.equals("Efectivo")) {
            System.out.printf("PAGO EN EFECTIVO:                 $%.2f%n", pago);
            System.out.printf("CAMBIO:                           $%.2f%n", calcularCambio(total, pago));
        } else {
            System.out.printf("PAGO CON TARJETA:                 $%.2f%n", total);
        }
    }

    static void mostrarTicket(
            String nombreCliente,
            String tipoPedido,
            String[][] pizzas,
            int cantidadPizzas,
            int cantidadBebida,
            String[][] bebidas,
            int cantidadComplementos,
            String[][] complemento,
            int[] fecha,
            String diaSemana,
            double subtotalBebidas,
            double total,
            double descuento,
            String elegirMetodoPago,
            double pago) {       
        print("=========================================");
        print("             CINTHIA'S PIZZA             ");
        print("            TICKET DE COMPRA             ");
        print("=========================================");
        print("Cliente: " + nombreCliente);
        print("Tipo: " + tipoPedido);
        print("Dia: " + diaSemana + " || " + promocion(diaSemana));
        print("Fecha: " + fecha[0] + "/" + fecha[1] + "/" + fecha[2]);
        print("=========================================");
        print("CANT.  DESCRIPCIÓN               PRECIO");
        print("=========================================");
        print("" + cantidadPizzas + "    " + "  pizza(s)");
        mostrarDetallePizzas(pizzas);
        print("" + cantidadBebida + "    " + "  Refresco(s)");
        mostrarDetalleBebidas(bebidas);
        mostrarComplementos(cantidadComplementos, complemento);
        print("=========================================");
        System.out.printf("SUBTOTAL:                         $%.2f%n", subtotal);
        System.out.printf("DESCUENTO APLICADO               -$%.2f%n", descuento);
        System.out.printf("IVA (16%%)                         $%.2f%n", total - subtotal);
        print("");
        System.out.printf("TOTAL A PAGAR:                    $%.2f%n", total);
        print("");
        mostrarPago(elegirMetodoPago, pago, total);
        print("=========================================");
        print("   ¡Gracias por su compra en Cinthia's!  ");
        print("=========================================");
        guardarOrden(
                nombreCliente,
                tipoPedido,
                fecha,
                diaSemana,
                total,  
                descuento,
                elegirMetodoPago,
                pago,
                bebidas,
                complemento,
                pizzas
            );


    }

    //Guardar Ordenes---------------------------------------------------------------

    static void guardarOrden(
            String nombreCliente,
            String tipoPedido,
            int[] fecha,
            String diaSemana,
            double total,
            double descuento,
            String metodoPago,
            double pago,
            String[][] bebidas,
            String[][] complementos,
            String[][] pizzas
        ) {
        String[] datos = {
                nombreCliente,
                tipoPedido,
                Integer.toString(fecha[0]),
                Integer.toString(fecha[1]),
                Integer.toString(fecha[2]),
                diaSemana, Double.toString(total),
                Double.toString(descuento),
                metodoPago,
                Double.toString(pago)
        };
        int idRegistro = crearLinea(datos, "ordenes.csv");
        guardarPizzas(pizzas, idRegistro);
        guardarBebidas(bebidas, idRegistro);
        guardarComplementos(complementos, idRegistro);
    }

    static void guardarBebidas(String[][] bebidas, int idRegistro) {
        for (int i = 0; i < bebidas.length; i++) {
            String[] datos = {
            bebidas[i][0],
            bebidas[i][1],
            bebidas[i][2],
            String.valueOf(idRegistro)
            };
        crearLinea(datos, "bebidas.csv");
        }   
    }

    static void guardarComplementos(String[][] complementos, int idRegistro) {
        for (int i = 0; i < complementos.length; i++) {
            String[] datos = {
                complementos[i][0],
                complementos[i][1],
                String.valueOf(idRegistro)
            };
        crearLinea(datos, "complementos.csv");    
        }  
    }
    

    static void guardarPizzas(String[][] pizzas, int idRegistro) {
         
        for (int i = 0; i < pizzas.length; i++) {
            String[] datos = {
                pizzas[i][0],
                pizzas[i][1],
                pizzas[i][2],
                pizzas[i][3],
                String.valueOf(idRegistro)
            };
        crearLinea(datos, "pizzas.csv"); 
        }
    }
    
    static void print(String texto) {
        System.out.println(texto);
    }

    static double convertirDouble(String string) {
        return Double.parseDouble(string);
    }

    static int crearLinea(String[] datos, String archivo) {
        int id = 0;
        try (PrintWriter pw = new PrintWriter(new FileWriter(archivo, true))) {
            int ultimaLinea = calcNumLineas(archivo);
            id = ultimaLinea;
            do {
                id++;
            } while (id == buscarID(id, archivo));
            String linea = id + ",";
            for (int i = 0; i < datos.length; i++) {
                linea = linea + datos[i].concat(",");
            }
            pw.println(linea);
        } catch (IOException e) {
            print("No se pudo crear el archivo: " + e.getMessage());
        }
        return id;
    }

    static String select(int buscar, String archivo) {
        String linea = "";
        int indice = 0;
        int id = 0;
        do {
            linea = leerLinea(indice++, archivo);
            try {
                String[] partes = dividirString(linea);
                id = Integer.parseInt(partes[0]);
            } catch (NumberFormatException e) {
                linea = "";
            } catch (IllegalArgumentException e) {
                linea = "";
            }
            if (indice < 0 || indice > calcNumLineas(archivo)) {
                break;
            }
        } while (id != buscar);
        return linea;
    }

    static String[] dividirString(String string) {
        String[] partes = null;
        try {
            partes = string.split(",");
        } catch (NullPointerException e) {
            throw new IllegalArgumentException("No se encontraron datos");
        }
        return partes;
    }

    static int buscarID(int buscar, String archivo) {
        BufferedReader br = null;
        String lineaActual = "";
        int id = -1;
        try {
            br = new BufferedReader(new FileReader(archivo));
            while ((lineaActual = br.readLine()) != null) {
                String[] partes = dividirString(lineaActual);
                try {
                    int idActual = Integer.parseInt(partes[0]);
                    if (idActual == buscar) {
                        id = idActual;
                        break;
                    }
                } catch (NumberFormatException e) {
                    print("Error al dormatear id");
                }
            }
        } catch (IOException e) {
            print("Error al leer la linea: " + e.getMessage());
        } finally {
            cerrar(br);
        }
        return id;
    }

    static String leerLinea(int linea, String archivo) {
        BufferedReader br = null;
        int contador = 0;
        String lineaActual = "";
        try {
            br = new BufferedReader(new FileReader(archivo));
            while ((lineaActual = br.readLine()) != null) {
                contador++;
                if (contador == linea)
                    break;
            }
        } catch (IOException e) {
            print("Error al leer la linea: " + e.getMessage());
            print(Integer.toString(contador));
        } finally {
            cerrar(br);
        }
        lineaActual = (lineaActual == null) ? "" : lineaActual;
        return lineaActual;
    }

    static int calcNumLineas(String archivo) {
        int contador = 1;
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(archivo));
            while (br.readLine() != null) {
                contador++;
            }
        } catch (IOException e) {
            print("Error al calcular numero de lineas: " + e.getMessage());
            print(Integer.toString(contador));
        } finally {
            cerrar(br);
        }
        return contador;
    }

    static void cerrar(BufferedReader br) {
        try {
            if (br != null) {
                br.close();
            }
        } catch (IOException e) {
            print("No se pudo cerrar el archivo");
        }
    }
}