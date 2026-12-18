package cn.sinozg.applet.biz.system.vo.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

/**
 * @author xieyubin
 * @since 2024-08-23 17:09:11
 */
@Data
public class FilesDeleteRequest {

    /**
     * 业务id
     */
    @Length(max=60)
    private String bussId;

    /**
     * 订单ids 集合
     */
    @Length(max=600)
    private String ids;

    @JsonIgnore
    private List<String> idList;
}
