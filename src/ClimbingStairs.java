public class ClimbingStairs {

  public int climbStairs(int n ){

    if(n == 1){
      return 1;
    }

    int prev = 1;
    int curr = 1;

    for(int i = 2; i <= n; i++){

      int temp = curr;
      curr = prev + curr;
      prev = temp;

    }

    return curr;

  }

  public static void main(String[] args) {
    ClimbingStairs cs = new ClimbingStairs();
    int n = 5;
    int ways = cs.climbStairs(n);
    System.out.println("Número de formas para subir " + n + " degraus: " + ways);
  }
}
