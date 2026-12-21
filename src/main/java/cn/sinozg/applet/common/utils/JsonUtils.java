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

package cn.sinozg.applet.common.utils;

import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageEntity;
import cn.sinozg.applet.common.config.JacksonConfig;
import org.apache.commons.lang3.StringUtils;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.jsontype.BasicPolymorphicTypeValidator;

/**
 *
 * @author xieyubin
 * @since 2026-12-21 13:06:31
 */
public class JsonUtils extends JsonUtil {

    private static JsonMapper om;

    public static <T> T kafkaPojo(String json, Class<T> clazz) {
        if (StringUtils.isBlank(json)) {
            return null;
        }
        return tryParse(m -> m.readValue(json, clazz), kafkaJackson());
    }

    public static JsonMapper kafkaJackson() {
        if (om == null) {
            BasicPolymorphicTypeValidator validator =
                    BasicPolymorphicTypeValidator.builder()
                            .allowIfSubType(KafkaMessageEntity.class.getPackageName())
                            .build();
            JsonMapper.Builder builder = JacksonConfig.buildConstraints();
            JacksonConfig.initConfig(builder, false, true, true);
            builder.polymorphicTypeValidator(validator);
            om = builder.build();
        }
        return om;
    }
}
