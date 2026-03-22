package app;

import interfaces.number.MathOperation;
import interfaces.string.StringManipulator;
import services.number.RandomNumberGenerator;
import services.string.StringListProcessor;

import java.util.function.Function;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {

        //anonymous class
        MathOperation mathOperation = new MathOperation() {
            @Override
            public int operate(int a, int b) {
                return a + b;
            }
        };

        //lambda expression
        StringManipulator stringManipulator = s -> s.toUpperCase();

        //method reference
        Function<String, Integer> countUpper = StringListProcessor::countUppercase;

        //using supplier for providing the random number
        Supplier<Integer> number = () -> RandomNumberGenerator.generateRandomNumber(1, 100);

        //using all of them and checking results
        System.out.println(mathOperation.operate(10, 20));
        System.out.println(stringManipulator.modify("lalalal"));
        System.out.println(countUpper.apply("LalAlAL"));
        System.out.println(number.get());
    }
}
