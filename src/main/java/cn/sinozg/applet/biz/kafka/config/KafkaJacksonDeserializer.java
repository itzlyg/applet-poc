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

import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageEntity;
import org.springframework.kafka.support.serializer.JacksonJsonDeserializer;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.jsontype.BasicPolymorphicTypeValidator;

/**
 *
 * @author xieyubin
 * @since 2026-12-20 20:34:52
 */
public class KafkaJacksonDeserializer<T> extends JacksonJsonDeserializer<T> {

    public KafkaJacksonDeserializer() {
        super(createKafkaJsonMapper());
    }

    private static JsonMapper createKafkaJsonMapper() {
        BasicPolymorphicTypeValidator validator =
                BasicPolymorphicTypeValidator.builder()
                        .allowIfSubType(KafkaMessageEntity.class.getPackageName())
                        .build();

        return JsonMapper.builder()
                .polymorphicTypeValidator(validator)
                .build();
    }
}
