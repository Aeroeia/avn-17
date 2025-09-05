package com.aer.lock.utils;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.DefaultParameterNameDiscoverer;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.expression.common.TemplateParserContext;

import java.lang.reflect.Method;


/*
import java.lang.reflect.Method;

public class TestSpEL {
    public static void main(String[] args) throws Exception {
        Method method = CouponService.class.getMethod("useCoupon", Long.class, String.class);
        Object[] methodArgs = {1001L, "LiHua"};

        String keyTemplate = "lock:coupon:id:#{id}:user:#{user}";
        String realKey = SpELUtil.parse(keyTemplate, method, methodArgs);

        System.out.println(realKey); // lock:coupon:id:1001:user:LiHua
    }
}
 */
public class SpELUtil {

    private static final ExpressionParser parser = new SpelExpressionParser();
    private static final DefaultParameterNameDiscoverer nameDiscoverer = new DefaultParameterNameDiscoverer();

    /**
     * 解析 SpEL 表达式
     * @param expression 表达式，例如 "lock:coupon:id:#{id}"
     * @param method 方法对象
     * @param args 方法参数
     * @return 替换后的字符串
     */
//    public static String parse(String expression, Method method, Object[] args) {
//        // 1. 拿到方法参数名
//        String[] paramNames = nameDiscoverer.getParameterNames(method);
//
//        // 2. 构造上下文
//        StandardEvaluationContext context = new StandardEvaluationContext();
//        if (paramNames != null) {
//            for (int i = 0; i < paramNames.length; i++) {
//                context.setVariable(paramNames[i], args[i]);
//            }
//        }
//
//        // 3. 解析表达式
//        return parser.parseExpression(expression, new TemplateParserContext())
//                     .getValue(context, String.class);
//    }

    public static String parse(String expression, ProceedingJoinPoint point) {
        Method method = ((MethodSignature) point.getSignature()).getMethod();
        String[] paramNames = ((MethodSignature) point.getSignature()).getParameterNames();
        Object[] args = point.getArgs();

        StandardEvaluationContext context = new StandardEvaluationContext();
        for (int i = 0; i < paramNames.length; i++) {
            context.setVariable(paramNames[i], args[i]);
        }

        return parser.parseExpression(expression, new TemplateParserContext())
                .getValue(context, String.class);
    }

}
