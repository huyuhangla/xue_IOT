package org.xue.xue_iot.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.xue.xue_iot.pojo.ErrorCode;
import org.xue.xue_iot.pojo.Result;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.Map;

@RestController
@Tag(name = "系统健康", description = "服务状态检测")
public class HealthController {
    @Autowired
    private DataSource dataSource;
    @GetMapping("/api/v1/health")
    @Operation(summary = "健康检查", description = "检测数据库连接是否正常，无需登录")
    public Result<Map<String,Object>> health(){
        try(Connection cn = dataSource.getConnection()){
            return Result.success(Map.of("status", "up",
                    "message", "Database connection successful"));
        }
        catch(Exception e){
            return Result.error(ErrorCode.ERROR_DATA_BASE, e.getMessage());
    }
    }
}
