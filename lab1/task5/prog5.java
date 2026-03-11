import firpack.secc;
class firc{
  public static void main(String[] s){
    secc o = new secc();
    int i, j;
    for(i = 1; i <= 8; i++){
      for(j = i; j <= 8; j++){
        o.setn1(i);
        o.setn2(j);
        System.out.print(o.add());
        System.out.print(" ");
      }
      System.out.println();
    }
  }
}
