import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
market m=new market();
Scanner input=new Scanner(System.in);
int n=input.nextInt();
String[] name=new String[n];
double[] a=new double[n];
int[] b=new int[n];
System.out.println("please enter the names");
    for(int i=0;i<n;i++){
            name[i]=input.next();
        }
System.out.println("please enter the price");
  for(int i=0;i<n;i++){
      a[i]=input.nextDouble();
  }
        System.out.println("please enter the number of leftovers");
        for(int i=0;i<n;i++){
            b[i]=input.nextInt();
        }
    m.setnumber(b);
    m.setprice(a);
    double max=a[1];
    double min=a[1];
    String maxx="something";
    String minn="something";
    for(int i=0;i<n;i++){
        if(max<a[i]){
            max=a[i];
             maxx=name[i];
        }
    }
        for(int i=0;i<n;i++){
            if(min>a[i]){
                min=a[i];
                 minn=name[i];
            }
        }
        double value=0;
        for(int i=0;i<n;i++){
            double value1=a[i]*b[i];
           value=value+value1;
        }
        System.out.println("The most expensive product is "+maxx+"="+max);
        System.out.println("The cheapest product is "+minn+"="+min);
        System.out.println("The value of the leftovers is= "+value);
    }
}