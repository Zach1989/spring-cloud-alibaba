package com.alibaba.cloud.examples.tx;

import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.client.consumer.listener.ConsumeConcurrentlyContext;
import org.apache.rocketmq.client.consumer.listener.ConsumeConcurrentlyStatus;
import org.apache.rocketmq.client.consumer.listener.MessageListenerConcurrently;
import org.apache.rocketmq.common.message.MessageExt;

import java.util.List;

/**
 * @author by ZHONGZHAO
 * @Date 2025/10/21 17:24
 */
public class Consumer {
    public static void main(String[] args) throws Exception {
        // 初始化一个消费者组，指定组名
        DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("my-group-name-A");
        // 指定NameServer地址
        consumer.setNamesrvAddr("localhost:9876");
        // 订阅主题，"*"表示订阅所有Tag的消息
        consumer.subscribe("topic-name-A", "*");
        // 注册回调函数，处理接收到的消息
        consumer.registerMessageListener(new MessageListenerConcurrently() {
            @Override
            public ConsumeConcurrentlyStatus consumeMessage(List<MessageExt> msgs, ConsumeConcurrentlyContext context) {
                for (MessageExt msg : msgs) {
                    System.out.println("收到消息: " + new String(msg.getBody()));
                }
                // 返回消费成功状态
                return ConsumeConcurrentlyStatus.CONSUME_SUCCESS;
            }
        });
        consumer.start();
        System.out.println("消费者已启动");
        // 保持主线程运行
        Thread.currentThread().join();
    }
}
