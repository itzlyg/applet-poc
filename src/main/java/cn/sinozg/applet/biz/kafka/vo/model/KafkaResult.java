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

package cn.sinozg.applet.biz.kafka.vo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.kafka.clients.producer.RecordMetadata;

/**
 *
 * @author xieyubin
 * @since 2026-12-19 21:20:35
 */
@Data
public class KafkaResult {
    @Schema(description = "是否成功")
    private boolean success;
    @Schema(description = "分区")
    private int partition;
    @Schema(description = "偏移量")
    private long offset;
    @Schema(description = "主键ID")
    private String id;
    @Schema(description = "错误信息")
    private String error;

    public KafkaResult(RecordMetadata rm, String id) {
        this.success = true;
        this.partition = rm.partition();
        this.offset = rm.offset();
        this.id = id;
    }

    public KafkaResult(Throwable ex, String id) {
        this.success = false;
        this.error = ex.getMessage();
        this.id = id;
    }
}
