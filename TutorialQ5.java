class Calculator{

public static int add(int a,int b){
return a+b;
}
public static int multiply(int a,int b){
return a*b;
}
public static int square(int n){
return n*n;
}

}

public class TutorialQ5{
public static void main(String[]args){



// (3∗4+5∗7)^2
int part1 = Calculator.add(Calculator.multiply(3,4),Calculator.multiply(5,7));
int part2 = Calculator.square(part1);

System.out.println("Result of (3*4+5*7)^2 is :    "+part2);


//(4+7)^2 +(8+3)^2
int part3= Calculator.square(Calculator.add(4,7));
int part4= Calculator.square(Calculator.add(8,3));

System.out.println("Result of (4+7)^2+ (8+3)^2 is : "+ Calculator.add(part3,part4));

}
}