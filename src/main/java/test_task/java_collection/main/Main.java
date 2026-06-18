package test_task.java_collection.main;

import test_task.java_collection.ArrayMapper;
import test_task.java_collection.Function;


public class Main {

    public static void main(String[] args) {

        Integer[] numbers = {1, 2, 3, 4};
        Integer[] doubled = ArrayMapper.arrayMapping(numbers, new Function<Integer>() {
            @Override
            public Integer apply(Integer o) {
                return o * 2;
            }
        });

        ArrayMapper.printArray(numbers);
        ArrayMapper.printArray(doubled);
    }
}
