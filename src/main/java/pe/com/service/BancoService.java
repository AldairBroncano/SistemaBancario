package pe.com.service;

import pe.com.model.Cuenta;
import pe.com.model.Movimiento;
import pe.com.model.TipoCuenta;
import pe.com.model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class BancoService {

    private List<Usuario> usuarios;
    private List<Cuenta> cuentas;
    private List<Movimiento> movimientos;

    private Usuario usuarioActual;
    private Cuenta cuentaActual;

    private AuthService authService;
    private CuentaService cuentaService;
    private TransferenciaService transferenciaService;


    public BancoService() {
        this.usuarios = new ArrayList<>();
        this.cuentas = new ArrayList<>();
        this.movimientos = new ArrayList<>();

        this.authService = new AuthService(usuarios);
        this.cuentaService = new CuentaService(movimientos);
        this.transferenciaService = new TransferenciaService(movimientos);

        cargarDatosIniciales();
    }

    // === LOGIN ===
    public boolean login(String email, String password){
        Usuario u = authService.login(email, password);
        if(u != null){
            this.usuarioActual = u;
            return true;
        }
        return false;


    }

    public void logout(){
        this.usuarioActual = null;
    }

    public Usuario getUsuarioActual(){
        return usuarioActual;
    }

    public boolean cuentaIsUsuario(Cuenta cuenta, Usuario usuario){
        if(cuenta == null || usuario == null){
            return false;
        }

        return cuenta.getUsuario().getId() == usuario.getId();

    }


    //=== OPERACIONES CUENTA =====
    public boolean depositar(String numeroCuenta, double monto){


            Cuenta cuenta = buscarCuenta(numeroCuenta);
            if (!cuentaIsUsuario(cuenta, usuarioActual)) {

            return false;

             }
        return cuentaService.depositar(cuenta, monto);

    }

    public boolean retirar(String numeroCuenta, double monto){
        Cuenta cuenta = buscarCuenta(numeroCuenta);

        if(!cuentaIsUsuario(cuenta, usuarioActual)){
            return false;
        }

        return cuentaService.retirar(cuenta, monto);
    }

    public boolean transferir(String origen, String destino, double monto ){
        Cuenta cOrigen = buscarCuenta(origen);

        if(!cuentaIsUsuario(cOrigen, usuarioActual)){
            return false;
        }
        Cuenta cDestino = buscarCuenta(destino);
        return transferenciaService.transferir(cOrigen, cDestino,monto);
    }


    // === BÚSQUEDA===

    private Cuenta buscarCuenta(String numero){
        for (Cuenta c: cuentas){
            if(c.getNumeroCuenta().equals(numero)){
                return c;
            }
        }
        return null;

    }







    private void cargarDatosIniciales(){

        Usuario u1 = new Usuario(1, "Aldair", "12345678", "aldair@gmail.com", "1234");
        Usuario u2 = new Usuario(2, "Adriana", "12365424", "adriana@gmail.com", "abcd");

   usuarios.add(u1);
   usuarios.add(u2);

   cuentas.add(new Cuenta("001", TipoCuenta.AHORROS, u1));
 //  cuentas.add(new Cuenta("003", TipoCuenta.AHORROS, u1));
 //  cuentas.add(new Cuenta("004", TipoCuenta.CORRIENTE, u1));

   cuentas.add(new Cuenta("002", TipoCuenta.AHORROS, u2));




    }


}
