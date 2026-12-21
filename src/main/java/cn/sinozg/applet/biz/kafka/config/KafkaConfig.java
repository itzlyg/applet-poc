/*
 * Copyright (C) 2020-2026, Xie YuBin
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package cn.sinozg.applet.biz.kafka.config;

import cn.sinozg.applet.biz.kafka.constant.KafkaConstant;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageEntity;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageParams;
import java.util.HashMap;
import java.util.Map;
import javax.sql.DataSource;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.retry.RetryPolicy;
import org.springframework.core.retry.RetryTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaAdmin;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.support.serializer.JacksonJsonDeserializer;
import org.springframework.kafka.transaction.KafkaTransactionManager;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.jsontype.BasicPolymorphicTypeValidator;

/**
 * Kafka配置类<br/>
 * 配置Kafka主题、生产者、消费者等
 * @author xieyubin
 * @since 2026-12-13 21:05:16
 */
@EnableKafka
@Configuration
public class KafkaConfig {

    /**
     * 创建普通消息主题
     * 3个分区，1个副本
     *
     * @return 普通消息主题
     */
    @Bean
    public NewTopic normalTopic() {
        // 参数：主题名称、分区数、副本数
        return new NewTopic(KafkaConstant.NORMAL_TOPIC, 3, (short) 1);
    }

    /**
     * 创建分区消息主题
     * 5个分区，1个副本
     *
     * @return 分区消息主题
     */
    @Bean
    public NewTopic partitionTopic() {
        return new NewTopic(KafkaConstant.PARTITION_TOPIC, 5, (short) 1);
    }

    /**
     * 创建事务消息主题
     * 3个分区，1个副本
     *
     * @return 事务消息主题
     */
    @Bean
    public NewTopic transactionalTopic() {
        return new NewTopic(KafkaConstant.TRANSACTIONAL_TOPIC, 3, (short) 1);
    }

    /**
     * 创建死信主题
     * 1个分区，1个副本
     *
     * @return 死信主题
     */
    @Bean
    public NewTopic deadLetterTopic() {
        return new NewTopic(KafkaConstant.DEAD_LETTER_TOPIC, 1, (short) 1);
    }

    /**
     * 创建延迟主题
     * 1个分区，1个副本
     *
     * @return 死信主题
     */
    @Bean
    public NewTopic delayTopic() {
        return new NewTopic(KafkaConstant.DEAD_LETTER_TOPIC, 1, (short) 1);
    }

    /**
     * 配置事务生产者工厂
     *
     * @return 事务生产者工厂
     */
    @Bean
    public ProducerFactory<String, KafkaMessageParams<?>> transactionalProducerFactory() {
        Map<String, Object> configProps = new HashMap<>();
        configProps.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, KafkaConstant.SERVERS);
        configProps.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        configProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, KafkaJacksonSerializer.class);
        configProps.put(ProducerConfig.ACKS_CONFIG, "all");
        configProps.put(ProducerConfig.RETRIES_CONFIG, 3);
        configProps.put(ProducerConfig.BATCH_SIZE_CONFIG, 16384);
        configProps.put(ProducerConfig.BUFFER_MEMORY_CONFIG, 33554432);
        // 配置事务ID前缀
        configProps.put(ProducerConfig.TRANSACTIONAL_ID_CONFIG, KafkaConstant.TRANSACTION_ID_PREFIX);
        configProps.put(ProducerConfig.PARTITIONER_CLASS_CONFIG, BusinessIdPartitioner.class.getName());

        DefaultKafkaProducerFactory<String, KafkaMessageParams<?>> factory = new DefaultKafkaProducerFactory<>(configProps);
        // 开启事务支持
        factory.transactionCapable();
        return factory;
    }

    @Bean
    public ConsumerFactory<String, KafkaMessageParams<?>> consumerFactory() {
        Map<String, Object> configProps = new HashMap<>();
        configProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, KafkaConstant.SERVERS);
        configProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        configProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, KafkaJacksonDeserializer.class);
        // 关闭自动提交，由业务代码手动提交消费偏移量
        configProps.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
        // 当没有已提交的消费偏移量时，从最早的消息开始消费
        configProps.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        // 核心修复：只消费已提交（COMMIT）的事务消息，丢弃/跳过未提交或已中止（ABORT）的事务消息
        configProps.put(ConsumerConfig.ISOLATION_LEVEL_CONFIG, "read_committed");
        // ConsumerConfig.SHARE_ACKNOWLEDGEMENT_MODE_CONFIG
        configProps.put(JacksonJsonDeserializer.VALUE_DEFAULT_TYPE, KafkaMessageParams.class);

        configProps.put(JacksonJsonDeserializer.TRUSTED_PACKAGES, "*");
        return new DefaultKafkaConsumerFactory<>(configProps);
    }

    /**
     * 构建 监听
     * @param cf 配置
     * @return 监听
     */
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, KafkaMessageParams<?>> kafkaListenerContainerFactory(ConsumerFactory<String, KafkaMessageParams<?>> cf) {
        ConcurrentKafkaListenerContainerFactory<String, KafkaMessageParams<?>> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(cf);
        factory.setBatchListener(true);
        factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL_IMMEDIATE);
        return factory;
    }

    /**
     * 配置事务Kafka模板
     *
     * @return 事务Kafka模板
     */
    @Bean
    public KafkaTemplate<String, KafkaMessageParams<?>> kafkaTemplate() {
        KafkaTemplate<String, KafkaMessageParams<?>> template = new KafkaTemplate<>(transactionalProducerFactory());
        template.setAllowNonTransactional(true);
        return template;
    }

    /**
     * 因为下面Kafka的事物会重写事物管理器，这里需要将数据库的设置为默认，否则数据库的就会失效
     * @param dataSource 数据源
     * @return 事物管理器
     */
    @Bean
    @Primary
    public DataSourceTransactionManager transactionManager(DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

    /**
     * 配置Kafka事务管理器<br/>
     * 在使用kafka的时候会自动实现事物，不需要和db一样
     * @return Kafka事务管理器
     */
    @Bean
    public KafkaTransactionManager<String, KafkaMessageParams<?>> kafkaTransactionManager() {
        return new KafkaTransactionManager<>(transactionalProducerFactory());
    }

    @Bean
    public KafkaAdmin kafkaAdmin() {
        Map<String, Object> configs = new HashMap<>();
        configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, KafkaConstant.SERVERS);
        return new KafkaAdmin(configs);
    }


    @Bean
    public RetryTemplate kafkaRetryTemplate() {
        RetryTemplate retryTemplate = new RetryTemplate();
        // 重试策略：最多重试3次，每次间隔1秒 maxRetries 和退避策略backOff 互斥
        RetryPolicy retryPolicy = RetryPolicy.builder()
                .maxRetries(3).build();
        retryTemplate.setRetryPolicy(retryPolicy);
        return retryTemplate;
    }

    private JsonMapper createKafkaJsonMapper() {
        BasicPolymorphicTypeValidator validator =
                BasicPolymorphicTypeValidator.builder()
                        .allowIfSubType(KafkaMessageEntity.class.getPackageName())
                        .build();

        return JsonMapper.builder()
                .polymorphicTypeValidator(validator)
                .build();
    }
}
