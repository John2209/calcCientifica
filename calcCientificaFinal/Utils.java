/**
 * Classe que contem os utilitarios.
 * 
 * @author João Batistella da Costa, Guilherme Pereira de Rivoredo, Pedro Henrique Freire Pereira, Rafael Barrros Infantini
 * @version 12/03/2026
 */

public class Utils{
    
    public static boolean validarOperador(String op){//verifica se o operador da calculadora cientifica esta correto
        
        
        if (!(op.equals("s") || op.equals("!") || op.equals("i")))
            return false;
        return true;
    }


    public static boolean validarOperando(String str){
        if (str == null || str.length() == 0) {
            return false;
        }
            
        boolean foundDecimal = false;
        for (int i = 0; i < str.length(); i++) { 
            char c = str.charAt(i);
            
            if (!Character.isDigit(c)) { //verifica se não é dígito
                if (c == '.' && !foundDecimal) { 
                    foundDecimal = true; //marca que achou o ponto
                } 
                else if (c == '-' && i == 0) { 
                    //sinal de negativo so e válido se estiver antes do numero
                    continue; 
                } 
                else {
                    //Qualquer outra coisa e invalida
                    return false;
                }
            }
        }
        
        //nao deixa que o usuario digite apenas "-", "." ou "-." sozinhos
        if (str.equals("-") || str.equals(".") || str.equals("-.")) {
            return false;
        }

        return true;
    }
}
