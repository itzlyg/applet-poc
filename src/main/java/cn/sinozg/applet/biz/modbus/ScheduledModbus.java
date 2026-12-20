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

package cn.sinozg.applet.biz.modbus;

import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.properties.AppProperties;
import cn.sinozg.applet.common.runner.BaseScheduling;
import cn.sinozg.applet.modbus.factory.ModbusFactory;
import cn.sinozg.applet.modbus.model.ReadBySection;
import cn.sinozg.applet.modbus.properties.ModbusProperties;
import cn.sinozg.applet.modbus.util.ModbusUtil;
import jakarta.annotation.Resource;
import java.util.Arrays;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

/**
 *
 * @author xieyubin
 * @since 2026-12-11 18:04:13
 */
@Slf4j
@Component
public class ScheduledModbus extends BaseScheduling {

    @Resource
    private AppProperties app;

    @Resource
    private ModbusProperties mp;

    public static String id;

    @Override
    public void setParams() {
        this.cron = "0/30 * * * * ?";
    }

    @Override
    public void execute() {
        if (!mp.isEnabled()) {
            return;
        }
        log.info("执行定时任务！！");
        write();
        Integer[] integers = read();
        if (integers == null || integers.length == 0) {
            log.error("读取数据错误!!!");
        } else {
            log.info("读取到的数据为：{}", Arrays.toString(integers));
        }
    }

    private void write() {
        try {
            int v = RandomUtils.insecure().randomInt(1, 128);
            int[] registers = new int[12];
            for (int i = 0; i < 12; i++) {
                registers[i] = v + i;
            }
            boolean ok = ModbusFactory.getInstance().write(getId(), 1, 1, registers);
            log.info("写入的数据为：{}, 是否成功:{}", v, ok);
        } catch (Exception e) {
            throw new AppException(e);
        }
    }

    public Integer[] read () {
        ReadBySection section = new ReadBySection(0, 13);
        List<ReadBySection> list = List.of(section);
        try {
            return ModbusFactory.getInstance().read(1, getId(), list);
        } catch (Exception e) {
            log.error("上报信息错误", e);
        }
        return null;
    }

    private String getId() {
        if (StringUtils.isBlank(id)) {
            id = ModbusUtil.modbusKey(app.getModbusHost(), app.getModbusPort());
        }
        return id;
    }
}
