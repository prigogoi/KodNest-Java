package Decisions;

public class ternary3 {
    public static void main(String[] args) {
        int marks = 20;
        String res = (marks>= 35) ? "pass ": "fail";
        System.out.println(res);

        int a = 45;
        int b = 67;
        String res1 = (a > b) ? "A ": "B";
        System.out.println(res1);

        int c = 89;
        int d = 56;
        String res2 = (c < d) ? "A ": "B";
        System.out.println(res2);

        int number = -15;
        String res3 = (number>0) ? "Positive ": "negative";
        System.out.println(res3);

        int n = 0;
        String res4 = (n==0) ? "Zero": "non zero";
        System.out.println(res4);

        int markss = 85;
        String res5 = (markss >= 90) ? " grade A ": (markss  >= 75) ? "grade B " : "grade c";
        System.out.println(res5);


    }
}
