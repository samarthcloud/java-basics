public class A{
int a = 3000;

public static void main (String []args){
int b = 200;
A a=new A();
a.get(10);

}

public void get(int a){
this.a=a;
a=1000;
System.out.println(a);
}
}

