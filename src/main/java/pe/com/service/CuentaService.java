package pe.com.service;

import pe.com.model.Cuenta;
import pe.com.model.Movimiento;
import pe.com.model.TipoMovimiento;
import pe.com.model.Usuario;

import java.util.List;

public class CuentaService {

    private List<Movimiento>movimientos;
    private int contadorMovimiento = 1;

   // private Usuario usu;

    public CuentaService(List<Movimiento> movimientos) {
        this.movimientos = movimientos;
    }




    // ====DEPOSITO====

    public boolean depositar( Cuenta cuenta, double monto){



        if(!cuenta.isActiva()){
            return false;
        }

        if(monto <= 0){
            return false;
        }

        cuenta.setSaldo(cuenta.getSaldo() + monto);

        Movimiento mov = new Movimiento(
                contadorMovimiento++,
                TipoMovimiento.DEPOSITO,
                monto,
                cuenta,
                null
        );

        movimientos.add(mov);
        return true;

    }

    //====RETIRO====

    public boolean retirar(Cuenta cuenta, double monto){

        if(!cuenta.isActiva()){
            return false;
        }
        if (monto <= 0){
            return false;
        }

        if (cuenta.getSaldo()<monto){
            return false;
        }

        cuenta.setSaldo(cuenta.getSaldo() - monto);


        Movimiento mov = new Movimiento(
                contadorMovimiento++,
                TipoMovimiento.RETIRO,
                monto,
                cuenta,
                null
        );

        movimientos.add(mov);
        return true;


    }







}
