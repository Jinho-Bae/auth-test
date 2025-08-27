package woori.com.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;

public class PropertiesUtil {

	private static Logger logger = LoggerFactory.getLogger(PropertiesUtil.class);

	public static final Properties properties = new Properties();

	public PropertiesUtil() {
		// 기본 생성자
	}

	static {

		logger.debug("PropertiesUtil() static~");

		String strActive = System.getProperty("spring.profiles.active");

		logger.debug("strActive ::: " + strActive);

		ClassLoader classLoader = PropertiesUtil.class.getClassLoader();

		//InputStream inputStream = classLoader.getResourceAsStream("application.properties");
		InputStream inputStream = null;
		if(StringUtils.isEmpty(strActive)) {
			inputStream = classLoader.getResourceAsStream("application_local.properties");
		} else {
			inputStream = classLoader.getResourceAsStream("application_" + strActive + ".properties");
		}

		try {
			properties.load(inputStream);
		} catch (IOException e) {
			logger.warn("Loading properties failed. Default constant value will be used.");
		} finally {
			if(inputStream != null) {
				try {
					inputStream.close();
				} catch (IOException e) {
					logger.error("IOException Occured",e);
				}
			}
		}
	}

	public static Properties getProperties() {
		return properties;
	}
}
