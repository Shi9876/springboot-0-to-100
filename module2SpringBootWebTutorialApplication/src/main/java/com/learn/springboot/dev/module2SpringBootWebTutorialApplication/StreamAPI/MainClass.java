package com.learn.springboot.dev.module2SpringBootWebTutorialApplication.StreamAPI;


import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Lambda, Lambda method inference
// Stream, sorting, filter, map, Collectors

public class MainClass {

    public static void main(String[] args){

        //having WalkFast class already so using that one
        //older way
//        Walkable obj = new WalkFast();
//        obj.walk(4);


        //    Walkable obj = new Walkable() {//defining anonymous class
//        @Override
//        public int walk(int steps) {
//            return 0;
//        }
//    }

        //We are not defining the method name we will just give the method signature and our own implementation
        //Using Lambda
//        Walkable obj = (steps, isEnabled) -> {
//            System.out.println("Walking fast "+ steps +" steps.");
//            return 2*steps;
//        };
//
//        Walkable obj2 = (steps, isEnabled) -> 2*steps;//if defining just one express then no need to write the implementation  in curly braces
//
//        obj.walk(4, true);
//    }
//}


        List<String> fruits = List.of("Banana", "Apple", "Kiwi", "Mango");
//        Stream<String> stream = fruits.stream();
//
//        stream
//                .filter(fruit -> fruit.length() < 6)
//                .sorted()
////                .map(fruit -> fruit.length())//converted one type of data to another
////                .map(fruitLength -> 2*fruitLength)
//                .forEach(fruit -> System.out.println(fruit));

        //How we work in production environment

//       List<Integer> fruitsList = fruits
//                .stream()
//                .map(fruit -> fruit.length())
//                .collect(Collectors.toList());//how do we want to collect it as set, list or map


//        //To remove the duplicate we can use the Set
//        Set<Integer> fruitsList = fruits
//                .stream()
//                .map(fruit -> fruit.length())
//                .collect(Collectors.toSet());//how do we want to collect it as set, list or map

        //For map - define the key mapper and the value mapper
        Map<String, Integer> fruitsList = fruits
                .stream()
//                .map(fruit -> fruit.length())
                .collect(Collectors.toMap(
                        fruit -> fruit,
//                        fruit -> fruit.length()
                        String::length //method reference
                ));//how do we want to collect it as set, list or map

        System.out.println(fruitsList);
    }
}


interface Walkable{ //functional interface
    int walk(int steps, boolean isEnabled);
}

//class WalkFast implements Walkable{ //implementation
//
//    @Override
//    public int walk(int steps){
//        System.out.println("Walking fast "+ steps +" steps.");
//        return 2*steps;
//    }
//}

