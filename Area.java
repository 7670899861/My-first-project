import java.io.*; 
abstract class Area
{
abstract void square(int s); 
abstract void rect(int l,int b); 
abstract void circle(int r); 
abstract void triangle(int b,int h);
}
class A extends Area
{
void square(int s)
{
System.out.println("Area of square is"+s*s);
}
void rect(int l,int b)
{
System.out.println("Area of rectangle is"+l*b);
}
void circle(int r)
{
System.out.println("Area of circle is"+(3.14*r*r));
}
void triangle(int b,int h)
{
System.out.println("Area of triangle is"+(0.5*b*h));
}
}
class AbstractDemo
{
public static void main(String args[]) throws IOException
{
A a1=new A(); 
a1.square(10); 
a1.rect(10,2);
a1.circle(3); 
a1.triangle(2,5);

}
}

