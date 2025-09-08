package jdk;

import lombok.RequiredArgsConstructor;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;

@RequiredArgsConstructor
public class LogInvocationHandler implements InvocationHandler {
    private final Object target;
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        System.out.println("proxy:" + proxy.getClass().getName());
        System.out.println("method:" + method.getName());
        System.out.println("args:" + Arrays.toString(args));
        Object arg = args[0];
        if(arg instanceof Integer){
            args[0] = 2;
        }
        Object invoke = method.invoke(target, args);
        System.out.println("方法调用后");
        return invoke;
    }
}
