package cn.populartech.popular.mom.entity.wip;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
/**
 * @description: 产品SN主体
 * @author 有点慌
 * @date 2025/6/27 12:25
 * @version 
 */
@Data
@TableName("g_sn_status")
@Schema(description = "SN主表")
public class SnEntity {

    @Schema(description="work_order")
    private String workOrder;  //工单（g_wo_base）

    @Schema(description="part_id")
    private Integer partId;     //料号id(sys_part)

    @Schema(description="part_no")
    private String partNo;     //料号(sys_part)

    @Schema(description="part_desc")
    private String partDesc;     //料号描述(sys_part)

    @Schema(description="pdline_id")
    private Integer pdlineId;     //线别id(sys_pdline)

    @Schema(description="pdline_name")
    private String pdlineName;     //线别名称(sys_pdline)

    @Schema(description="stage_id")
    private Integer stageId;     //区段id(sys_stage)

    @Schema(description="stage_code")
    private String stageCode;     //区段代码(sys_stage)

    @Schema(description="stage_name")
    private String stageName;     //区段名称(sys_stage)

    @Schema(description="process_id")
    private Integer processId;     //制程ID(sys_process)

    @Schema(description="process_code")
    private String processCode;     //制程代码(sys_process)

    @Schema(description="process_name")
    private String processName;     //制程名称(sys_process)

    @Schema(description="tenant_id")
    private Integer tenantId;     //租户ID(sys_tenamt)

    @Schema(description="terminal_id")
    private Integer terminalId;     //站点ID(sys_terminal)

    @Schema(description="terminal_name")
    private Integer terminalName;     //站点名称(sys_terminal)

    @Schema(description="machine_id")
    private Integer machineId;     //机台ID(sys_machine)

    @Schema(description="route_id")
    private Integer routeId;     //途程ID(sys_route)

    @Schema(description="route_name")
    private String routeName;     //途程名称(sys_route)

    @Schema(description="emp_id")
    private Integer empId;     //操作员工ID(sys_user)

    @Schema(description="username")
    private String userName;     //操作员工名称(sys_user)

    @Schema(description="tenant_code")
    private String  tenantCode;     //租户代码(sys_tenant)

    @Schema(description="partBurnIn")
    private Integer partBurnIn;     // 烧机、老化时间(sys_attribute_info,sys_part)

    @Schema(description="partJWeight")
    private Double partJWeight;     //净重(sys_attribute_info,sys_part)

    @Schema(description="partMWeight")
    private Double partMWeight;     //毛重(sys_attribute_info,sys_part)

    @Schema(description="partDWeight")
    private Double partDWeight;     //重量差(sys_attribute_info,sys_part)

    @Schema(description="current_status")
    private Double currentStatus;     //状态

    @Schema(description="wip_process")
    private Integer wipProcess;     //生产下一个制程

    @Schema(description="out_pdline_time")
    private LocalDateTime outPdlineTime;     //下线时间

    @Schema(description="pallet_no")
    private String  palletNo;     //栈板号

    @Schema(description="carton_no")
    private String  cartonNo;     //外箱号

    @Schema(description="box_no")
    private String  boxNo;     //内盒号

    @Schema(description="")
    private String  panelNo;     //板边号（SMT产品PCBA板边号）
}
