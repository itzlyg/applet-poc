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

package cn.sinozg.applet.biz.modbus.model;

import cn.sinozg.applet.common.annotation.ModbusCalc;
import cn.sinozg.applet.modbus.model.BaseReadModbusDeviceInfo;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author xieyubin
 * @since 2026-12-11 19:00:08
 */
@Getter
@Setter
public class ModbusReadDeviceInfo extends BaseReadModbusDeviceInfo {

    @ModbusCalc(description = "第一位", index = 0)
    private BigDecimal first;

    @ModbusCalc(description = "第二位", index = 1)
    private BigDecimal second;
}
