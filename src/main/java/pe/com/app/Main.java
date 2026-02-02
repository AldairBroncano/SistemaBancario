package pe.com.app;

import pe.com.service.BancoService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BancoService banco = new BancoService();

        boolean salir = false;

        while (!salir){

            if(banco.getUsuarioActual()== null){

                //MENU DIN LOGIN

                System.out.println("\n===== BANCO JAVA =====");
                System.out.println("1. Iniciar sesión");
                System.out.println("2. Salir");
                System.out.print("Opción: ");

                int opcion = sc.nextInt();

                sc.nextLine();

                switch (opcion){

                    case 1:
                        System.out.println("Email: ");
                        String email = sc.nextLine();

                        System.out.println("Password");
                        String password = sc.nextLine();

                        if(banco.login(email, password)){
                            System.out.println("Login exitoso");
                        } else {
                            System.out.println("Credenciales incorrectas o usuario bloqueado" );
                        }
                        break;

                    case 2:
                        salir = true;
                        break;

                    default:
                        System.out.println("Opción inválida");


                }

            }else {

                //===MENU CON LOGIN===
                System.out.println("\n===== MENÚ PRINCIPAL =====");
                System.out.println("1. Depositar");
                System.out.println("2. Retirar");
                System.out.println("3. Transferir");
                System.out.println("4. Logout");
                System.out.print("Opción: ");

                int opcion = sc.nextInt();

                sc.nextLine();

                switch (opcion){

                    case 1:
                        System.out.println("Número de cuenta");
                        String cuentaDep = sc.nextLine();

                        System.out.println("Monto");
                        double montoDep = sc.nextDouble();

                       if(banco.depositar(cuentaDep, montoDep)){
                           System.out.println("Depósito Exitoso");
                       }else {
                           System.out.println("Error en el depósito");
                       }
                       break;

                    case 2:
                        System.out.println("Número de cuenta");
                        String cuentaRet = sc.nextLine();

                        System.out.println("Monto");
                        double montoRet = sc.nextDouble();

                        if(banco.retirar(cuentaRet, montoRet)){
                            System.out.println("Retiro exitoso");
                        }else {
                            System.out.println("Error en el retiro");
                        }
                        break;

                    case 3:
                        System.out.println("Cuenta origen: ");
                        String origen = sc.nextLine();

                        System.out.println("Cuenta destino: ");
                        String destino = sc.nextLine();

                        System.out.println("Monto: ");
                        double montoTrans = sc.nextDouble();

                        if (banco.transferir(origen,destino,montoTrans)){
                            System.out.println("Transferencia exitosa");
                        }else {
                            System.out.println("Error en la transferencia");
                        }
                        break;

                    case 4:
                        banco.logout();
                        System.out.println("Sesión cerrada");
                        break;

                    default:
                        System.out.println("Opción inválida");

                }
            }
        }

    sc.close();

        System.out.println("Sistema finalizado");











    }







}
