package cn.populartech.popular.mom.remoteEntity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class ReturnEntity<T> {
	private static final long serialVersionUID = 1L;


	@Schema(description = "返回标记：成功标记=0，失败标记=1")
	private String code;

	@Schema(description = "返回信息")
	private String msg;

	@Schema(description = "数据")
	private T data;
}
