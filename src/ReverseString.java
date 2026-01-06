public class ReverseString {

  public void reversestring(char[] s){
    int l = 0;
    int r = s.length-1;

    while (l <= r) {
      char temp;

      temp = s[r];
      s[r] = s[l];
      s[l] = temp;
      
      r--;
      l++;
    }
  }

  public static void main(String[] args){
    ReverseString rs = new ReverseString();
    char[] s = {'h','e','l','l','o'};
    rs.reversestring(s);

    System.out.print("Reversed string: ");
    for(char c : s){
      System.out.print(c);
    }
  }

}
