import java.util.Scanner;

public class B1 {
    public static void main(String[] args) {
        Player p1 = new Player("Player 1");
        p1.set();
        Player p2 = new Player("Player 2");
        p2.set();
    }
}

class Player {
    private int my_number ;
    String id;
    public Player(String st){
        id = st ;
    }
    public int[] cut(int n){
        int[] z = new int[4];
        z[3]=n%10;
        z[2]=(n/10)%10;
        z[1]=(n/100)%10;
        z[0]=(n/1000)%10;
        return z;
    }
     public static int check(int[] a,int[] b) {
        int repeat=0;
        for(int i=0;i<b.length;i++){ 
            for(int j=0;j<a.length;j++){ 
                if(i!=j){
                    if(a[i]==b[j]){
                        repeat = 1;
                    }
                }
            }
        }
        return repeat;
    }
    public void set(){
        Scanner sc = new Scanner(System.in);
        do{
            System.out.printf("\n%s Setting your number:",id);
            my_number = sc.nextInt();
        }
        while((my_number>9999)||(my_number<1000));
         System.out.printf("your setting number :%d",my_number);
    }
    
}