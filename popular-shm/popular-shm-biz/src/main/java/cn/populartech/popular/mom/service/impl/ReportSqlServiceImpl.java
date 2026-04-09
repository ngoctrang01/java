package cn.populartech.popular.mom.service.impl;

import cn.populartech.popular.common.core.util.R;
import cn.populartech.popular.mom.dto.ReportDto;
import cn.populartech.popular.mom.service.ReportSqlService;
import com.alibaba.fastjson.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportSqlServiceImpl implements ReportSqlService {

	private static Logger logger = LoggerFactory.getLogger(ReportSqlServiceImpl.class);
	@Override
	public Map callHistogram(ReportDto reportDto) {
		String sql = reportDto.getSql();
		Connection connection =getConnection();
		PreparedStatement statement =null;
		ResultSet resultSet =null;
		Map returnMap = new HashMap();
		try {
			statement =connection.prepareStatement(sql);
			resultSet =statement.executeQuery();
			ResultSetMetaData md = resultSet.getMetaData();
			List  dimensionsList = new ArrayList();
			dimensionsList.add("product");
			List sourceList = new ArrayList();
			int columnCount = md.getColumnCount();
			while (resultSet.next()) {
				Map rowData = new HashMap();
				for (int i = 1; i <= columnCount; i++) {
					//rowData.put(md.getColumnName(i), resultSet.getObject(i));
					if(i==1){
						rowData.put("product",resultSet.getObject(i));
					}else{
						if(dimensionsList.size()<columnCount){
							dimensionsList.add(md.getColumnName(i));
						}
						rowData.put(md.getColumnName(i), resultSet.getObject(i));
						//Object obj = resultSet.getObject(i);
					}
				}
				sourceList.add(rowData);
			}
			returnMap.put("dimensions",dimensionsList);
			returnMap.put("source",sourceList);

		} catch (SQLException e) {
			logger.error("查询数据库失败");
			//return new ArrayList();
		}finally {
			if (resultSet != null) { //关闭结果集对象
				try {
					resultSet.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (statement != null) { // 关闭数据库操作对象
				try {
					statement.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (connection != null) { // 关闭数据库连接对象
				try {
					if (!connection.isClosed()) {
						connection.close();
					}
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}

		return  returnMap;
	}

	@Override
	public List callTabulation(ReportDto reportDto) {
		String sql = reportDto.getSql();
		Connection connection =getConnection();
		PreparedStatement statement =null;
		ResultSet resultSet =null;
		List list = new ArrayList();
	//	List  columnNamList = new ArrayList(); 表头
		try {
			statement =connection.prepareStatement(sql);
			 resultSet =statement.executeQuery();
			ResultSetMetaData md = resultSet.getMetaData();
			int columnCount = md.getColumnCount();
			while (resultSet.next()) {
				List valueList = new ArrayList();
				for (int i = 1; i <= columnCount; i++) {
//					if(columnNamList.size()<columnCount){
//						columnNamList.add(md.getColumnName(i));
//					}
					valueList.add(resultSet.getObject(i));
				}
//				if(list.size()<=0){
//					list.add(columnNamList);
//				}
				list.add(valueList);
			}
		} catch (SQLException e) {
			logger.error("查询数据库失败");
		}finally {
			if (resultSet != null) { //关闭结果集对象
				try {
					resultSet.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (statement != null) { // 关闭数据库操作对象
				try {
					statement.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (connection != null) { // 关闭数据库连接对象
				try {
					if (!connection.isClosed()) {
						connection.close();
					}
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
		return  list;
	}

	@Override
	public String callSingleValue(ReportDto reportDto) {
		String sql = reportDto.getSql();
		Connection connection =getConnection();
		PreparedStatement statement =null;
		ResultSet resultSet =null;
		String result = "";
		try {
			statement =connection.prepareStatement(sql);
			resultSet =statement.executeQuery();
			while (resultSet.next()) {
				result =resultSet.getString(1);
			}
		} catch (SQLException e) {
			logger.error("callSingleValue e "+e.toString());
			logger.error("查询数据库失败");
		}finally {
			if (resultSet != null) { //关闭结果集对象
				try {
					resultSet.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (statement != null) { // 关闭数据库操作对象
				try {
					statement.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (connection != null) { // 关闭数据库连接对象
				try {
					if (!connection.isClosed()) {
						connection.close();
					}
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
		return  result;
	}


	private Connection getConnection(){
		Connection connection=null;
		String driverName="com.mysql.jdbc.Driver";//SQL数据库引擎
		String dbURL="jdbc:mysql://127.0.0.1:3306/popularx?useSSL=false&useServerPrepStmts=true";//数据源  ！！！注意若出现加载或者连接数据库失败一般是这里出现问题
		String Name="root";
		String Pwd="Popular@123";
		try{
			Class.forName(driverName);
			connection= DriverManager.getConnection(dbURL,Name,Pwd);
		}catch(Exception e){
			logger.error("获取数据库连接失败"+e.toString());
		}
		return  connection;
	}

}
