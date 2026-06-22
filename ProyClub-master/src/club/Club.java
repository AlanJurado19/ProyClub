package club;

import java.util.ArrayList;
import club.Socio.Tipo;

public class Club {

    public static final int MAXIMO_VIP = 3;

    private ArrayList<Socio> socios;

    public Club() {
        socios = new ArrayList<>();
    }

    public ArrayList<Socio> darSocios() { return socios; }

    public Socio buscarSocio(String pCedulaSocio) {
        for (Socio s : socios) {
            if (s.darCedula().equals(pCedulaSocio)) return s;
        }
        return null;
    }

    public int contarSociosVIP() {
        int conteo = 0;
        for (Socio s : socios) {
            if (s.darTipo() == Tipo.VIP) conteo++;
        }
        return conteo;
    }

    public ArrayList<String> darAutorizadosSocio(String pCedulaSocio) throws Exception {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new Exception("No existe un socio con la cedula: " + pCedulaSocio);
        ArrayList<String> autorizados = new ArrayList<>();
        autorizados.add(s.darNombre());
        autorizados.addAll(s.darAutorizados());
        return autorizados;
    }

    public ArrayList<Factura> darFacturasSocio(String pCedulaSocio) throws Exception {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new Exception("No existe un socio con la cedula: " + pCedulaSocio);
        return s.darFacturas();
    }

    public void afiliarSocio(String pCedula, String pNombre, Tipo pTipo) throws Exception {
        if (pTipo == Tipo.VIP && contarSociosVIP() == MAXIMO_VIP) {
            throw new Exception("El club no acepta mas socios VIP. Limite: " + MAXIMO_VIP);
        }
        if (buscarSocio(pCedula) != null) {
            throw new Exception("Ya existe un socio con la cedula: " + pCedula);
        }
        socios.add(new Socio(pCedula, pNombre, pTipo));
    }

    public void agregarAutorizadoSocio(String pCedulaSocio, String pNombreAutorizado) throws Exception {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new Exception("No existe un socio con la cedula: " + pCedulaSocio);
        s.agregarAutorizado(pNombreAutorizado);
    }

    public void eliminarAutorizadoSocio(String pCedulaSocio, String pNombreAutorizado) throws Exception {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new Exception("No existe un socio con la cedula: " + pCedulaSocio);
        s.eliminarAutorizado(pNombreAutorizado);
    }

    public void registrarConsumo(String pCedulaSocio, String pNombreCliente,
                                 String pConcepto, double pValor) throws Exception {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new Exception("No existe un socio con la cedula: " + pCedulaSocio);
        s.registrarConsumo(pNombreCliente, pConcepto, pValor);
    }

    public void pagarFacturaSocio(String pCedulaSocio, int pFacturaIndice) throws Exception {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new Exception("No existe un socio con la cedula: " + pCedulaSocio);
        s.pagarFactura(pFacturaIndice);
    }

    public void aumentarFondosSocio(String pCedulaSocio, double pValor) throws Exception {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) throw new Exception("No existe un socio con la cedula: " + pCedulaSocio);
        s.aumentarFondos(pValor);
    }

    // ── Metodos nuevos del taller ──────────────────────────────────

    public double totalConsumosSocio(String pCedula) throws Exception {
        Socio s = buscarSocio(pCedula);
        if (s == null) {
            throw new Exception("No existe un socio con la cedula: " + pCedula);
        }
        double total = 0;
        for (Factura f : s.darFacturas()) {
            total += f.darValor();
        }
        return total;
    }

    public boolean sePuedeEliminarSocio(String pCedula) throws Exception {
        Socio s = buscarSocio(pCedula);
        if (s == null) {
            throw new Exception("No existe un socio con la cedula: " + pCedula);
        }
        if (s.darTipo() == Tipo.VIP)        return false;
        if (!s.darFacturas().isEmpty())      return false;
        if (s.darAutorizados().size() > 1)  return false;
        return true;
    }
}