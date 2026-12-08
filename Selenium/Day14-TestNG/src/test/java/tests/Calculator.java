package tests;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Calculator {
    @Test
    @Parameters({"a","b"})
    public void multiplication(int a,int b)
    {

        System.out.println("Multiplication : " +  a*b);
    }
    @Test
    @Parameters({"a","b"})
    public void addition(int a,int b){
        System.out.println("Addition : " + (a+b));
    }
    @Test
    @Parameters({"a","b"})
    public void division(int a,int b)
    {
        if(b!=0){
            System.out.println("Division : "+ a/b);
        }else{
            System.out.println("Invalid input");
        }
    }
}
