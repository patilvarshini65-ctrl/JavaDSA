package Week03.Day01.LambdaExpression.WithoutLambda;
interface Greeting {
    void SayHello();
}
class Demo{
    public static void main(String[] args) {
        Greeting g = new Greeting(){
            @Override
            public void SayHello(){
                System.out.println("Hello world");
            }
        };
        g.SayHello();
    }
}