
public class Calc {

    public static void calcular(double op1, char operador, double op2) {
        double resultado = 0;

        switch (operador) {
            case '+':
                resultado = op1 + op2;
                break;
            case '-':
                resultado = op1 - op2;
                break;
            case '*':
                resultado = op1 * op2;
                break;
            case '/':
                if (op2 != 0) {
                    resultado = op1 / op2;
                } else {
                    System.out.println("Erro: divisão por zero.");
                    return;
                }
                break;
            default:
                System.out.println("Operador inválido.");
                return;
        }

        System.out.println("Resultado: " + resultado);
    }
}