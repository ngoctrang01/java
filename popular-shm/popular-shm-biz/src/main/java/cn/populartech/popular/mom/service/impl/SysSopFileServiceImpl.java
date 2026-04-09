package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.admin.api.feign.RemoteFileService;
import cn.populartech.popular.common.core.constant.SecurityConstants;
import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.common.security.service.PopularUser;
import cn.populartech.popular.common.security.util.SecurityUtils;
import cn.populartech.popular.mom.entity.SysSopfileDetailEntity;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.populartech.popular.mom.entity.SysSopFileEntity;
import cn.populartech.popular.mom.mapper.SysSopFileMapper;
import cn.populartech.popular.mom.service.SysSopFileService;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * ${tableComment}
 *
 * @author pig
 * @date 2024-06-11 15:50:32
 */
@Service
public class SysSopFileServiceImpl extends ServiceImpl<SysSopFileMapper, SysSopFileEntity> implements SysSopFileService {
	@Autowired
	private RemoteFileService remoteFileService;
	@Autowired
	private  SysSopfileDetailServiceImpl detailService;

	public R uploadFile(MultipartFile file,SysSopFileEntity sysSopFile){
		String fileNme = file.getOriginalFilename();
		try {
			PopularUser user = SecurityUtils.getUser();
			File convFile =convert(file);
			// 写入文件
			SysSopFileEntity sopFileEntity =new SysSopFileEntity();
			sopFileEntity.setFileName(fileNme);

			R r =remoteFileService.upload(file, SecurityConstants.FROM_IN);
			sopFileEntity.setUrl(((Map)r.getData()).get("url").toString());
			sopFileEntity.setCreateTime(LocalDateTime.now());
			sopFileEntity.setEnabled(sysSopFile.getEnabled());
			sopFileEntity.setRemarks(sysSopFile.getRemarks());
			sopFileEntity.setCreateBy(user.getId().intValue());
			sopFileEntity.setDeptId(user.getDeptId());
			sopFileEntity.setTenantId(user.getTenantId().intValue());
			PDDocument doc = PDDocument.load(convFile);
			PDFRenderer renderer = new PDFRenderer(doc);
			baseMapper.insert(sopFileEntity);
			//List<SysSopfileDetailEntity> detailList = new ArrayList();
			int pageCount = doc.getNumberOfPages();
			for (int i = 0; i < pageCount; i++) {
				// dpi为144，越高越清晰，转换越慢
				int serialNumber = i +1;
				BufferedImage image = renderer.renderImageWithDPI(i, 144); // Windows native DPI
				String imageName = fileNme+"_"+serialNumber;
				SysSopfileDetailEntity detailEntity = new SysSopfileDetailEntity();
				R imageR = remoteFileService.upload(convertBufferedImageToMultipartFile(image,"jpg",imageName), SecurityConstants.FROM_IN);
				detailEntity.setImgUrl(((Map)imageR.getData()).get("url").toString());
				detailEntity.setCreateBy(user.getId().intValue());
				detailEntity.setImgName(imageName);
				detailEntity.setSerialNumber(serialNumber);
				detailEntity.setCreateTime(LocalDateTime.now());
				detailEntity.setFileId(sopFileEntity.getId());
				detailEntity.setTenantId(user.getTenantId().intValue());
				detailService.getBaseMapper().insert(detailEntity);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		return R.ok();
	}

	@Override
	public IPage<Map> getSysSopFilePage(Page page, SysSopFileEntity sysSopFile) {
		return baseMapper.getSysSopFilePage(page,sysSopFile);
	}

	public  MultipartFile convertBufferedImageToMultipartFile(BufferedImage image, String type,String fileName) throws IOException {
		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		ImageIO.write(image, type, byteArrayOutputStream);
		byte[] bytes = byteArrayOutputStream.toByteArray();
		String filename = fileName + '.' + type;
		return new MockMultipartFile(filename, filename, "image/" + type, bytes);
	}

	public static File convert(MultipartFile file) throws IOException {
		File convFile = new File(file.getOriginalFilename());
		convFile.createNewFile();
		try (InputStream inputStream = file.getInputStream();
			 OutputStream outputStream = new FileOutputStream(convFile)) {
			int byteRead = 0;
			byte[] buffer = new byte[1024];
			while ((byteRead = inputStream.read(buffer)) != -1) {
				outputStream.write(buffer, 0, byteRead);
			}
		}
		return convFile;
	}
}