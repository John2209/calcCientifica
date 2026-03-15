import java.util.Scanner;

public class AppCalc {
    public static void main(String[] args) {
            //Declaração das variáveis
            String operando1;
            String operador;
            String operando2;
            double result;

        if (args.length == 3) { //entrada pela linha de comando 

            operando1 = args[0];
            operador = args[1];
            operando2 = args[2];
            result = 0;

        } else {   //entrada pelo teclado 
             operando1 = Entrada.teclado("Forneca operando1: ");
             operador = Entrada.teclado("Forneca operador: ");
             operando2 = Entrada.teclado("Forneca operando2: ");
        }
        if(Utils.isNumeric(operando1) && Utils.isNumeric(operando2)){ //verifica se operando1 e operando2 são numéricos
            //conversão das variáveis
            double op1 = Double.parseDouble(operando1);
            char opr = operador.charAt(0);
            double op2 = Double.parseDouble(operando2);
            //cálculo
            Calc.calcular(op1, opr, op2);
        }
        else{
            System.out.println("Operando invalido!!");
                System.exit(0);
        }
    }
}