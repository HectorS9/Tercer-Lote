import java.util.ArrayList;
import java.util.List;

class Solution228 {
    public List<String> summaryRanges(int[] nums) {

    List <String> resultado= new ArrayList<>();
    int inicio =0;
    int i=0;

    while (i <nums.length){
        while (i+1 <nums.length && nums[i+1]==nums[i]+1){
            i++;
        }
        if (inicio==i){
            resultado.add(String.valueOf(nums[inicio]));
        }else{
            resultado.add(nums[inicio]+"->"+nums[i]);
        }
        i++;
        inicio =i;
    }    
    return resultado;
    }
}