public class Utils{
    
    public static boolean isNumeric(String str) {

        if (str == null || str.length() == 0) {
            return false;
        }
        
        boolean foundDecimal = false;
        
        for (char c : str.toCharArray()) { // percorre a string
            if (!Character.isDigit(c)) { // verifica se e digito
                if (c == '.' && !foundDecimal) { // verifica se existe um unico ponto
                    foundDecimal = true;
                } else {
                    return false;
                }
            }
        }            
        return true;
    }
    

    public static boolean validarOperador(String op){
        
        if (!(op.equals("+") || op.equals("-") || op.equals("x") || op.equals("/"))) 
            return false;
        return true;
    }


    public static boolean validarOperando(String str){
        if (str == null || str.length() == 0) {
            return false;
        }
            
        boolean foundDecimal = false;
        for (char c : str.toCharArray()) { // percorre a string
            if (!Character.isDigit(c)) { // verifica se eh digito
                if (c == '.' && !foundDecimal) { // verifica se existe um unico ponto
                    foundDecimal = true;
                } else {
                    return false;
                }
            }
        }            
        return true;
    }
}
