 class p{

private class mpsc{
int a=10032;
void ats(){
System.out.println("inner class mpsc chalu ahe");
System.out.println(a);
}
}
void get(){
System.out.println(s);
}
protected void main(String[]args){ //main method
mpsc obj = new mpsc();
new p().set();
new mpsc().ats();
new p().get();
}

private void set(){
System.out.println(b); 
}
float b=24.21f;
byte s= 100;


}

