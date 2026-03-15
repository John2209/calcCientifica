public class AppCalc {
    public static void main(String[] args) {

        //Declaração das variáveis
        double operando1;
        char operador;
        double operando2;


        if (args.length == 3) { // entrada pela linha de comando
            
            operando1 = Double.parseDouble(args[0]);
            operador = args[1].charAt(0);
            operando2 = Double.parseDouble(args[2]);

        } else {   // entrada pelo teclado

            operando1 = Double.parseDouble(Entrada.teclado("Digite o operando1: "));
            String aux = Entrada.teclado("Digite o operador: "); operador = aux.charAt(0);
            operando2 = Double.parseDouble(Entrada.teclado("Digite o operando2: "));
                        
        }


        Calc minhaCalc = new Calc(operando1, operando2);


        switch (operador) {
            case '+':
                minhaCalc.somar();
                break;
            case '-':
                minhaCalc.subtrair();
                break;
            case 'x':
                minhaCalc.multiplicar();
                break;
            case '/':
                if (operando2 != 0) {
                    minhaCalc.dividir();
                } else {
                    System.out.println("Divisão por zero");
                    return;
                }
                break;
            default:
                System.out.println("Operador invalido");
                return;
        }

        System.out.println("Resultado: " + minhaCalc.getResultado());
    }
}


