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

package cn.sinozg.applet.biz.explore.service;

import cn.sinozg.applet.biz.explore.vo.response.ExcelImportResponse;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author xieyubin
 * @since 2026-12-18 22:13:17
 */
public interface ExcelService {

    /**
     * excel导入
     * @param file 文件
     * @return 文件内容
     */
    List<ExcelImportResponse> importExcel(MultipartFile file);

    /**
     * excel 导出
     * @param response HttpServletResponse
     */
    void exportExcel (HttpServletResponse response);

    /**
     * 按照模板样式导出excel
     * @param response HttpServletResponse
     */
    void exportWithTemp (HttpServletResponse response);

    /**
     * 下载excel模板
     * @param response HttpServletResponse
     */
    void downloadTemp(HttpServletResponse response);
}
