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

package cn.sinozg.applet.controller.api;

import cn.sinozg.applet.biz.kafka.service.KafkaService;
import cn.sinozg.applet.biz.kafka.vo.request.KafkaSendRequest;
import cn.sinozg.applet.biz.kafka.vo.response.KafkaTopicDetailResponse;
import cn.sinozg.applet.common.core.base.BaseRequest;
import cn.sinozg.applet.common.core.base.BaseResponse;
import cn.sinozg.applet.common.utils.MsgUtil;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author xieyubin
 * @since 2026-12-14 20:37:24
 */
@Slf4j
@RestController
@RequestMapping("/api/anon/kafka")
public class KafkaController {

    @Resource
    private KafkaService kafkaService;

    /**
     * 获取Topic列表
     */
    @PostMapping("/topics")
    public BaseResponse<List<String>> getTopics(@RequestBody @Valid BaseRequest<String> request) {
        List<String> list = kafkaService.topicList();
        return MsgUtil.ok(list);
    }

    /**
     * 获取Topic详情
     */
    @PostMapping("/details")
    public BaseResponse<List<KafkaTopicDetailResponse>> getTopicDetails(@RequestBody @Valid BaseRequest<String> request) {
        String topic = MsgUtil.params(request);
        List<KafkaTopicDetailResponse> list = kafkaService.topicDetail(topic);
        return MsgUtil.ok(list);
    }

    /**
     * 发送测试消息
     */
    @PostMapping("/normal")
    @Operation(summary = "发送普通消息", description = "发送到普通主题的消息")
    public BaseResponse<String> sendNormalMessage(@RequestBody @Valid BaseRequest<KafkaSendRequest> request) {
        KafkaSendRequest params = MsgUtil.params(request);
        String messageId = kafkaService.sendMessage(params, null, false);
        return MsgUtil.ok(messageId);
    }

    @PostMapping("/partition")
    @Operation(summary = "发送分区消息", description = "发送到分区主题的消息，相同业务ID的消息会被发送到同一分区")
    public BaseResponse<String> sendPartitionMessage(@RequestBody @Valid BaseRequest<KafkaSendRequest> request) {
        KafkaSendRequest params = MsgUtil.params(request);
        String messageId = kafkaService.sendMessage(params, params.getBizId(), true);
        return MsgUtil.ok(messageId);
    }

    @PostMapping("/delay")
    @Operation(summary = "测试延迟发送消息", description = "测试延迟发送消息")
    public BaseResponse<String> sendDelayMessage(@RequestBody @Valid BaseRequest<KafkaSendRequest> request) {
        KafkaSendRequest params = MsgUtil.params(request);
        kafkaService.sendDelayMessage(params);
        return MsgUtil.ok();
    }

    @PostMapping("/transactional")
    @Operation(summary = "发送事务消息", description = "发送到事务主题的消息，支持事务特性")
    public BaseResponse<String> sendTransactionalMessage(@RequestBody @Valid BaseRequest<KafkaSendRequest> request) {
        KafkaSendRequest params = MsgUtil.params(request);
        String messageId = kafkaService.sendTransactionalMessage(params);
        return MsgUtil.ok(messageId);
    }
}
