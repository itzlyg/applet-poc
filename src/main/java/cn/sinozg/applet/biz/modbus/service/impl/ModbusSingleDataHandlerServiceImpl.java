package cn.sinozg.applet.biz.modbus.service.impl;/*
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

import cn.sinozg.applet.biz.modbus.model.ModbusReadDeviceInfo;
import cn.sinozg.applet.common.utils.JsonUtil;
import cn.sinozg.applet.modbus.model.CfgModbus;
import cn.sinozg.applet.modbus.service.SingleDataHandlerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 消费到定时读取的Modbus的，转为实体后信息。再处理业务
 * @author xieyubin
 * @since 2026-12-11 18:52:21
 */
@Slf4j
@Service
public class ModbusSingleDataHandlerServiceImpl implements SingleDataHandlerService<ModbusReadDeviceInfo> {

    @Override
    public ModbusReadDeviceInfo newInstance() {
        ModbusReadDeviceInfo device = new ModbusReadDeviceInfo();
        device.setDeviceId("deviceId");
        return device;
    }

    @Override
    public void singleHandler(ModbusReadDeviceInfo info) {
        log.info("采集到的到数据为：{}", JsonUtil.toJson(info));
    }

    @Override
    public void handleError(CfgModbus config, int slaveId, Throwable error) {
        log.error("错误信息为：{}", error.getMessage());
    }
}
