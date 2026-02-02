package pe.com.service;

import pe.com.model.Cuenta;
import pe.com.model.Movimiento;
import pe.com.model.TipoMovimiento;

import java.util.List;

public class TransferenciaService {

    private List<Movimiento> movimientos;
    private int contadorMovimiento = 1;

    public TransferenciaService(List<Movimiento> movimientos) {
        this.movimientos = movimientos;
    }



    public boolean transferir(Cuenta origen, Cuenta destino, double monto){

        //===== VALIDACIONES=====

    if(origen == null || destino == null){
        return false;
    }

    if(!origen.isActiva() || !destino.isActiva()){
        return false;
        }


    if(origen.getNumeroCuenta().equals(destino.getNumeroCuenta())){
        return false;
    }

    if (monto <=0){
        return false;
    }


    if(origen.getSaldo() < monto){
        return false;
    }

    // OPERACION ATÓMICA


        double saldoOrigenAnterior = origen.getSaldo();
    double saldoDestinoAnterior = destino.getSaldo();

    try{
        origen.setSaldo(origen.getSaldo() - monto);
        destino.setSaldo(destino.getSaldo() + monto);

        Movimiento mov = new Movimiento(
                contadorMovimiento++,
                TipoMovimiento.TRANSFERENCIA,
                monto,
                origen,
                destino

        );

        movimientos.add(mov);

        return true;

    }catch (Exception e){

        //rollback

        origen.setSaldo(saldoOrigenAnterior);
        destino.setSaldo(saldoDestinoAnterior);
        return false;
    }



    }




}
