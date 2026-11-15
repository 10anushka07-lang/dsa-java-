class PatternTry7 {
    public void pattern1(int n) {
for(int i=1;i<=n;i++){
    for(int j=1;j<=i;j++){
       System.out.print("*");
    }
   System.out.println();
}
    }
     public static void main(String[] args) {
        PatternTry7 obj = new PatternTry7();
        obj.pattern1(4);
    }
}