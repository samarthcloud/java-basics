class Demo extends Demo2{
int a;
/* public Demo(){
System.out.println("Demo class"); //cte
this(2);
System.out.println("Demo class");
}*/

 Demo(int a){
this();
public int c = 10;
a = a;
System.out.println("Demo class");
Try();
}

public static void main(String[] args){
Demo d = new Demo();
System.out.println(d.b);
}


void Try(int b){
System.out.println(b);
}

}


class Demo2{
Demo2(){
System.out.println("Demo2 class");
}
}

which access specifier we can use for constructor
local,instance variable access within parameterized constructor
* Constructor
*constructor chaining
*this super keyword
* this() super()