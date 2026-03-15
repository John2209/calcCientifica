import java.lang.Math;

public class CalcCientifica{
    private double operando1;
    private double resultado;


    public CalcCientifica(double op1) {
        this.operando1 = op1;
        //this.operando2 = op2;
    }


    public void seno() {
        this.resultado = Math.sin(this.operando1);
    }


    public void fatorial() 
    {
        resultado = 1;
        for (int i = 2; i <= this.operando1; i++){
            this.resultado = i;
        } 
    }


    public void inverso() 
    {
        this.resultado = 1.0/this.operando1;
    }

    public double getResultado() {
        return this.resultado;
    }
}