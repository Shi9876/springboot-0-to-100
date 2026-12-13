package com.learn.springboot.dev.module2SpringBootWebTutorialApplication.StreamAPI;


//Lambda, Stream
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
        Walkable obj = (steps, isEnabled) -> {
            System.out.println("Walking fast "+ steps +" steps.");
            return 2*steps;
        };

        Walkable obj2 = (steps, isEnabled) -> 2*steps;//if defining just one express then no need to write the implementation  in curly braces

        obj.walk(4, true);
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

