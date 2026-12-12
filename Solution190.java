class Solution190 {
    public int reverseBits(int n) {
        
     String binario =Integer.toBinaryString(n);
     binario ="0".repeat(32-binario.length())+binario;
     String invertido = new StringBuilder(binario).reverse().toString();
     return (int) Long.parseUnsignedLong(invertido,2);   
    }
}