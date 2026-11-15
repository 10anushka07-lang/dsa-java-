/*public class patternprint1 {
    public static void main(String[] args) {
        for(int i=1; i<=3;i++){
            for(int j=1;j<=5;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
*/
class Patternprint2 {
    public void pattern1(int n) {
for(int i=1;i<=n;i++){

    for(int j=1;j<=n;j++){
        System.out.print("*");
    }
    System.out.println();
}
    }
     public static void main(String[] args) {

        Patternprint2 obj = new Patternprint2();

        obj.pattern1(5);
    }
}
