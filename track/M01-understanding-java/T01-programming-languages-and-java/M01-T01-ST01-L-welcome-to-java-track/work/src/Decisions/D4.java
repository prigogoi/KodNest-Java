package Decisions;

public class D4 {
    public static void main(String[] args) {
        int marks = 1;
        if(marks >= 91 && marks <= 100)
        {
            System.out.println("Grade A");
        }
        else if(marks >= 81 && marks <=90)
        {
            System.out.println("grade b");
        }
        else if(marks >= 61 && marks <=80)
        {
            System.out.println("grade c"); 
        }
        else if(marks >= 35 && marks <=60)
        {
            System.out.println("grade d");
        }
        else 
        {
            System.out.println("fail");
        }
    }
    
}
