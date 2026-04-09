package cn.populartech.popular.admin.api.feign;

import cn.populartech.popular.common.core.constant.SecurityConstants;
import cn.populartech.popular.common.core.constant.ServiceNameConstants;
import cn.populartech.popular.common.core.util.R;
import feign.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 文件读取
 *
 * @author popular
 * @date 2024/3/14
 */
@FeignClient(contextId = "remoteFileService", value = ServiceNameConstants.UPMS_SERVICE)
public interface RemoteFileService {

    @GetMapping("/sys-file/oss/file")
    Response getFile(@RequestParam String fileName);

	@RequestMapping(value = "/sys-file/outer/upload", method = RequestMethod.POST, consumes = MediaType.MULTIPART_FORM_DATA_VALUE
			, produces = MediaType.APPLICATION_JSON_VALUE)
	R upload(@RequestPart("file") MultipartFile file, @RequestHeader(SecurityConstants.FROM)String from);
}
