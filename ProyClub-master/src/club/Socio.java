package club;

import java.util.ArrayList;

public class Socio {

    public enum Tipo { VIP, REGULAR }

    public static final double FONDOS_INICIALES_REGULARES = 50;
    public static final double FONDOS_INICIALES_VIP = 100;
    public static final double MONTO_MAXIMO_REGULARES = 1000;
    public static final double MONTO_MAXIMO_VIP = 5000;

    private String cedula;
    private String nombre;
    private double fondos;
    private Tipo tipoSubscripcion;
    private ArrayList<Factura> facturas;
    private ArrayList<String> autorizados;

    public Socio(String pCedula, String pNombre, Tipo pTipo) {
        cedula           = pCedula;
        nombre           = pNombre;
        tipoSubscripcion = pTipo;
        fondos           = (pTipo == Tipo.VIP) ? FONDOS_INICIALES_VIP : FONDOS_INICIALES_REGULARES;
        facturas         = new ArrayList<>();
        autorizados      = new ArrayList<>();
    }

    public String darNombre()              { return nombre;           }
    public String darCedula()              { return cedula;           }
    public double darFondos()              { return fondos;           }
    public Tipo darTipo()                  { return tipoSubscripcion; }
    public ArrayList<Factura> darFacturas(){ return facturas;         }
    public ArrayList<String> darAutorizados(){ return autorizados;    }

    private boolean existeAutorizado(String pNombreAutorizado) {
        for (String a : autorizados) {
            if (a.equals(pNombreAutorizado)) return true;
        }
        return false;
    }

    private boolean tieneFacturaAsociada(String pNombreAutorizado) {
        for (Factura f : facturas) {
            if (f.darNombre().equals(pNombreAutorizado)) return true;
        }
        return false;
    }

    public void aumentarFondos(double pFondos) throws Exception {
        double limite = (tipoSubscripcion == Tipo.VIP) ? MONTO_MAXIMO_VIP : MONTO_MAXIMO_REGULARES;
        String tipo   = (tipoSubscripcion == Tipo.VIP) ? "VIP" : "regular";
        if (pFondos + fondos > limite) {
            throw new Exception("Con este monto se excederian los fondos maximos de un socio "
                    + tipo + ". Maximo permitido: $" + limite);
        }
        fondos += pFondos;
    }

    public void registrarConsumo(String pNombre, String pConcepto, double pValor) throws Exception {
        if (pValor > fondos) {
            throw new Exception("Fondos insuficientes. Fondos: $" + fondos + ", Consumo: $" + pValor);
        }
        facturas.add(new Factura(pNombre, pConcepto, pValor));
    }

    public void agregarAutorizado(String pNombreAutorizado) throws Exception {
        if (pNombreAutorizado.equals(nombre)) {
            throw new Exception("No puede agregar al propio socio como autorizado.");
        }
        if (fondos == 0) {
            throw new Exception("El socio no tiene fondos para financiar un nuevo autorizado.");
        }
        if (existeAutorizado(pNombreAutorizado)) {
            throw new Exception("El autorizado '" + pNombreAutorizado + "' ya existe.");
        }
        autorizados.add(pNombreAutorizado);
    }

    public void eliminarAutorizado(String pNombreAutorizado) throws Exception {
        if (tieneFacturaAsociada(pNombreAutorizado)) {
            throw new Exception("No se puede eliminar a '" + pNombreAutorizado
                    + "' porque tiene una factura sin pagar.");
        }
        boolean encontro = false;
        for (int i = 0; i < autorizados.size() && !encontro; i++) {
            if (autorizados.get(i).equals(pNombreAutorizado)) {
                autorizados.remove(i);
                encontro = true;
            }
        }
        if (!encontro) {
            throw new Exception("No existe un autorizado con el nombre '" + pNombreAutorizado + "'.");
        }
    }

    public void pagarFactura(int pIndiceFactura) throws Exception {
        Factura factura = facturas.get(pIndiceFactura);
        if (factura.darValor() > fondos) {
            throw new Exception("Fondos insuficientes para pagar la factura. "
                    + "Fondos: $" + fondos + ", Factura: $" + factura.darValor());
        }
        fondos -= factura.darValor();
        facturas.remove(pIndiceFactura);
    }

    public String toString() {
        return cedula + " - " + nombre;
    }
}