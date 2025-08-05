package com.moon.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.moon.config.CustomTableConfig;
import com.moon.mapper.DynamicTableMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DynamicTableService {

    @Autowired
    private DynamicTableMapper dynamicTableMapper;
    
    @Autowired
    private CustomTableConfig customTableConfig;

    public void insertDynamic(String tableName, Map<String, Object> data) {
        // 检查入参字段是否与配置文件中的字段完全匹配
        List<String> configFields = customTableConfig.getFields();
        List<String> inputFields = new ArrayList<>(data.keySet());
        
        // 检查是否有配置文件中不存在的字段
        List<String> invalidFields = inputFields.stream()
                .filter(field -> !configFields.contains(field))
                .collect(Collectors.toList());
        
        // 检查是否缺少配置文件中的必需字段
        List<String> missingFields = configFields.stream()
                .filter(field -> !inputFields.contains(field))
                .collect(Collectors.toList());
        
        // 如果有不匹配的字段，抛出异常
        if (!invalidFields.isEmpty() || !missingFields.isEmpty()) {
            StringBuilder errorMessage = new StringBuilder("字段验证失败: ");
            
            if (!invalidFields.isEmpty()) {
                errorMessage.append("包含不允许的字段: ").append(String.join(", ", invalidFields));
            }
            
            if (!missingFields.isEmpty()) {
                if (!invalidFields.isEmpty()) {
                    errorMessage.append("; ");
                }
                errorMessage.append("缺少必需字段: ").append(String.join(", ", missingFields));
            }
            
            throw new IllegalArgumentException(errorMessage.toString());
        }
        
        // 字段验证通过，直接使用原始数据
        dynamicTableMapper.insertDynamic(tableName, data);
    }
}