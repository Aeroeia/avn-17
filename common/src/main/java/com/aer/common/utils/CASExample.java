package com.aer.common.utils;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class CASExample {
    public static void main(String[] args) {
        System.out.println(notWithRef());
        System.out.println(withRef());
    }
    public static boolean notWithRef(){
        AtomicInteger atomicInteger = new AtomicInteger(0);
        while(true){
            int oldValue = atomicInteger.get();
            int newValue = oldValue + 1;
            if(atomicInteger.compareAndSet(oldValue,newValue)){
                return true;
            }
        }
    }
    public static boolean withRef(){
        AtomicReference<Integer> atomicReference = new AtomicReference<>(0);
        while(true){
            Integer oldValue = atomicReference.get();
            Integer newValue = oldValue + 1;
            if(atomicReference.compareAndSet(oldValue,newValue)){
                return true;
            }
        }
    }

}
