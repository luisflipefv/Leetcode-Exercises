import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {

  public boolean isAnagram(String s, String t){
    Map<Character, Integer> count = new HashMap<>();

    for (char c : s.toCharArray()) {
      count.put(c, count.getOrDefault(c, 0) + 1);
    }

    for(char c : t.toCharArray()){
      count.put(c, count.getOrDefault(c, 0) - 1);
    }

    for (int val : count.values()){
      if (val != 0){
        return false;
      }
    }
    return true;
  }

  public static void main(String[] args){
    ValidAnagram an = new ValidAnagram();
    String s = "roma";
    String t = "amor";
    if (an.isAnagram(s, t)) {
      System.out.println("As palavras são anagramas");
    }
    else{
      System.out.println("As palavras não são anagramas");
    }
  }

}
