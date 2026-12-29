import java.util.Scanner;
public class B2 {
    public static void main(String[] args) {
        int p1_result=0,p2_result=0;
        PlayerX p1=new PlayerX("PLAYER 1");
        p1.set();
        PlayerX p2=new PlayerX("PLAYER 2");
        p2.set();
        do{
            p2_result=p1.reply(p2.id,p2.guess());
            p1_result=p2.reply(p1.id,p1.guess());
            if (p1_result==40 || p2_result==40) break;
            p2.filter(p2_result);
            p1.filter(p1_result);
        } while(true);
    }
}

class PlayerX{
    private static final Scanner sc=new Scanner(System.in);
    private int my_number;
    private int[] a=new int[9877]; 
    private int lastGuess;
    String id;
    public PlayerX(String st) {
        id=st;
        for(int k=0;k<a.length;k++){
            if(k<1000 || check(k)==1) a[k]=1;
        }
    }
    public int[] cut(int n) {
        int[] z=new int[4];
        z[3]=(n%10);
        z[2]=(n/10)%10;
        z[1]=(n/100)%10;
        z[0]=(n/1000)%10;
        return z;
    }

    public int check(int x) {
        return check(cut(x),cut(x));
    }

    public int check(int[] a,int[] b) {
        int repeat=0;
        for(int i=0;i<b.length;i++) 
        {
            for(int j=0;j<a.length;j++) 
            {
                if(i!=j)
                {
                    if (a[i]==b[j])
                        repeat=1;
                }
            }
        }
        return repeat;
    }
    public void set(){
        do{

            System.out.printf("\n%s setting your number: ",id);
            my_number=sc.nextInt();

        } while((my_number>9999)||(my_number<1000)||(check(my_number)==1));
        System.out.printf("%s your setting number: %d\n",id,my_number);
    }

    public static int compare(int[] a,int[] b) {
        int p=0,q=0;
        for(int i=0;i<b.length;i++) 
        {
            for(int j=0;j<a.length;j++) 
            {
                if(b[i]==a[j])
                {
                    if(i==j) p++; 
                    else     q++; 
                }
            }
        }
        return p*10+q;
    }

    public int guess() {
        lastGuess=pick(a);
        return lastGuess;
    }

    private int pick(int[] a) {
        for(int i=0;i<a.length;i++){
            if(a[i]==0) return i;
        }
        throw new IllegalStateException("No matching number");
    }

    public void filter(int pq) {
        int[] y=cut(lastGuess);
        for(int k=0;k<a.length;k++){
            if(a[k]==0 && compare(cut(k),y)!=pq)
                a[k]=1;
        }
    }

    public int reply(String id, int guess_number) {
        int pq, p,q;
        pq=compare(cut(my_number),cut(guess_number));
        p=pq/10;
        q=pq%10;
        System.out.printf("%s --> the number %d you guessed is %dA %dB\n",id,guess_number,p,q);
        return pq;
    }
}
