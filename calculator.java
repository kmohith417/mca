calculator.java:
  public class calculator{
  public int add(int a,int b) {return a+b;}
  public int subtract(int a,int b) {return a-b;}
  public int multiply(int a,int b) {return a*b;}
  public int divide(int a,int b) {if(b==0)throw mew arithmetic exception("cannot divide by zero");return a/b;}
  public static void main(string[]args){
  calculator calc=new calculator();
  system.out.println("addition:"+calc.add(10,5));
  system.out.println("subtraction:"+calc.add(10,5));
  system.out.println("multiplication:"+calc.add(10,5));
  system.out.println("division:"+calc.add(10,5));
}}



