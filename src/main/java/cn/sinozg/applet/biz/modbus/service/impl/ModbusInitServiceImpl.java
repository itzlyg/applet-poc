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

package cn.sinozg.applet.biz.modbus.service.impl;

import cn.sinozg.applet.common.properties.AppProperties;
import cn.sinozg.applet.modbus.model.DbDeviceBus;
import cn.sinozg.applet.modbus.model.DbDeviceModbus;
import cn.sinozg.applet.modbus.model.DbDeviceRegister;
import cn.sinozg.applet.modbus.model.DbDeviceSlave;
import cn.sinozg.applet.modbus.service.ModbusDataService;
import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 可以查询数据库，获取到要定时读取的Modbus的配置信息，最后转成实体对象
 *
 * @author xieyubin
 * @since 2026-12-11 18:02:09
 */
@Service
public class ModbusInitServiceImpl implements ModbusDataService {

    @Resource
    private AppProperties app;

    @Override
    public List<DbDeviceModbus> loadModbusConfigs() {
        DbDeviceModbus modbus = new DbDeviceModbus();
        List<DbDeviceBus> list = new ArrayList<>();
        modbus.setIp(app.getModbusHost());
        modbus.setPort(app.getModbusPort());
        DbDeviceBus bs = new DbDeviceBus();
        bs.setBus(1);
        bs.setPollInterval(10L);
        DbDeviceSlave slave = new DbDeviceSlave();
        slave.setSlaveId(1);
        slave.setSectionLength(24);

        DbDeviceRegister register = new DbDeviceRegister();
        register.setDeviceId("deviceId");
        register.setRegisterIndex(0);
        register.setRegisterLength(13);
        slave.setIndexList(List.of(register));
        bs.setSlaveDevices(List.of(slave));
        list.add(bs);
        modbus.setBusSlave(list);
        return List.of(modbus);
    }
}
