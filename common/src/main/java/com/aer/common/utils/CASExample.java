package com.aer.common.utils;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicStampedReference;

public class CASExample {
    public static void main(String[] args) {
        System.out.println(notWithRef());
        System.out.println(withRef());
        System.out.println(cas());
    }

    public static boolean notWithRef() {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        while (true) {
            int oldValue = atomicInteger.get();
            int newValue = oldValue + 1;
            if (atomicInteger.compareAndSet(oldValue, newValue)) {
                return true;
            }
        }
    }

    public static boolean withRef() {
        AtomicReference<Integer> atomicReference = new AtomicReference<>(0);
        while (true) {
            Integer oldValue = atomicReference.get();
            Integer newValue = oldValue + 1;
            if (atomicReference.compareAndSet(oldValue, newValue)) {
                return true;
            }
        }
    }

    public static boolean cas() {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        int oldValue = atomicInteger.get();
        int newValue = oldValue + 1;
        new Thread(new Runnable() {
            @Override
            public void run() {
                boolean b = atomicInteger.compareAndSet(oldValue, newValue);
                System.out.println(Thread.currentThread().getName() + " " + b);
            }
        }).start();
        return atomicInteger.compareAndSet(oldValue, newValue);
    }

    public static void stampCas() {
        AtomicStampedReference<String> ref = new AtomicStampedReference<>("A", 0);

        // 线程 T1 尝试从 A 改到 C
        new Thread(() -> {
            int[] stampHolder = new int[1];
            String value = ref.get(stampHolder);
            int stamp = stampHolder[0];
            System.out.println("T1 初始值=" + value + ", stamp=" + stamp);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
            }

            boolean success = ref.compareAndSet(value, "C", stamp, stamp + 1);
            System.out.println("T1 CAS结果=" + success + ", 当前值=" + ref.getReference() + ", 当前stamp=" + ref.getStamp());
        }).start();

        // 线程 T2 执行 A->B->A
        new Thread(() -> {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
            }
            int stamp = ref.getStamp();
            ref.compareAndSet("A", "B", stamp, stamp + 1);
            System.out.println("T2 修改 A->B, stamp=" + ref.getStamp());

            stamp = ref.getStamp();
            ref.compareAndSet("B", "A", stamp, stamp + 1);
            System.out.println("T2 修改 B->A, stamp=" + ref.getStamp());
        }).start();
    }

}
