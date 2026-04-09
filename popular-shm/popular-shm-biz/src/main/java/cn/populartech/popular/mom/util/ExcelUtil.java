package cn.populartech.popular.mom.util;

import org.apache.poi.ooxml.POIXMLDocumentPart;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTMarker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.*;

public class ExcelUtil {
	private static Logger logger = LoggerFactory.getLogger(ExcelUtil.class);

	public static List<Map<String, Object>> readExcelByInputStream(InputStream inputstream, String filePath)
			throws Exception {
		// 结果集
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();

		XSSFWorkbook wb = new XSSFWorkbook(inputstream);
		final XSSFSheet sheet = wb.getSheetAt(0);// 得到Excel工作表对象

		Map<String, PictureData> map = getPictures(sheet);//获取图片和位置

	//	Map<String, String> pathMap = printImg(map, filePath);//写入图片，并返回图片路径，key：图片坐标，value：图片路径
		list = readData(sheet);
		return list;
	}


	public static Map<String, PictureData> getPictures(XSSFSheet sheet) throws IOException {
		Map<String, PictureData> map = new HashMap<String, PictureData>();
		List<POIXMLDocumentPart> list = sheet.getRelations();
		for (POIXMLDocumentPart part : list) {
			if (part instanceof XSSFDrawing) {
				XSSFDrawing drawing = (XSSFDrawing) part;
				List<XSSFShape> shapes = drawing.getShapes();
				for (XSSFShape shape : shapes) {
					if (shape instanceof  XSSFPicture) {
						XSSFPicture picture = (XSSFPicture) shape;
						XSSFClientAnchor anchor = picture.getPreferredSize();
						CTMarker marker = anchor.getFrom();
						String key = marker.getRow() + "-" + marker.getCol();
						byte[] data = picture.getPictureData().getData();
						map.put(key, (PictureData) picture.getPictureData());
					} else if (shape instanceof XSSFShapeGroup){
						XSSFShapeGroup shapeGroup = (XSSFShapeGroup) shape;
//						XSSFPicture picture = shapeGroup.createPicture(new XSSFClientAnchor(), 0);
//						XSSFClientAnchor anchor = picture.getPreferredSize();
//						CTMarker marker = anchor.getFrom();
//						String key = marker.getRow() + "-" + marker.getCol();
//						byte[] data = picture.getPictureData().getData();
//						map.put(key, (PictureData) picture.getPictureData());
//						System.out.println("Whole group is anchored upper left:");
						int groupRow = ((XSSFClientAnchor)shapeGroup.getAnchor()).getRow1();
//						long groupRowDy = ((XSSFClientAnchor)shapeGroup.getAnchor()).getDy1();
//						System.out.print("Row: " + groupRow);
//						System.out.println(" + " + groupRowDy + " EMU");

						int groupCol = ((XSSFClientAnchor)shapeGroup.getAnchor()).getCol1();
//						long groupColDx = ((XSSFClientAnchor)shapeGroup.getAnchor()).getDx1();
//						System.out.print("Col: " + groupCol);
//						System.out.println(" + " + groupColDx + " EMU");


						Iterator<XSSFShape> iterator = shapeGroup.iterator();
						// 判断是否存在下一个元素；
						while (iterator.hasNext()) {
							Object obj = iterator.next();
							if (obj instanceof XSSFPicture) {
								XSSFPicture picture = (XSSFPicture) obj;
//								XSSFClientAnchor anchor = picture.getPreferredSize();
//								CTMarker marker = anchor.getFrom();
//								String key = marker.getRow() + "-" + marker.getCol();
								byte[] data = picture.getPictureData().getData();
								map.put(groupRow+"-"+groupCol, (PictureData) picture.getPictureData());
							}
						}

					}
				}
			}
		}
		return map;
	}

//	public static Map<String, String> printImg(Map<String, PictureData> sheetList, String path) throws Exception {
//		Map<String, String> pathMap = new HashMap<String, String>();
//		Object[] key = sheetList.keySet().toArray();
//		File f = new File(path);
//		if (!f.exists()) {
//			f.mkdirs(); // 创建目录
//		}
//		FtpUtil ftpUtil = null;
//		Map<String, String> ftpConfig = FtpConfigUtil.getFtpConfig();
//		for (int i = 0; i < sheetList.size(); i++) {
//			// 获取图片流
//			PictureData pic = sheetList.get(key[i]);
//			// 获取图片索引
//			String picName = key[i].toString();
//			// 获取图片格式
//			String ext = pic.suggestFileExtension();
//			String fileName = UUID.randomUUID()+"";
//			byte[] data = pic.getData();
//
//			// 图片保存路径
//			String imgPath = path + fileName + "." + ext;
//			logger.info("img>>>>>>>>>>"+imgPath);
//			FileOutputStream out = new FileOutputStream(imgPath);
//
//			imgPath = imgPath.substring(0, imgPath.length());// 截取图片路径
//			pathMap.put(picName, "item/" + fileName + "." + ext);
//			out.write(data);
//			out.close();
//			if ("1".equals(ftpConfig.get("isOpen"))) {
//				//上传图片到文件图片服务器
//				ftpUtil = new FtpUtil(ftpConfig.get("hostIp"), Integer.valueOf(ftpConfig.get("port")), ftpConfig.get("userId"), ftpConfig.get("pwd"), "0", "GB2312");
//				ftpUtil.putFile(fileName, imgPath, ftpConfig.get("remotePath") + "item");
//				File file = new File(imgPath);
//				file.delete();
//			}
//		}
//		return pathMap;
//	}

