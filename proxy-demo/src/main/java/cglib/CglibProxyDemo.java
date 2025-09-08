package cglib;

import net.sf.cglib.proxy.Enhancer;
import net.sf.cglib.proxy.MethodInterceptor;
import net.sf.cglib.proxy.MethodProxy;

import java.lang.reflect.Method;

public class CglibProxyDemo {
    public static void main(String[] args) {
        // 1. 创建Enhancer（CGLIB的核心类）
        Enhancer enhancer = new Enhancer();
        
        // 2. 设置父类（目标类）
        enhancer.setSuperclass(OrderServiceImpl.class);
        
        // 3. 设置回调（相当于JDK的InvocationHandler）
        enhancer.setCallback(new LogMethodInterceptor());
        
        // 4. 创建代理对象
        OrderServiceImpl proxy = (OrderServiceImpl) enhancer.create();
        
        // 5. 通过代理调用方法
        proxy.createOrder("iPhone");
        System.out.println(proxy.getOrderStatus(456));
    }
}

// CGLIB的方法拦截器
class LogMethodInterceptor implements MethodInterceptor {
    @Override
    public Object intercept(Object obj, Method method, Object[] args, MethodProxy proxy) throws Throwable {
        System.out.println("[CGLIB代理] 方法调用前: " + method.getName());
        Object result = proxy.invokeSuper(obj, args); // 调用父类（目标类）的方法
        System.out.println("[CGLIB代理] 方法调用后");
        return result;
    }
}