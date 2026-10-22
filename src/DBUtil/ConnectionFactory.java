package DBUtil;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class ConnectionFactory {
	private static String user;
	private static String pwd;
	private static String url;
	private static String driver;
	static{
		// 优先读 classpath；开发态（未打包）classpath 里没有时，退回读源文件旁的同目录副本
		InputStream iStream=ConnectionFactory.class.getClassLoader().getResourceAsStream("DBUtil/db.properties");//读取db.properties配置文件
		if (iStream == null) {
			File local = new File("src/DBUtil/db.properties");
			try {
				if (local.exists()) {
					iStream = new FileInputStream(local);
					System.out.println("[DBUtil] 未在 classpath 找到 db.properties，改用本地文件：" + local.getAbsolutePath());
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (iStream == null) {
			System.err.println("[DBUtil] 缺少数据库配置文件 db.properties。");
			System.err.println("[DBUtil] 请执行：cp src/DBUtil/db.properties.example src/DBUtil/db.properties 并填写数据库账号密码。");
		} else {
			Properties prop=new Properties();
			try {
				prop.load(iStream);
				user=prop.getProperty("user");//获取配置文件中的user对应的值
				pwd=prop.getProperty("pwd");//获取配置文件中的pwd对应的值
				url=prop.getProperty("url");//获取配置文件中的url对应的值
				driver=prop.getProperty("driver");//获取配置文件中的driver对应的值
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				try { iStream.close(); } catch (Exception ignore) { }
			}
		}
	}
	public static Connection getConnection()
	{
		Connection conn=null;
		if (url == null || driver == null) {
			System.err.println("[DBUtil] 数据库连接参数缺失，无法建立连接（请先配置 db.properties）。");
			return null;
		}
		try {
			Class.forName(driver);//数据库驱动注册
			conn=DriverManager.getConnection(url,user,pwd);//获取数据库链接对象
		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}
	
}
