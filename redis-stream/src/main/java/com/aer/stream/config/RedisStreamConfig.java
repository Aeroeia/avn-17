package com.aer.stream.config;

import com.aer.common.enums.BaseCode;
import com.aer.common.exceptions.DaMaiFrameException;
import com.aer.stream.MessageConsumer;
import com.aer.stream.RedisStreamHandler;
import com.aer.stream.RedisStreamListener;
import com.aer.stream.RedisStreamPush;
import com.aer.stream.constant.RedisStreamConstant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.stream.Consumer;
import org.springframework.data.redis.connection.stream.ObjectRecord;
import org.springframework.data.redis.connection.stream.ReadOffset;
import org.springframework.data.redis.connection.stream.StreamOffset;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.stream.StreamMessageListenerContainer;

import java.time.Duration;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@Configuration
@Slf4j
public class RedisStreamConfig {
    @Bean
    public RedisStreamPush redisStreamPush(StringRedisTemplate redisTemplate){
        return new RedisStreamPush(redisTemplate,new RedisStreamConfigProperties());
    }
    @Bean
    public RedisStreamHandler redisStreamHandler(RedisStreamPush redisStreamPush, StringRedisTemplate redisTemplate){
        return new RedisStreamHandler(redisStreamPush,redisTemplate);
    }
    @Bean
    @ConditionalOnBean(MessageConsumer.class)
    public StreamMessageListenerContainer<String, ObjectRecord<String,String>> stringObjectRecordStreamMessageListenerContainer(
            RedisConnectionFactory redisConnectionFactory,
                RedisStreamHandler redisStreamHandler,
                MessageConsumer messageConsumer)  {
        RedisStreamConfigProperties redisStreamConfigProperties = new RedisStreamConfigProperties();
        //创建容器 多线程阻塞监听信息吗
        StreamMessageListenerContainer.StreamMessageListenerContainerOptions<String, ObjectRecord<String, String>>
                options = StreamMessageListenerContainer.StreamMessageListenerContainerOptions.builder()
                .pollTimeout(Duration.ofSeconds(5))
                .batchSize(10)
                .targetType(String.class)
                .errorHandler(t -> log.error("出现异常", t))
                .executor(createThreadPool()).build();
        StreamMessageListenerContainer<String, ObjectRecord<String, String>> container =
                StreamMessageListenerContainer.create(redisConnectionFactory, options);
        //检查消息分发模式是否正确
        checkConsumerType(redisStreamConfigProperties.getConsumerType());
        //创建监听器 支持多监听
            RedisStreamListener redisStreamListener = new RedisStreamListener(messageConsumer);
            if (RedisStreamConstant.GROUP.equals(redisStreamConfigProperties.getConsumerType())) {
                //创建stream-group绑定
                redisStreamHandler.bindingGroup(redisStreamConfigProperties.getStreamName(),
                        redisStreamConfigProperties.getConsumerGroup());
                //创建消费者名 收到消息自动ack
                container.receiveAutoAck(Consumer.from(redisStreamConfigProperties.getConsumerGroup(),
                                redisStreamConfigProperties.getConsumerName()),
                        StreamOffset.create(redisStreamConfigProperties.getStreamName(), ReadOffset.lastConsumed()),
                        redisStreamListener);
            } else {
                container.receive(StreamOffset.fromStart(redisStreamConfigProperties.getStreamName()), redisStreamListener);
            }
        container.start();
        return container;
    }

    public ThreadPoolExecutor createThreadPool(){
        int coreThreadCount = Runtime.getRuntime().availableProcessors();
        AtomicInteger threadCount = new AtomicInteger(1);
        return new ThreadPoolExecutor(
                coreThreadCount,
                2 * coreThreadCount,
                30,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(100),
                r -> {
                    Thread thread = new Thread(r);
                    thread.setName("thread-consumer-stream-task-" + threadCount.getAndIncrement());
                    return thread;
                });
    }
    public void checkConsumerType(String consumerType){
        if ((!RedisStreamConstant.GROUP.equals(consumerType)) && (!RedisStreamConstant.BROADCAST.equals(consumerType))) {
            throw new DaMaiFrameException(BaseCode.REDIS_STREAM_CONSUMER_TYPE_NOT_EXIST);
        }
    }
}

