package com.alibaba.cloud.examples.tx;

import org.apache.rocketmq.client.producer.DefaultMQProducer;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.common.message.Message;

/**
 * @author by ZHONGZHAO
 * @Date 2025/10/21 16:01
 */
public class Producer {
    public static void main(String[] args) throws Exception {
        // 初始化一个生产者组，指定组名
        DefaultMQProducer producer = new DefaultMQProducer("my-group-name-A");
        // 指定NameServer地址
        producer.setNamesrvAddr("localhost:9876");
        producer.start();
        // 创建消息，指定Topic、Tag和消息体
        Message message = new Message("topic-name-A", "tag-name-A", "你的测试消息内容".getBytes());
        // 发送消息
        SendResult sendResult = producer.send(message);
        System.out.println("消息发送结果: " + sendResult);
//        producer.shutdown();
    }
}
