public class SwitchExpression {
    public void switchExpressionTest(){
        IO.println(wordToValue("one"));
        IO.println(wordToValueUsingYeild("two"));
    }

    //Java 9 switch expression: (->)
    public int wordToValue(String s) {
        return switch(s) {
            case "one" -> 1;
            case "two" -> 2;
            default -> -1;
        };
    }

    //Java 9 switch expression: (->)
    public int wordToValueUsingYeild(String s) {
        return switch(s) {
            case "one": yield 1;
            case "two": yield 2;
            default: yield -1;
        };
    }
}
