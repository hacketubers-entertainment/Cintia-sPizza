import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarMenu();
        print("Ingresa el nombre del cliente: ");
        String nombreCliente = sc.nextLine();

        String tipoPedido = tipoPedido();

        int cantidadPizza = cantidadPizzas();

        String pizza = elegirPizza();
        String tamaniopizza = tamanioPizza();
        String especi = especialidad();
        double precioTamanioPizza = obtenerPreciotamanio(tamaniopizza);
        double precioEsp = obtenerPrecioEspecialidad(especi);
        double subtotalPizzas = SubtotalPizzas(precioTamanioPizza, precioEsp, cantidadPizza);

        // Llamadas de las BEBIDAS
        int cantidadBebidas = cantidadBebidas();
        String sabor = saborBebida();
        String tamanio = tamanioBebida();

        String complementos = complementos();
        int[] fecha = fecha();
        String diaSemana = diaSemana();

        double precioBebida = obtenerPrecioBebida(tamanio);
        double precioComplemento = obtenerPrecioComplemento(complementos);
        double factorDescuento = calcularDescuento(diaSemana);
        double descuento = subtotalPizzas * (1 - factorDescuento);
        double subtotal = calcularSubtotal(cantidadBebidas, precioBebida, precioComplemento,
                subtotalPizzas * factorDescuento);
        double total = calcularTotal(subtotal);

        String metodoPago = elegirMetodoPago();
        double pago = realizarPago(total);

        mostrarTicket(
                nombreCliente,
                tipoPedido,
                pizza,
                cantidadPizza,
                tamaniopizza,
                especi,
                subtotal,
                precioTamanioPizza,
                precioEsp,
                sabor,
                tamanio,
                cantidadBebidas,
                complementos,
                fecha,
                diaSemana,
                precioBebida,
                precioComplemento,
                total,
                descuento,
                metodoPago,
                pago);

        sc.close();
    }

    static void mostrarMenu() {
        print("===================================================");
        print("             CINTIAS'S PIZZA              ");
        print("===================================================");
        print("Seleccione una opcion:");
        print("[D] Mostrar Descuentos y Promociones ");
        print("[CUALQUIER LETRA] Registrar Pedido");
        print("===================================================");
        mostrarPromociones();
    }

    static void mostrarPromociones(){
        print("Seleccione una opcion: ");
        String opcion = sc.nextLine();
        switch (opcion) {
            case "D":
            case "d":
                print("===================================================");
                print("                PROMOCIONES Y DESCUENTOS           ");
                print("===================================================");
                print(promocion("Lunes"));
                print(promocion("Miercoles"));
                print(promocion("Sabado"));
                print("");
                break;
            default:
                break;
        }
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

    static int cantidadPizzas() {
        int cantidad;
        boolean invalido;
        do {
            invalido = false;
            print("Cuantas pizzas quieres");
            cantidad = sc.nextInt();
            sc.nextLine();
            if (cantidad < 1) {
                print("Opcion invalida, intenta de nuevo");
                invalido = true;
            }
        } while (invalido);

        return cantidad;
    }

    static double SubtotalPizzas(double precioTamanio, double precioEsp, int cantidadpizza) {
        double precioUnaPizza = precioTamanio + precioEsp;
        return precioUnaPizza * cantidadpizza;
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

    static void mostrarSubmenuDiaSemana(){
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

    static int[] fecha(){
        int[] fecha = {0, 0, 0};
        for(int i = 0; i < 3; i++){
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

    
    static int cantidadBebidas() {
        int cantidad = 0;
        boolean invalido = false;

        do{
            print("¿Cuantas bebidas vas a querer?");
            cantidad = sc.nextInt();
            sc.nextLine();

            if (cantidad <= 0) {
                print("Seleccione una cantidad valida");
                invalido = true;    
            } else {
                invalido = false;
            }
        } while (invalido);
        return cantidad;
    }

    
    static String saborBebida() {
        do {
            print("[C]: Coca-Cola");
            print("[P]: Pepsi");
            print("[M]: Mundet");
            print("[S]: Squirt");
            print("Opcion: ");
            String saborBebida = sc.nextLine();
            switch (saborBebida.toUpperCase()) {
                case "C":
                    return saborBebida = "Coca-Cola";
                case "P":
                    return saborBebida = "Pepsi";
                case "M":
                    return saborBebida = "Mundet";
                case "S":
                    return saborBebida = "Squirt";
                default:
                    print("Seleccionaste una opcion invalida. Intentalo de nuevo: ");    
            } 
        } while (true);
    }

    
    static String tamanioBebida() {
        do {
            print("[C]: Chico ----> $16");
            print("[M]: Mediano ----> $20");
            print("[G]: Grande ----> $25");
            print("Opcion: ");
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

    static String complementos() {
        do {
            print("Selecciona algun complemento: ");
            print("[S]: Salsas ----> $20");
            print("[P]: Pan con ajo ----> $50");
            print("[F]: Papas a la francesa ----> $75");
            print("Opcion: ");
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

    // ---- FUNCIÓN ----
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

    static String elegirMetodoPago(){
        while (true) {
            print("Metodo de pago:");
            print("[E]: Efectivo");
            print("[T]: Tarjeta");
            print("Opcion: ");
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

    static double calcularDescuento(String diaSemana){
        double descuento = 1.0;
        switch (diaSemana) {
            case "Lunes":
                descuento = 0.7;
                break;
            case "Miercoles":
                descuento = 0.5;
                break;
            case "Sabado": 
                descuento = 0.7;
            case "Domingo":
                descuento = 0.9;
                break;
            default:
                break;
        }
        return descuento;
    }

    static String promocion(String dia){
        String promocion = "";
        switch (dia) {
            case "Lunes":
                promocion = "Combo Lunes: 30% de Descuento en Pizzas";
                break;
            case "Miercoles":
                promocion = "Combo Miercoles: 50% de Descuento en Pizzas";
                break;
            case "Sabado": case "Domingo":
                promocion = "Combo Sabado y Domingo: 10% de Descuento en Pizzas";
                break;
            default:
                promocion = "Sin promocion aplicada";
                break;
        }
        return promocion;
    }

    static double calcularSubtotal(double cantidadBebida, double precioBebida, double precioComplemento, double subtotalPizzas) {
        return subtotalPizzas + (cantidadBebida * precioBebida) + precioComplemento;
    }

    static double calcularTotal(double subtotal) {
        double iva = subtotal * 0.16;
        return subtotal + iva;
    }
    
    static double realizarPago(double total) {
        double pago = 0.0;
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
            print("PAGO EN EFECTIVO:                 $" + pago);
            print("CAMBIO:                           $" + calcularCambio(total, pago));
        } else {
            print("PAGO CON TARJETA:                 $" + total);
        }
    }

    static void mostrarTicket(
            String nombreCliente,
            String tipoPedido,
            String pizza,
            int cantidadpizza,
            String tamaniopizza,
            String especi,
            double subtotal,
            double precioTamanioPizza,
            double precioEsp,
            String saborBebida,
            String tamanioBebida,
            int cantidadBebida,
            String complemento,
            int[] fecha,
            String diaSemana,
            double precioBebida,
            double precioComplemento,
            double total,
            double descuento,
            String elegirMetodoPago,
            double pago) {

/*             String metodopago = "";

            if (elegirMetodoPago.equals("Efectivo")) {
            metodopago = "Pagó con: Efectivo:           $500.00 \n"
             + "Cambio:                       $296.59";
        } else {
            metodopago ="Pagó con Tarjeta:             $203.41";
        }

            String recibo = "===============\n"
                + "cinthias pizza\n"
                + "ticket de compra\n"
                + "---------------\n"
                + "cliente " + nombreCliente
                + metodopago;

            print (recibo);
            return recibo; */


        print("=========================================");
        print("             CINTHIA'S PIZZA             ");
        print("            TICKET DE COMPRA             ");
        print("=========================================");
        print("Cliente: " + nombreCliente);
        print("Tipo: " + tipoPedido);
        print("Dia: " + diaSemana + " " + promocion(diaSemana));
        print("Fecha: " + fecha[0] + "/" + fecha[1] + "/" + fecha[2]);
        print("=========================================");
        print("CANT.  DESCRIPCIÓN               PRECIO");
        print("=========================================");
        print("" + cantidadpizza + "     " + " " + pizza + " " + tamaniopizza + "       $" + (precioTamanioPizza + precioEsp) * cantidadpizza);
        print(" " + cantidadBebida + "    Refr. " + saborBebida + " " + tamanioBebida + "       $" + precioBebida * cantidadBebida);
        print(" 1     Complemento: " + complemento + " " + "   $" + precioComplemento);
        print("=========================================");
        print("SUBTOTAL:                         $" + subtotal);
        print("DESCUENTO APLICADO                -$" + descuento);
        print("IVA (16%)                          $" + (total - subtotal));
        print("");
        print("TOTAL A PAGAR:                    $" + total);
        print("");
        mostrarPago(elegirMetodoPago, pago, total);
        print("=========================================");
        print("   ¡Gracias por su compra en Cinthia's!  ");
        print("=========================================");
    }

    static void print(String texto) {
        System.out.println(texto);
    }
}

// ticket(nombreCliente, tipoPedido, diaSemana, pizza, tamaniopizza, especi,
// precioTamanioPizza, precioEsp, sabor, tamanio, complementos,
// precioBebida, precioComplemento);