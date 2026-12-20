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

package cn.sinozg.applet.biz.kafka.scheduled;

import cn.sinozg.applet.biz.kafka.factory.RocksStore;
import cn.sinozg.applet.biz.kafka.service.KafkaProducerService;
import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageParams;
import cn.sinozg.applet.common.utils.AppletUtil;
import cn.sinozg.applet.common.utils.SpringUtil;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;

/**
 * 延时消息转发线程
 * @author xieyubin
 * @since 2026-12-19 20:59:04
 */
@Slf4j
public class DelayMsgTransferTask implements Runnable {
    /**
     * 重试次数上限
     */
    private static final int MAX_RETRY = 16;
    private static final long SLEEP_TIME = 1000L;


    @Override
    public void run() {
        Thread currentThread = Thread.currentThread();
        KafkaProducerService kafkaSendService = SpringUtil.getBean(KafkaProducerService.class);
        while (!currentThread.isInterrupted()) {
            try {
                List<KafkaMessageParams<?>> records = RocksStore.scanTodoMsg();
                if (records.isEmpty()) {
                    log.debug("暂无待转发的延时消息，休眠一下!");
                    AppletUtil.sleep(SLEEP_TIME);
                    continue;
                }
                List<String> idList = new ArrayList<>();
                for (KafkaMessageParams<?> record : records) {
                    // 如果发送失败，重试最多16次，再失败则放弃这条消息
                    boolean isOk = kafkaSendService.sendMessage(record, MAX_RETRY);
                    if (isOk) {
                        idList.add(record.getId());
                    }
                    // todo 后续考虑处理发送失败。
                }
                RocksStore.batchDelete(idList);
            } catch (Exception e) {
                log.error("转存rocksdb任务错误", e);
            }
        }
        log.error("DelayMsgTransferTask 异常中断，需人工排查………………");
    }
}
