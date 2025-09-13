package execute;

import base.InitializeHandler;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Comparator;
import java.util.Map;

/**
 * @program: 极度真实还原大麦网高并发实战项目。 添加 阿星不是程序员 微信，添加时备注 大麦 来获取项目的完整资料 
 * @description: 用于处理应用程序启动执行的基类
 * @author: 阿星不是程序员
 **/
@Slf4j
@AllArgsConstructor
public abstract class AbstractApplicationExecute {
    
    private final ConfigurableApplicationContext applicationContext;
    
    public void execute(){
        log.info("执行初始化操作:{}",type());
        Map<String, InitializeHandler> beansOfType = applicationContext.getBeansOfType(InitializeHandler.class);
        beansOfType.values().stream()
                .filter(initializeHandler -> initializeHandler.type().equals(type()))
                .sorted(Comparator.comparing(InitializeHandler::executeOrder))
                .forEach(initializeHandler -> initializeHandler.executeInit(applicationContext));
    }
    /**
     * 初始化执行 类型
     * @return 类型
     * */
    public abstract String type();
}
