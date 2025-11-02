package vt34;

import java.util.Scanner;

public class Vt34 {

    public static void main(String[] args) {
        
        /*Un banco tiene 3 clientes que pueden hacer depositos y retiros.
        Tambien el banco requiere que al final del dia calcule la cantidad de dinero que hay depositada.*/
        //Banco
        //Persona
        
        Persona persona1 = new Persona();
        persona1.setCuenta(1);
        persona1.setNombre("Mito");
        persona1.setMonto(1000);
        
        Persona persona2 = new Persona();
        persona2.setCuenta(2);
        persona2.setNombre("Code");
        persona2.setMonto(2000);
        Persona persona3 = new Persona();
        persona3.setCuenta(3);
        persona3.setNombre("Coders");
        persona3.setMonto(3000);
        
        Scanner sc = new Scanner(System.in);
        System.out.println("--------------------------------");
        System.out.println("BIENVENIDO AL BANCO XYZ, por favor ingrese su numero de cuenta");
        int cuenta = sc.nextInt();
        String operacion = "";
        
        switch(cuenta){
            case 1:
                System.out.println("Bienvenido "+persona1.getNombre());
                System.out.println("---------------------------------");
                System.out.println("Ingrese la operacion a realizar");
                System.out.println("A-Depositar");
                System.out.println("B-Retirar");
                operacion = sc.next();
                
                switch(operacion){
                    case "A":
                        System.out.println("---------------------------------");
                        System.out.println("Ingrese el monto a depositar");
                        double montoDeposito = sc.nextDouble();
                        double montoAnteriorDeposito = persona1.getMonto();
                        persona1.setMonto(montoAnteriorDeposito + montoDeposito);
                        System.out.println("El monto final es "+persona1.getMonto());
                        break;
                    case "B":
                        System.out.println("---------------------------------");
                        System.out.println("Ingrese el monto a retirar");
                        double montoRetiro = sc.nextDouble();
                        double montoAnteriorRetiro = persona1.getMonto();
                        persona1.setMonto(montoRetiro - montoAnteriorRetiro);
                        System.out.println("El monto final es "+persona1.getMonto());
                        break;
                }
                break;
            case 2:
                System.out.println("Bienvenido "+persona2.getNombre());
                System.out.println("---------------------------------");
                System.out.println("Ingrese la operacion a realizar");
                System.out.println("A-Depositar");
                System.out.println("B-Retirar");
                operacion = sc.next();
                
                switch(operacion){
                    case "A":
                        System.out.println("---------------------------------");
                        System.out.println("Ingrese el monto a depositar");
                        double montoDeposito = sc.nextDouble();
                        double montoAnteriorDeposito = persona2.getMonto();
                        persona2.setMonto(montoAnteriorDeposito + montoDeposito);
                        System.out.println("El monto final es "+persona2.getMonto());
                        break;
                    case "B":
                        System.out.println("---------------------------------");
                        System.out.println("Ingrese el monto a retirar");
                        double montoRetiro = sc.nextDouble();
                        double montoAnteriorRetiro = persona2.getMonto();
                        persona2.setMonto(montoRetiro - montoAnteriorRetiro);
                        System.out.println("El monto final es "+persona2.getMonto());
                        break;
                }
                break;
                
            case 3:
                System.out.println("Bienvenido "+persona3.getNombre());
                System.out.println("---------------------------------");
                System.out.println("Ingrese la operacion a realizar");
                System.out.println("A-Depositar");
                System.out.println("B-Retirar");
                operacion = sc.next();
                
                switch(operacion){
                    case "A":
                        System.out.println("---------------------------------");
                        System.out.println("Ingrese el monto a depositar");
                        double montoDeposito = sc.nextDouble();
                        double montoAnteriorDeposito = persona3.getMonto();
                        persona3.setMonto(montoAnteriorDeposito + montoDeposito);
                        System.out.println("El monto final es "+persona3.getMonto());
                        break;
                    case "B":
                        System.out.println("---------------------------------");
                        System.out.println("Ingrese el monto a retirar");
                        double montoRetiro = sc.nextDouble();
                        double montoAnteriorRetiro = persona3.getMonto();
                        persona3.setMonto(montoRetiro - montoAnteriorRetiro);
                        System.out.println("El monto final es "+persona3.getMonto());
                        break;
                }
                break;
            default:
                System.out.println("Cuenta no registrada");
                System.exit(0);
        }
        
        System.out.println(persona1.getMonto()+persona2.getMonto()+persona3.getMonto());
        
        
    }
    
}
