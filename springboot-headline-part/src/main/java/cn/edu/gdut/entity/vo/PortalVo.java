package cn.edu.gdut.entity.vo;

import lombok.Data;

/**
 * 创建一个实体类来接收参数
 */
@Data
public class PortalVo {
    private String keyWords;
    private int type;
    private int pageNum;
    private int pageSize;
}
