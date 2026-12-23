package it.unibs.ps.LambdaExpressionExample;

public class LambdaUtils {

    public static String[] applicaLambda(
            String[] array,
            FunctionInterface<String, String> lambda) {

        String[] result = new String[array.length];

        int i = 0;

        for (String a : array) {
            String b = lambda.applica(a);
            result[i] = b;
            i++;
        }

        return result;
    }
}
