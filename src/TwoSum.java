//O problema do Two Sum nos pede para que, dado um conjunto de números, retornemos o par (ou a posição dos pares) de números que somados resultam em um números alvo.
//Por exemplo, dado o conjunto de dados [2, 8, 7, 4, 9] quais números somados resultam em 12
//Nesse exemplo a resposta correta seria os números 8 e 4, ou 1 e 3, depende de como o algoritmo será implementado
//Para resolver esse desafio é simples, uma implementação possível é usando o HashMap para guardar a posição e o complemento de cada número

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    //para chamar o algoritmo é necessário que seja passado um array de números inteiros e um valor "alvo" para verificação
    public int[] twoSum(int[]nums, int target){
      //Iniciamos instanciando um HashMap para guardar os valores do array
      Map<Integer, Integer> check = new HashMap<>();
      //aqui o n é o tamanho do array que iremos percorrer
      int n = nums.length;

      //começamos a percorrer o array de números
      for(int i=0; i < n; i++){
      
        //guardamos em uma variável o complemento do item atual 
        int complement = target-nums[i];
      
        //então verificamos se o complemento desse número já consta no nosso HashMap
        if (check.containsKey(complement)) {
          //se já tivermos registrado o complemento do número no HashMap, então retornamos o número e seu complemento
          return new int[]{check.get(complement), i};
        }
        //caso o complemento do número atual ainda não esteja no HashMap, então apenas adicionamos o número e sua posição no array ao HashMap
        check.put(nums[i], i);
      }
      //caso não seja encontrado nenhum par correspondente ao valor alvo retornamos nulo
      return null;
    }

    public static void main(String[] args) {
      TwoSum ts = new TwoSum();
      int[] nums = {2, 7, 11, 15};
      int target = 13;
      int[] result = ts.twoSum(nums, target);
      if(result != null){
        System.out.println("Resultdo: " + result[0] + ", " + result[1]);
      } else {
        System.out.println("No two sum results");
      }
    }
}
