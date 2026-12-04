package tests;

import org.testng.annotations.Test;

public class Calculator {
    int a = 20;
    int b = 20;
    @Test
    public void multiplication()
    {
        System.out.println("Multiplication : " +  a*b);
    }
    @Test
    public void addition(){
        System.out.println("Addition : " + (a+b));
    }
    @Test
    public void division()
    {
        if(b!=0){
            System.out.println("Division : "+ a/b);
        }else{
            System.out.println("Invalid input");
        }
    }
}
