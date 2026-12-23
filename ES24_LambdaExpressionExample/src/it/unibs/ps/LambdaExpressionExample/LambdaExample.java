package it.unibs.ps.LambdaExpressionExample;
import java.util.Arrays;

public class LambdaExample {

    public static void main(String[] args) {

        String[] inputArray = {
            "Hello", "world", "Java", "Lambda"
        };

        FunctionInterface<String, String> applicaFunzione = (String a) -> {

            String b = "";

            for (int i = a.length() - 1; i >= 0; i--) {
                b = b + a.charAt(i);
            }

            return b;
        };

        String[] transformedArray =
            LambdaUtils.applicaLambda(inputArray, applicaFunzione);

        System.out.println(
            "Array trasformato: " +
            Arrays.toString(transformedArray)
        );
    }
}
