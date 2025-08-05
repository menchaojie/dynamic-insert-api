package com.moon.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.moon.common.ApiResponse;
import com.moon.config.CustomTableConfig;
import com.moon.service.DynamicTableService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "信息入库表")
@RestController
@RequestMapping("/api/userinfo")
public class UserInfoController {

    @Autowired
    private CustomTableConfig customTableConfig;

    @Autowired
    private DynamicTableService dynamicTableService;

    @GetMapping("/fields")
    public ApiResponse<Object> getFields() {
        return ApiResponse.success(customTableConfig.getFields());
    }

    @PostMapping("/add")
    public ApiResponse<String> add(
        @Parameter(
            description = "动态字段用户数据，字段必须和配置文件custom.fields一致。示例：{\"username\":\"张三\",\"name\":\"etst\",\"email\":\"zhang@test.com\",\"phone\":\"13800138000\",\"address\":\"北京市朝阳区\"}",
            required = true
        )
        @RequestBody Map<String, Object> data
    ) {
        try {
            String tableName = customTableConfig.getTableName();
            dynamicTableService.insertDynamic(tableName, data);
            return ApiResponse.success("数据写入成功", "操作完成");
        } catch (IllegalArgumentException e) {
            return ApiResponse.error(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error("系统错误: " + e.getMessage());
        }
    }

}