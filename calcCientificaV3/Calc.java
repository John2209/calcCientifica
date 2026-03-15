public class Calc {
    
    private double operando1;
    private double operando2;
    private double resultado;
    


    public Calc(double op1, double op2) {
        this.operando1 = op1;
        this.operando2 = op2;
    }


    public void somar() {
        this.resultado = this.operando1 + this.operando2;
    }


    public void subtrair() {
        this.resultado = this.operando1 - this.operando2;
    }


    public void multiplicar() {
        this.resultado = this.operando1 * this.operando2;
    }


    public void dividir() {
        if(this.operando2 != 0) {
            this.resultado = this.operando1 / this.operando2;
        } else {
            System.out.println("Nao e possivel divirir por zero!!");
            return;
        }
    }


    public double getResultado() {
        return this.resultado;
    }
    
    public static void Calcular(double op1, double op2, char operador){
        
        Calc minhaCalc = new Calc(op1, op2);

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
                if (op2 != 0) {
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
    }
}
