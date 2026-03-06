package Week03.Day01.LambdaExpression.WithLambda;

interface Greetings02{
    void sayHello();
}
class Driver{
    static void main(String[] args) {
        Greetings02 g = () -> {
                System.out.println("Hello World2");
            };
        g.sayHello();
        }
    }

