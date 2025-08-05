package com.moon.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

@Mapper
public interface DynamicTableMapper {
    void insertDynamic(@Param("tableName") String tableName, @Param("data") Map<String, Object> data);
}