	private static final String encodingFilename(String fileName) {
		fileName = fileName.replace("_", " ");
//		fileName = Md5Utils.hash(fileName + System.nanoTime() + counter++);
		return fileName;
	}

	/**
	 * 读取excel文字
	 *
	 * Excel 07版本以上
	 *
	 * @param sheet
	 */
	public static List<Map<String, Object>> readData(XSSFSheet sheet,Map map) {

		List<Map<String, Object>> newList = new ArrayList<Map<String, Object>>();// 单行数据
		try {

			int rowNum = sheet.getLastRowNum() + 1;
			for (int i = 1; i < rowNum; i++) {// 从第三行开始读取数据,第一行是备注，第二行是标头

				Row row = sheet.getRow(i);// 得到Excel工作表的行
				int o = 0;
				if (row != null) {
					int col = row.getPhysicalNumberOfCells();
					// 单行数据

					Map<String, Object> mapRes = new HashMap<String, Object>();// 每格数据
					for (int j = 0; o < col; j++) {
						Cell cell = row.getCell(j);

						if (cell == null) {
						} else {
							o++;
							if (cell.getCellType() == CellType.NUMERIC) {
								if (DateUtil.isCellDateFormatted(cell)) {
									mapRes.put(j + "", cell.getDateCellValue());
								} else {
									mapRes.put(j + "", cell.getNumericCellValue());
								}
							} else if (cell.getCellType() == CellType.STRING) {
								if (null == cell.getStringCellValue() || "".equals(cell.getStringCellValue())) {
									mapRes.put(j + "", "");
								} else {
									mapRes.put(j + "", cell.getStringCellValue().trim());
								}
							} else {
								mapRes.put(j + "", cell.getStringCellValue().trim());
							}
						}
					}

//					String path = map.get(i + "-4");
//					mapRes.put("img", path);
					newList.add(mapRes);

				}

			}

		} catch (Exception e) {
			logger.error("处理excel有问题，请联系管理员！" + e.getLocalizedMessage());
		}
		return newList;
	}

	public static List<Map<String, Object>> readData(XSSFSheet sheet) {

		List<Map<String, Object>> newList = new ArrayList<Map<String, Object>>();// 单行数据
		try {

			int rowNum = sheet.getLastRowNum() + 1;
			for (int i = 1; i < rowNum; i++) {// 从第三行开始读取数据,第一行是备注，第二行是标头

				Row row = sheet.getRow(i);// 得到Excel工作表的行
				if (row != null) {
					int col = row.getPhysicalNumberOfCells();
					// 单行数据

					Map<String, Object> mapRes = new HashMap<String, Object>();// 每格数据
					for (int j = 0; j <= col; j++) {
						Cell cell = row.getCell(j);

						if (cell == null){
						} else if (cell.getCellType() == CellType.NUMERIC) {
							if (DateUtil.isCellDateFormatted(cell)){
								mapRes.put(j + "", cell.getDateCellValue());
							} else {
								mapRes.put(j + "", cell.getNumericCellValue());
							}
						} else if (cell.getCellType() == CellType.STRING){
							if (null == cell.getStringCellValue() || "".equals(cell.getStringCellValue())){
								mapRes.put(j + "", "");
							} else {
								mapRes.put(j + "", cell.getStringCellValue().trim());
							}
						} else {
							mapRes.put(j+"", cell.getStringCellValue().trim());
						}
					}
					newList.add(mapRes);

				}

			}

		} catch (Exception e) {
			logger.error("处理excel有问题，请联系管理员！" + e.getLocalizedMessage());
		}
		return newList;
	}

	public static List<Map<String, Object>> readExcelByInputStream(InputStream inputstream)
			throws Exception {
		// 结果集
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		XSSFWorkbook wb = new XSSFWorkbook(inputstream);
		final XSSFSheet sheet = wb.getSheetAt(0);// 得到Excel工作表对象
		list = readData(sheet);
		return list;
	}

	public static void downLoadExcel(String fileName, HttpServletResponse response, Workbook workbook) {
		try {
			response.setCharacterEncoding("UTF-8");
			response.setHeader("content-Type", "application/vnd.ms-excel");
			response.setHeader("Content-Disposition",
					"attachment;filename=\"" + URLEncoder.encode(fileName, "UTF-8") + "\"");
			workbook.write(response.getOutputStream());
		} catch (IOException e) {
			logger.error(e.getLocalizedMessage());
		}
	}
}
