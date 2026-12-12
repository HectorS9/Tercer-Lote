class Solution191 {
    public int hammingWeight(int n) {
    
    String binario= Integer.toBinaryString(n);
    int contador =0;
    for (int i=0; i<binario.length();i++){
        if (binario.charAt(i)== '1'){
            contador ++;
        }
    }
    return contador;
    }
}