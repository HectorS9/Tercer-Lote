class Solution171 {
    public int titleToNumber(String columnTitle) {
        
     int resultado = 0;

     for (int i=0;i<columnTitle.length();i++){
        char letra =columnTitle.charAt(i);
        int valor = letra -'A' + 1;
        resultado = resultado * 26 + valor;
     }   
     return resultado;
    }
}