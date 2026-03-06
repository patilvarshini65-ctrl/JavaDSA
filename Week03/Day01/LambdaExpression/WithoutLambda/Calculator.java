package Week03.Day01.LambdaExpression.WithoutLambda;

interface Calculator {
    int add(int a, int b);
}
 class Driver{
   public static void main(String[] args) {
        Calculator c = (a,b) -> a+b;
       System.out.println("c.add(10,20)");
            }
        }
