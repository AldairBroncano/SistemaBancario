package pe.com.model;

public class Cuenta {

    private String numeroCuenta;
    private TipoCuenta tipo;
    private double saldo;
    private boolean activa;
    private Usuario usuario;


    public Cuenta(String numeroCuenta, TipoCuenta tipo, Usuario usuario) {
        this.numeroCuenta = numeroCuenta;
        this.tipo = tipo;
        this.usuario = usuario;
        this.saldo =0.0;
        this.activa = true;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public TipoCuenta getTipo() {
        return tipo;
    }

    public void setTipo(TipoCuenta tipo) {
        this.tipo = tipo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
