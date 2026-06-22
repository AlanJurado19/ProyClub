package club;

import java.util.ArrayList;
import java.util.Scanner;
import club.Socio.Tipo;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Club club  = new Club();
        int op     = 0;

        do {
            System.out.println("\n========== CLUB SOCIAL ==========");
            System.out.println("1. Afiliar un socio");
            System.out.println("2. Registrar persona autorizada");
            System.out.println("3. Pagar una factura");
            System.out.println("4. Registrar un consumo");
            System.out.println("5. Aumentar fondos de un socio");
            System.out.println("6. Ver total de consumos de un socio");
            System.out.println("7. Verificar si un socio puede ser eliminado");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                op = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un numero valido.");
                continue;
            }

            switch (op) {

                case 1: {
                    try {
                        System.out.print("Cedula      : "); String cedula = sc.nextLine().trim();
                        System.out.print("Nombre      : "); String nombre = sc.nextLine().trim();
                        System.out.print("Tipo (VIP / REGULAR): ");
                        Tipo tipo = Tipo.valueOf(sc.nextLine().trim().toUpperCase());
                        club.afiliarSocio(cedula, nombre, tipo);
                        System.out.println("OK - Socio '" + nombre + "' afiliado exitosamente.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: Tipo invalido. Use VIP o REGULAR.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 2: {
                    try {
                        System.out.print("Cedula del socio     : "); String cedula     = sc.nextLine().trim();
                        System.out.print("Nombre del autorizado: "); String autorizado = sc.nextLine().trim();
                        club.agregarAutorizadoSocio(cedula, autorizado);
                        System.out.println("OK - Autorizado '" + autorizado + "' registrado.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 3: {
                    try {
                        System.out.print("Cedula del socio: "); String cedula = sc.nextLine().trim();
                        ArrayList<Factura> facturas = club.darFacturasSocio(cedula);
                        if (facturas.isEmpty()) {
                            System.out.println("El socio no tiene facturas pendientes.");
                        } else {
                            System.out.println("Facturas pendientes:");
                            for (int i = 0; i < facturas.size(); i++) {
                                System.out.println("  [" + i + "] " + facturas.get(i));
                            }
                            System.out.print("Indice de la factura a pagar: ");
                            int indice = Integer.parseInt(sc.nextLine().trim());
                            club.pagarFacturaSocio(cedula, indice);
                            System.out.println("OK - Factura pagada exitosamente.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Indice invalido.");
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Error: No existe una factura en ese indice.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 4: {
                    try {
                        System.out.print("Cedula del socio       : "); String cedula   = sc.nextLine().trim();
                        System.out.print("Nombre de quien consume: "); String nombre   = sc.nextLine().trim();
                        System.out.print("Concepto               : "); String concepto = sc.nextLine().trim();
                        System.out.print("Valor                  : "); double valor    = Double.parseDouble(sc.nextLine().trim());
                        club.registrarConsumo(cedula, nombre, concepto, valor);
                        System.out.println("OK - Consumo registrado por $" + valor + ".");
                    } catch (NumberFormatException e) {
                        System.out.println("Error: El valor debe ser un numero.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 5: {
                    try {
                        System.out.print("Cedula del socio: "); String cedula = sc.nextLine().trim();
                        System.out.print("Monto a agregar : "); double monto  = Double.parseDouble(sc.nextLine().trim());
                        club.aumentarFondosSocio(cedula, monto);
                        System.out.println("OK - Fondos aumentados en $" + monto + ".");
                    } catch (NumberFormatException e) {
                        System.out.println("Error: El monto debe ser un numero.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 6: {
                    try {
                        System.out.print("Cedula del socio: "); String cedula = sc.nextLine().trim();
                        double total = club.totalConsumosSocio(cedula);
                        System.out.println("Total de consumos: $" + total);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 7: {
                    try {
                        System.out.print("Cedula del socio: "); String cedula = sc.nextLine().trim();
                        boolean resultado = club.sePuedeEliminarSocio(cedula);
                        Socio s = club.buscarSocio(cedula);
                        if (resultado) {
                            System.out.println("El socio '" + s.darNombre() + "' SI puede ser eliminado.");
                        } else {
                            System.out.print("El socio '" + s.darNombre() + "' NO puede ser eliminado. Razon: ");
                            if (s.darTipo() == Socio.Tipo.VIP)           System.out.println("Es socio VIP.");
                            else if (!s.darFacturas().isEmpty())          System.out.println("Tiene facturas pendientes.");
                            else if (s.darAutorizados().size() > 1)      System.out.println("Tiene mas de un autorizado.");
                        }
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 8:
                    System.out.println("Hasta luego!");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (op != 8);

        sc.close();
    }
}