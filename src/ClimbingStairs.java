// O climbing stairs é desafio clássico de dynamic programming.
// Nele precisamos calcular quantas maneiras diferentes temos de subir uma escada com um determinado número de degraus.
// Por exemplo, uma escada de 1 degrau temos apenas umamaneira de subir, porém uma escada de 2 degraus temos duas maneiras: subindo um degrau de cada vez ou subir os dois de uma vez.
// E esse número de formas vai aumentando de forma não linear e medida que cresce o número de degraus a serem percorridos.
// Isto posto, nosso desafio aqui é criar um algoritmo que consiga calcular o número máximo de formas que conseguimos subir cada escada, dadod seu número de degraus.
// E a maneira mais fácil que fazer isso é usando a fórmula de Fibinacci. 

public class ClimbingStairs {
  //aqui n é o tamanho da escada
  public int climbStairs(int n ){
    //só existe uma forma de subir uma escada de um degrau
    if(n == 1){
      return 1;
    }
    //o número de formas de subir até o degrau anterior ao que estamos
    int prev = 1;
    
    //o número de formas de subir até o degrau atual
    int curr = 1;

    //o número de formas para subir até o degrau que queremos é sempre a soma das formas dos dois degraus anteriores
    //o for começa em 2 pois já indicamos o resultado para escadas de um degrau anteriormente
    for(int i = 2; i <= n; i++){

      int temp = curr;
      curr = prev + curr;
      prev = temp;

    }

    //como o valor atual é sempre incrementado, ao final da execução ele guardará a resposta final
    return curr;

  }
  // Complexidade espacial do algoritmo = O(1)
  // Complexidade temporal do algoritmo = O(n)

  public static void main(String[] args) {
    ClimbingStairs cs = new ClimbingStairs();
    int n = 5;
    int ways = cs.climbStairs(n);
    System.out.println("Número de formas para subir " + n + " degraus: " + ways);
  }
}
