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

class secc{
  private int n1;
  private int n2;
  
  public secc(){
    this.n1 = 0;
    this.n2 = 0;
  }
  
  public int getn1(){
    return n1;
  }
  
  public int getn2(){
    return n2;
  }
  
  public void setn1(int num){
    this.n1 = num;
  }
  
  public void setn2(int num){
    this.n2 = num;
  }
  
  public int add(){
    return n1 * n2;
  }
}
